package conveyanceReborn.world.blocks.defense;

import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.struct.*;
import arc.util.*;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.entities.Effect;
import mindustry.entities.units.BuildPlan;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.Item;
import mindustry.type.ItemStack;
import mindustry.world.*;
import mindustry.world.consumers.*;
import mindustry.world.draw.*;
import mindustry.world.meta.*;

import static mindustry.Vars.*;

/** EchoesRegenProjector_2 — stacking mend with flat/float tile range boost (booster-aware) */
public class EchoesRegenProjector_2 extends Block{

    /* ---------- per-frame accumulator for true stacking ---------- */
    private static final class Accum {
        private static final IntFloatMap map = new IntFloatMap();
        private static long lastFrame = -1L;

        static void add(int pos, float add, float maxMissing){
            if(add <= 0f || maxMissing <= 0f) return;
            map.put(pos, Math.min(map.get(pos, 0f) + add, maxMissing));
        }

        static void flushOncePerFrame(){
            if(lastFrame == state.updateId) return;
            lastFrame = state.updateId;
            for(var e : map.entries()){
                var b = world.build(e.key);
                if(b != null){
                    b.heal(e.value);
                    b.recentlyHealed();
                }
            }
            map.clear();
        }
    }

    /* ------------------------------- config ------------------------------- */
    public float range = 14f;                // base tiles (float OK)
    public float healPercent = 12f / 60f;    // base heal %/sec
    public float optionalMultiplier = 1.5f;  // heal multiplier when boosted
    public float rangeBoost = 2f;            // +tiles when boosted
    public float optionalUseTime = 60f * 8f; // booster cycle (same semantics as vanilla)
    
    public float basePowerPerTick = 1f; // default; set when defining the block

    public DrawBlock drawer = new DrawDefault();
    public float effectChance = 0.003f;
    public Color baseColor = Pal.accent;
	public Color boostColor = Pal.accent;
    public Effect effect = Fx.regenParticle;

    // cache the (first) optional booster item consumer like vanilla projectors do
    private ConsumeItems boosterItems;

    public EchoesRegenProjector_2(String name){
        super(name);
        solid = true;
        update = true;
        group = BlockGroup.projectors;
        hasPower = true;
        hasItems = true;
        emitLight = true;
        suppressable = true;
        envEnabled |= Env.space;
        rotateDraw = false;
        flags = EnumSet.of(BlockFlag.blockRepair);
    }

