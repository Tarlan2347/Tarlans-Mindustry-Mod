package conveyanceReborn.world.blocks.defense;

import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.struct.*;
import arc.util.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.units.BuildPlan;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.Item;
import mindustry.type.Liquid;
import mindustry.world.*;
import mindustry.world.consumers.*;
import mindustry.world.draw.*;
import mindustry.world.meta.*;
import arc.scene.ui.Image;
import arc.scene.ui.layout.Table;
import mindustry.ui.Bar;


import static mindustry.Vars.*;

/**
 * EchoesRegenProjector
 * - Allows true stacking from multiple projectors (no max-per-target clamping across instances).
 * - Supports multiple, cumulative boosters via items and/or liquids, now with optional RANGE buffs.
 * - Supports REQUIRED items/liquids to enable operation (All vs Any mode).
 *   Configure with addItemBoost/addLiquidBoost and addRequiredItem/addRequiredLiquid.
 */
public class EchoesRegenProjector extends Block{
    // map building pos -> total mend amount this frame (shared across all instances)
    private static final IntFloatMap mendMap = new IntFloatMap();
    private static long lastUpdateFrame = -1;

    public int range = 14;                // tiles (base)
    public float healPercent = 12f / 60f; // base heal percent per second (edelta is in frames)
    

    // legacy optional booster (kept for compatibility; applies before the new multi-boost layer)
    public float optionalMultiplier = 2f;
    public float optionalUseTime = 60f * 8f;

    /** Boost spec carrying both heal and range multipliers. */
    public static class Boost{
        public float healMult, rangeMult;
        public Boost(float healMult, float rangeMult){
            this.healMult = healMult;
            this.rangeMult = rangeMult;
        }
    }

    // NEW: per-resource cumulative boost lists (each boost may affect heal and/or range)
    public final ObjectMap<Item, Boost> itemBoosts = new ObjectMap<>();
    public final ObjectMap<Liquid, Boost> liquidBoosts = new ObjectMap<>();
    /** If true, multiply boosts; if false, sums as 1 + sum(mult-1). */
    public boolean multiplicativeBoosts = true;

    // NEW: Requirements — block won't heal unless these are met.
    public final ObjectIntMap<Item> requiredItems = new ObjectIntMap<>(); // min count in inventory
    public final ObjectFloatMap<Liquid> requiredLiquids = new ObjectFloatMap<>(); // min liquid amount in tank
    /** When true, meeting ANY one of the configured requirements enables operation; when false, ALL must be met. */
    public boolean requireAnyRequirement = false;

    public DrawBlock drawer = new DrawDefault();

    public float effectChance = 0.003f;
    public Color baseColor = Pal.accent;
    public Effect effect = Fx.regenParticle;

    public EchoesRegenProjector(String name){
        super(name);
        solid = true;
        update = true;
        group = BlockGroup.projectors;
        hasPower = true;
        hasItems = true;   // needed for item boosts/requirements
        hasLiquids = true; // needed for liquid boosts/requirements
        emitLight = true;
        suppressable = true;
        envEnabled |= Env.space;
        rotateDraw = false;
        flags = EnumSet.of(BlockFlag.blockRepair);
    }

    // --- Boost configuration helpers ---
    /** Heal-only item boost (range ×1). */
    public EchoesRegenProjector addItemBoost(Item item, float healMult){
        return addItemBoost(item, healMult, 1f);
    }
    /** Item boost with heal and range multipliers. */
    public EchoesRegenProjector addItemBoost(Item item, float healMult, float rangeMult){
        itemBoosts.put(item, new Boost(healMult, rangeMult));
        hasItems = true;
        return this;
    }
    /** Heal-only liquid boost (range ×1). */
    public EchoesRegenProjector addLiquidBoost(Liquid liquid, float healMult){
        return addLiquidBoost(liquid, healMult, 1f);
    }
    /** Liquid boost with heal and range multipliers. */
    public EchoesRegenProjector addLiquidBoost(Liquid liquid, float healMult, float rangeMult){
        liquidBoosts.put(liquid, new Boost(healMult, rangeMult));
        hasLiquids = true;
        return this;
    }

    /** Require at least {@code amount} of {@code item} in inventory for operation. Not consumed. */
    public EchoesRegenProjector addRequiredItem(Item item, int amount){
        requiredItems.put(item, Math.max(1, amount));
        hasItems = true;
        return this;
    }

    /** Require at least {@code amount} of {@code liquid} in tank for operation (units). Not consumed. */
    public EchoesRegenProjector addRequiredLiquid(Liquid liquid, float amount){
        requiredLiquids.put(liquid, Math.max(0.0001f, amount));
        hasLiquids = true;
        return this;
    }

    /** Switch requirement mode. false = must meet ALL configured requirements. true = ANY one is enough. */
    public EchoesRegenProjector setRequireAnyRequirement(boolean any){
        this.requireAnyRequirement = any;
        return this;
    }

    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid){
        super.drawPlace(x, y, rotation, valid);

        x *= tilesize; y *= tilesize; x += offset; y += offset;

        // placement uses base range (boosts unknown at placement time)
        Drawf.dashSquare(baseColor, x, y, range * tilesize);
        indexer.eachBlock(player.team(), Tmp.r1.setCentered(x, y, range * tilesize), b -> true, t -> {
            Drawf.selected(t, Tmp.c1.set(baseColor).a(Mathf.absin(4f, 1f)));
        });
    }

    @Override
    public void drawPlanRegion(BuildPlan plan, Eachable<BuildPlan> list){
        drawer.drawPlan(this, plan, list);
    }

    @Override
    public boolean outputsItems(){
        return false;
    }

    @Override
    public TextureRegion[] icons(){
        return drawer.finalIcons(this);
    }

    @Override
    public void load(){
        super.load();
        drawer.load(this);
    }

    @Override
    public void setStats(){
        stats.timePeriod = optionalUseTime;
        super.setStats();

        stats.add(Stat.repairTime, (int)(1f / (healPercent / 100f) / 60f), StatUnit.seconds);
        stats.add(Stat.range, range, StatUnit.blocks);
        stats.add(Stat.liquidCapacity, liquidCapacity, StatUnit.liquidUnits);


        // legacy optional booster readout if using ConsumeItems in vanilla style
        if(findConsumer(c -> c instanceof ConsumeItems) instanceof ConsumeItems cons){
            stats.remove(Stat.booster);
            stats.add(Stat.booster, StatValues.itemBoosters(
                "{0}" + StatUnit.timesSpeed.localized(),
                stats.timePeriod, optionalMultiplier, 0f,
                cons.items)
            );
        }

        // custom boost list summary with heal/range
        if(!itemBoosts.isEmpty() || !liquidBoosts.isEmpty()){
            stats.add(Stat.booster, table -> {
                table.left();
                if(!itemBoosts.isEmpty()){
                    table.add("Item boosts:").left().row();
                    for(ObjectMap.Entry<Item, Boost> e : itemBoosts){
                        table.add(" - " + e.key.localizedName + " — heal ×" + Strings.fixed(e.value.healMult, 2)
                                + ", range ×" + Strings.fixed(e.value.rangeMult, 2)).left().row();
                    }
                }
                if(!liquidBoosts.isEmpty()){
                    table.add("Liquid boosts:").left().row();
                    for(ObjectMap.Entry<Liquid, Boost> e : liquidBoosts){
                        table.add(" - " + e.key.localizedName + " — heal ×" + Strings.fixed(e.value.healMult, 2)
                                + ", range ×" + Strings.fixed(e.value.rangeMult, 2)).left().row();
                    }
                }
                table.row();
                table.add("Cumulative: " + (multiplicativeBoosts ? "multiplicative" : "additive")).left();
            });
        }

        // requirement summary
        if(!requiredItems.isEmpty() || !requiredLiquids.isEmpty()){
            stats.add(Stat.input, table -> {
                table.left();
                table.add("Requirements (" + (requireAnyRequirement ? "any" : "all") + "):").left().row();
                if(!requiredItems.isEmpty()){
                    for(ObjectIntMap.Entry<Item> e : requiredItems){
                        table.add(" - "+ e.key.localizedName + ": ≥" + e.value).left().row();
                    }
                }
                if(!requiredLiquids.isEmpty()){
                    for(ObjectFloatMap.Entry<Liquid> e : requiredLiquids){
                        table.add(" - "+ e.key.localizedName + ": ≥" + Strings.fixed(e.value, 2)).left().row();
                    }
                }
            });
        }
    }

    
    public class EchoesRegenProjectorBuild extends Building{
        public Seq<Building> targets = new Seq<>();
        public float warmup, totalTime, optionalTimer;
        public boolean anyTargets = false;
        public boolean didRegen = false;

        private boolean meetsRequirements(){
            // no requirements configured
            if(requiredItems.isEmpty() && requiredLiquids.isEmpty()) return true;

            boolean hasAll = true;
            boolean hasAny = false;

            // items
            for(ObjectIntMap.Entry<Item> e : requiredItems){
                boolean ok = (items != null && items.has(e.key, e.value));
                hasAll &= ok;
                hasAny |= ok;
            }
            // liquids
            for(ObjectFloatMap.Entry<Liquid> e : requiredLiquids){
                boolean ok = (liquids != null && liquids.get(e.key) >= e.value - 1e-4f);
                hasAll &= ok;
                hasAny |= ok;
            }

            return requireAnyRequirement ? hasAny : hasAll;
        }

        @Override
        public void updateTile(){
            // compute dynamic boosts (heal + range) from present items/liquids
            float healBoost = 1f, rangeBoost = 1f;
            if(multiplicativeBoosts){
                for(ObjectMap.Entry<Item, Boost> e : itemBoosts){
                    if(items != null && items.has(e.key, 1)){ healBoost *= e.value.healMult; rangeBoost *= e.value.rangeMult; }
                }
                if(liquids != null){
                    for(ObjectMap.Entry<Liquid, Boost> e : liquidBoosts){
                        if(liquids.get(e.key) > 0.0001f){ healBoost *= e.value.healMult; rangeBoost *= e.value.rangeMult; }
                    }
                }
            }else{
                float hAdd = 0f, rAdd = 0f;
                for(ObjectMap.Entry<Item, Boost> e : itemBoosts){
                    if(items != null && items.has(e.key, 1)){ hAdd += (e.value.healMult - 1f); rAdd += (e.value.rangeMult - 1f); }
                }
                if(liquids != null){
                    for(ObjectMap.Entry<Liquid, Boost> e : liquidBoosts){
                        if(liquids.get(e.key) > 0.0001f){ hAdd += (e.value.healMult - 1f); rAdd += (e.value.rangeMult - 1f); }
                    }
                }
                healBoost += hAdd;
                rangeBoost += rAdd;
            }

            float effectiveRange = range * rangeBoost;

            // regenerate target list each frame to reflect dynamic range
            targets.clear();
            indexer.eachBlock(team, Tmp.r1.setCentered(x, y, effectiveRange * tilesize), b -> true, targets::add);

            // warmup reflects whether we actually healed last tick
            warmup = Mathf.approachDelta(warmup, didRegen ? 1f : 0f, 1f / 70f);
            totalTime += warmup * Time.delta;
            didRegen = false;
            anyTargets = false;

            if(checkSuppression()) return; // no healing when suppressed
            if(!meetsRequirements()) return; // gate: must have required resources

            anyTargets = targets.contains(Building::damaged);

            if(efficiency > 0f){
                // legacy optional item consumption timer (unchanged)
                if((optionalTimer += Time.delta * optionalEfficiency) >= optionalUseTime){
                    consume();
                    optionalTimer = 0f;
                }

                // original optionalEfficiency pathway still applies (acts like a baseline booster)
                float healAmountPercentPerSec = Mathf.lerp(1f, optionalMultiplier, optionalEfficiency) * healPercent * healBoost;

                // Accumulate heals from all projectors; do NOT clamp to per-projector value.
                for(var build : targets){
                    if(!build.damaged() || build.isHealSuppressed()) continue;

                    didRegen = true;

                    int pos = build.pos();
                    float current = mendMap.get(pos, 0f);
                    float toAdd = healAmountPercentPerSec * edelta() * build.block.health / 100f;
                    float capped = Math.min(current + toAdd, build.block.health - build.health);
                    mendMap.put(pos, capped);

                    if(current <= 0f && Mathf.chanceDelta(effectChance * build.block.size * build.block.size)){
                        effect.at(build.x + Mathf.range(build.block.size * tilesize/2f - 1f),
                                  build.y + Mathf.range(build.block.size * tilesize/2f - 1f));
                    }
                }
            }

            // apply all accumulated heals once per frame (global flush)
            if(lastUpdateFrame != state.updateId){
                lastUpdateFrame = state.updateId;

                for(var entry : mendMap.entries()){
                    var build = world.build(entry.key);
                    if(build != null){
                        build.heal(entry.value);
                        build.recentlyHealed();
                    }
                }
                mendMap.clear();
            }
        }

        @Override
        public boolean shouldConsume(){
            return anyTargets && meetsRequirements();
        }

        @Override
        public void drawSelect(){
            super.drawSelect();

            // approximate with current dynamic range (using same calc as update)
            float healBoost = 1f, rangeBoost = 1f;
            if(multiplicativeBoosts){
                for(ObjectMap.Entry<Item, Boost> e : itemBoosts){ if(items != null && items.has(e.key, 1)) { healBoost *= e.value.healMult; rangeBoost *= e.value.rangeMult; } }
                if(liquids != null){ for(ObjectMap.Entry<Liquid, Boost> e : liquidBoosts){ if(liquids.get(e.key) > 0.0001f){ healBoost *= e.value.healMult; rangeBoost *= e.value.rangeMult; } } }
            }else{
                float hAdd = 0f, rAdd = 0f;
                for(ObjectMap.Entry<Item, Boost> e : itemBoosts){ if(items != null && items.has(e.key, 1)) { hAdd += (e.value.healMult - 1f); rAdd += (e.value.rangeMult - 1f); } }
                if(liquids != null){ for(ObjectMap.Entry<Liquid, Boost> e : liquidBoosts){ if(liquids.get(e.key) > 0.0001f){ hAdd += (e.value.healMult - 1f); rAdd += (e.value.rangeMult - 1f); } } }
                healBoost += hAdd; rangeBoost += rAdd;
            }
            float effectiveRange = range * rangeBoost;

            Drawf.dashSquare(baseColor, x, y, effectiveRange * tilesize);
            for(var target : targets){
                Drawf.selected(target, Tmp.c1.set(baseColor).a(Mathf.absin(4f, 1f)));
            }
        }
        
        @Override
        public void displayBars(Table table){
            // keep default (health/power/etc.) bars if any
            super.displayBars(table);

            // --- One bar per liquid currently stored (>0) ---
            if(liquids != null){
                for(Liquid liq : content.liquids()){
                    float amt = liquids.get(liq);
                    if(amt > 0.0001f){
                        final Liquid fliq = liq;
                        table.row();
                        table.add(new Bar(
                            () -> fliq.localizedName,
                            () -> fliq.barColor(),
                            () -> liquids.get(fliq) / liquidCapacity
                        )).growX();
                    }
                }
            }

            // --- Row of item icons (only types currently inside) ---
            Table icons = new Table();
            boolean anyItems = false;
            if(items != null){
                for(Item it : content.items()){
                    if(items.get(it) > 0){
                        anyItems = true;
                        icons.add(new Image(it.uiIcon)).size(16f).padRight(3f);
                    }
                }
            }
            if(anyItems){
                table.row();
                table.add(icons).left().growX();
            }
        }


        @Override
        public float warmup(){
            return warmup;
        }

        @Override
        public float totalProgress(){
            return totalTime;
        }

        @Override
        public void draw(){
            drawer.draw(this);
        }

        @Override
        public void drawLight(){
            super.drawLight();
            drawer.drawLight(this);
        }
        
        @Override
        public boolean acceptLiquid(Building source, Liquid liquid){
            return liquidBoosts.containsKey(liquid) || requiredLiquids.containsKey(liquid);
        }

        @Override
        public boolean acceptItem(Building build, Item item){
            return (itemBoosts.containsKey(item) || requiredItems.containsKey(item))
                && items.get(item) < itemCapacity;
        }
    }
}