    /* ----------------------------- UI / assets ----------------------------- */
    @Override public void load(){ super.load(); drawer.load(this); }
    @Override public TextureRegion[] icons(){ return drawer.finalIcons(this); }
    @Override public boolean outputsItems(){ return false; }

    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid){
        super.drawPlace(x, y, rotation, valid);
        float wx = x * tilesize + offset, wy = y * tilesize + offset;
        Drawf.dashSquare(baseColor, wx, wy, range * tilesize); // placement = base range only
        indexer.eachBlock(player.team(), Tmp.r1.setCentered(wx, wy, range * tilesize), b -> true,
            t -> Drawf.selected(t, Tmp.c1.set(baseColor).a(Mathf.absin(4f, 1f))));
    }

    @Override public void drawPlanRegion(BuildPlan plan, Eachable<BuildPlan> list){ drawer.drawPlan(this, plan, list); }
    
    @Override
    public void setStats(){
        stats.timePeriod = optionalUseTime;
        super.setStats();

        // Healing efficiency: show "repairs X per second"
        stats.add(Stat.repairTime, (int)(1f / (healPercent / 100f) / 60f));

        // Show base range
        stats.add(Stat.range, range, StatUnit.blocks);

        // If booster is defined, display a proper "Booster" box
        if(findConsumer(c -> c instanceof ConsumeItems) instanceof ConsumeItems cons){
            boosterItems = cons; // cache the reference

            stats.remove(Stat.booster);
            stats.add(Stat.booster, StatValues.itemBoosters(
                "+{0}% heal",                // booster effect line
                stats.timePeriod,            // booster cycle length
                (optionalMultiplier - 1f) * 100f, // percentage heal boost
                rangeBoost * tilesize,       // range boost (pixels)
                cons.items                   // the items used
            ));
        }
    }


    /* ------------------------------- building ------------------------------ */
    public class EchoesRegenProjector_2Build  extends Building{
        public Seq<Building> targets = new Seq<>();
        public float warmup, totalTime, optionalTimer;
        public boolean anyTargets, didRegen;


        // NEW: track whether we had a booster last frame
        private boolean lastBoosted = false;

        private void rebuildTargets(float tiles){
            targets.clear();
            indexer.eachBlock(team, Tmp.r1.setCentered(x, y, tiles * tilesize), b -> true, targets::add);
        }

        /** True if we *can* boost (optional consumer is satisfied or we at least have the items). */
        private boolean hasBoostAvailable(){
            // optionalEfficiency > 0f works when you've registered consumeOptional(boosterItems)
            if(optionalEfficiency > 0f) return true;

            // Belt-and-suspenders: if someone forgot consumeOptional, fall back to raw inventory check
            return items != null
                && boosterItems != null
                && boosterItems.items.length > 0
                && items.has(boosterItems.items[0].item, boosterItems.items[0].amount);
        }

        
        private boolean boostTick(){
            boolean boostedNow = optionalEfficiency > 0f;

            // No rising-edge consume
            if(!boostedNow && lastBoosted){
                optionalTimer = 0f;  // reset cadence when boost lost
            }

            lastBoosted = boostedNow;
            return boostedNow;
        }


        
        @Override
        public void updateTile(){
            // 1) Boost state & cadence are unconditional (not dependent on targets)
            boolean boosted = boostTick();

            // 2) Range/targets are computed for visuals + potential healing
            float tiles = range + (boosted ? rangeBoost : 0f);
            rebuildTargets(tiles);

            // 3) Periodic optional consumption (continues after rising-edge spend)
            if(boosted){
                optionalTimer += Time.delta;
                if(optionalTimer >= optionalUseTime){
                    consume();
                    optionalTimer %= optionalUseTime;
                }
            }

            // --- warmup/progress are purely cosmetic ---
            // Warmup equals 1 when active (efficiency > 0 and not suppressed)
            warmup = Mathf.approachDelta(warmup, efficiency > 0f && !checkSuppression() ? 1f : 0f, 1f / 70f);

            totalTime += warmup * Time.delta;
            didRegen = false;
            anyTargets = false;

            // 4) If suppression is active, we still did cadence above; just skip healing work
            if(checkSuppression()){ Accum.flushOncePerFrame(); return; }

            anyTargets = targets.contains(Building::damaged);
            if(efficiency <= 0f){ Accum.flushOncePerFrame(); return; }

            // 5) Healing happens only when needed, but boosting doesn’t care
            float healFracPerSec = healPercent * (boosted ? optionalMultiplier : 1f);

            for(var b : targets){
                if(!b.damaged() || b.isHealSuppressed()) continue;
                didRegen = true;

                int pos = b.pos();
                float toAdd = healFracPerSec * edelta() * b.block.health / 100f;
                Accum.add(pos, toAdd, b.block.health - b.health);

                if(Accum.map.get(pos, 0f) == toAdd && Mathf.chanceDelta(effectChance * b.block.size * b.block.size)){
                    effect.at(
                        b.x + Mathf.range(b.block.size * tilesize/2f - 1f),
                        b.y + Mathf.range(b.block.size * tilesize/2f - 1f)
                    );
                }
            }

            Accum.flushOncePerFrame();
        }

        // Always run; damage is irrelevant for consumption/boosting now
        @Override public boolean shouldConsume(){ 
            return enabled; // or simply `return true;` if you want it hard-on even when toggled off is impossible
        }

        
        @Override
        public void drawSelect(){
        	boolean boosted = hasBoostAvailable();
            float tiles = range + (boosted ? rangeBoost : 0f);
            Color col = boosted ? boostColor : baseColor;
            Drawf.dashSquare(col, x, y, tiles * tilesize);
            for(var t : targets){
                Drawf.selected(t, Tmp.c1.set(col).a(Mathf.absin(4f, 1f)));
            }
        }

        @Override public float warmup(){ return warmup; }
        @Override public float totalProgress(){ return totalTime; }
        @Override public void draw(){ drawer.draw(this); }
        @Override
        public void drawLight(){
        	boolean boosted = hasBoostAvailable();
            Color col = boosted ? boostColor : baseColor; // different tint when boosted

            // you can pick a static radius or scale it with range like vanilla mender does
            float effectiveRange = (range + (boosted ? rangeBoost : 0f)) * tilesize;

            // emit light with the right tint
            Drawf.light(x, y, effectiveRange, col, 0.7f);

            // still draw whatever the drawer normally does (if needed)
            drawer.drawLight(this);
        }

    }
}
