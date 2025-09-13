package conveyanceReborn.type;

import arc.graphics.Color;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.math.geom.Point2;
import arc.struct.ObjectMap;
import arc.struct.ObjectSet;
import arc.struct.Seq;
import arc.util.Time;
import mindustry.Vars;
import mindustry.entities.Puddles;
import mindustry.gen.*;
import mindustry.type.Liquid;
import mindustry.world.Tile;

/** Hazard/assimilation liquid. */
public class EchoesLiquid extends Liquid {
    // small epsilon value for float comparisons
    private static final float EPS = 1e-4f;

    // --- Puddle hazard ---
    public float damagePerSecond = 0f;
    public boolean hasDamage = false;
    public boolean damagesBlocks = false;
    public float blockDamagePerSecond = 0f;
    public boolean damagesUnits  = false;
    public float unitDamagePerSecond = 0f;
    
    /** Used to corrode storage tanks and other containers if inside them */
    public boolean damagesContainers = false;
    /** Used to corrode storage tanks and other containers if inside them. damage per second when above threshold */
    public float containerDamagePerSecond = 0f;
    /** Used to corrode storage tanks and other containers if inside them. 0-1 fraction of capacity; below this, no damage */
    public float containerCorrosionThreshold = 0.5f;
    
    // --- Unit damage filters ---
    /** Damage non-hovering, non-flying units. */
    public boolean unitAffectsGround = true;
    /** Damage hovering ground units (e.g., “hover” types that still aren’t flying). */
    public boolean unitAffectsHover = true;
    /** Damage flying units. */
    public boolean unitAffectsFlying = false;

    // --- Conversion system ---
    public boolean convertsOtherLiquids = false;
    public ObjectSet<Liquid> convertibleLiquids = null;
    /** produced 'this' per 1 unit removed of other (0 = delete, 1 = 1:1, 2 = double, etc.) */
    public float conversionRatio = 1f;
    /** DPS while chewing (per second) */
    public float conversionDamagePerSecond = 0f;
    /** Instant damage per unit removed */
    public float conversionDamagePerUnit = 0f;
    /** Units converted per second */
    public float conversionUnitsPerSecond = 10f;

    // --- Conversion system ---
    public enum ConversionPlacement { Replace, Dump, Split }
    public ConversionPlacement conversionPlacement = ConversionPlacement.Replace;
    /** For Split: fraction of produced liquid that should go to the buffer (rest goes to ground per tick). */
    public float conversionSplitBufferFraction = 0.5f; // equal split
    /** If true, Scale conversion rates by the amount of liquid to be converted */
    public boolean scaleConversionRateOnTargetAmount = false;

    

    /** When dumping to ground, use diagonals too? (d8 vs d4) */
    public boolean conversionDumpUseDiagonals = false;

    public EchoesLiquid(String name, Color color){
        super(name, color);
        this.color = new Color(color);
        applyDefaults();
    }

    /** Cascading defaults. */
    public void applyDefaults(){
        if(containerCorrosionThreshold <= 0f || containerCorrosionThreshold > 1f){
            containerCorrosionThreshold = 0.5f;
        }
        if(conversionRatio < 0f) conversionRatio = 0f;
        if(conversionUnitsPerSecond < 0.0001f) conversionUnitsPerSecond = 10f;

        if(!hasDamage){
            damagesBlocks = false;
            damagesUnits = false;
            damagesContainers = false;
        }

        // respect explicit 0; only default if negative sentinel
        if(hasDamage && (damagesBlocks) && blockDamagePerSecond < 0f){
        	blockDamagePerSecond = 1f;
        }
        if(hasDamage && (damagesUnits) && unitDamagePerSecond < 0f){
        	unitDamagePerSecond = 1f;
        }
        if(damagesContainers && containerDamagePerSecond < 0f){
            containerDamagePerSecond = 1f;
        }

        if(convertibleLiquids == null || convertibleLiquids.isEmpty()){
            convertsOtherLiquids = false;
        }

        if(convertsOtherLiquids){
            if(conversionDamagePerSecond < 0f) conversionDamagePerSecond = 1f;
            if(conversionDamagePerUnit   < 0f) conversionDamagePerUnit   = 1f;
        }
        conversionSplitBufferFraction = Mathf.clamp(conversionSplitBufferFraction, 0f, 1f);
    }

    // ---------------- puddle hazard + conversion ----------------

    @Override
    public void update(Puddle puddle){
        // compute the same visual radius used by Liquid.drawPuddle
        float fvis = Math.min(1f, puddle.amount / (Puddles.maxLiquid / 1.5f));
        float radius = fvis * 8f; // world units; Vars.tilesize == 8, so max ~1 tile

        // conversion: affect any liquid buffers whose tile centers fall within/touch this radius
        if(puddle.amount <= 0f) return;
        if(convertsOtherLiquids){
            // include the puddle’s own tile (always)
            Building self = puddle.tile.build;
            if(self != null) tryConvertBuilding(self);

            // tile radius in grid coords
            int rTiles = Math.max(1, Mathf.ceil(radius / Vars.tilesize));
            // scan a disc of tiles around the puddle center
            for(int dx = -rTiles; dx <= rTiles; dx++){
                for(int dy = -rTiles; dy <= rTiles; dy++){
                    if(dx == 0 && dy == 0) continue; // already did center
                    Tile t = puddle.tile.nearby(dx, dy);
                    if(t == null || t.build == null) continue;

                    // world-distance check (tile center vs puddle center). Add half-tile slack so "touch" counts.
                    float tx = t.worldx(), ty = t.worldy();
                    float dist2 = (tx - puddle.x) * (tx - puddle.x) + (ty - puddle.y) * (ty - puddle.y);
                    float touch = radius + Vars.tilesize * 0.5f;
                    if(dist2 <= touch * touch){
                        tryConvertBuilding(t.build);
                    }
                }
            }
        }

        // hazard damage
        if(puddle.amount <= 0f) return;
        float fullness = Math.min(1f, puddle.amount / Puddles.maxLiquid);
        float blockDamage = blockDamagePerSecond * fullness * Time.delta;
        if(damagesBlocks && blockDamagePerSecond > 0f) damageBlocks(puddle, blockDamage, fullness);
        
        float unitDamage = unitDamagePerSecond * fullness * Time.delta;
        if(damagesUnits && unitDamagePerSecond > 0f){
            // reuse visual radius for unit AOE
            float radiusUnits = Math.max(4f, Math.min(1f, puddle.amount / (Puddles.maxLiquid / 1.5f)) * 8f);
            damageUnits(puddle, unitDamage, radiusUnits);
        }
    }

    // ---------------- damage methods ----------------

    private boolean shouldDamageUnit(Unit u){
        if(u == null || u.dead()) return false;

        var t = u.type(); // UnitType
        boolean flying = u.isFlying() || (t != null && t.flying);
        // treat hover as distinct from flying; many hover units aren’t “flying”
        boolean hover  = !flying && (t != null && t.hovering);
        boolean ground = !flying && !hover; // the rest

        if(flying && !unitAffectsFlying) return false;
        if(hover  && !unitAffectsHover ) return false;
        if(ground && !unitAffectsGround) return false;

        return true;
    }

    
    public void damageBlocks(Puddle puddle, float damage, float fullness){
        if(puddle.tile.build != null) puddle.tile.build.damage(damage);
        if(fullness >= 0.333f){
            for(Point2 d: Geometry.d4){
                Tile t = puddle.tile.nearby(d.x, d.y);
                if(t != null && t.build != null) t.build.damage(damage * 0.5f);
            }
        }
        if(fullness >= 0.666f){
            for(Point2 d: Geometry.d8){
                if(Math.abs(d.x)+Math.abs(d.y)==2){
                    Tile t = puddle.tile.nearby(d.x, d.y);
                    if(t != null && t.build != null) t.build.damage(damage * 0.25f);
                }
            }
        }
    }

    public void damageUnits(Puddle puddle, float damage, float radius){
        Groups.unit.intersect(
            puddle.x - radius, puddle.y - radius,
            radius * 2f, radius * 2f,
            u -> {
                if(u != null && u.within(puddle.x, puddle.y, radius) && shouldDamageUnit(u)){
                    u.damage(damage);
                }
            }
        );
    }


    // ---------------- inline conversion ----------------

    // per-building, per-source-liquid accumulator (so multiple source types don’t mix)
    private final ObjectMap<Building, ObjectMap<Liquid, Float>> pendingConversions = new ObjectMap<>();

    private ObjectMap<Liquid, Float> acc(Building b){
        ObjectMap<Liquid, Float> m = pendingConversions.get(b);
        if(m == null){
            m = new ObjectMap<>();
            pendingConversions.put(b, m);
        }
        return m;
    }

    private boolean canAcceptThisLiquid(Building b){
        // relaxed & safe: any block with liquid capacity can store
        return b != null && b.block != null && b.block.liquidCapacity > 0f;
    }

    private void tryConvertBuilding(Building b){
        if(b == null || b.liquids == null || convertibleLiquids == null) return;

        for(Liquid src : convertibleLiquids){
            if(src == null) continue;

            float amt = b.liquids.get(src);
            if(amt <= EPS) continue;

            float step = 0;
            // chew this source liquid this tick
            // if scaling is enabled, limit by available amount
            if(scaleConversionRateOnTargetAmount == true){
                step = Math.min(amt, conversionUnitsPerSecond * Time.delta);
			} else {
				step = conversionUnitsPerSecond * Time.delta;
				}
            if(step <= 0f) continue;

            b.liquids.remove(src, step);

            // produced amount corresponding to this tick
            float producedTick = step * conversionRatio;

            // stream to ground while chewing, depending on mode
            switch (conversionPlacement){
                case Dump -> {
                    if(producedTick > EPS) dumpAround(b.tile, producedTick);
                }
                case Split -> {
                    float toGroundTick = producedTick * (1f - conversionSplitBufferFraction);
                    if(toGroundTick > EPS) dumpAround(b.tile, toGroundTick);
                    // buffer half is deferred until flip to avoid coexistence
                }
                case Replace -> {
                    // nothing per tick; buffer add happens atomically at flip
                }
            }

            // accumulate removed amount for THIS (building, sourceLiquid) pair
            ObjectMap<Liquid, Float> m = acc(b);
            m.put(src, m.get(src, 0f) + step);

            // conversion damage while chewing
            if(conversionDamagePerSecond > 0f){
                b.damageContinuous(conversionDamagePerSecond * Time.delta);
            }
            if(conversionDamagePerUnit > 0f){
                b.damageContinuous(step * conversionDamagePerUnit);
            }

            // if this source is now empty, finalize placement according to mode
            if(b.liquids.get(src) <= EPS){
                float removedTotal = m.remove(src);   // total removed of this source over the whole cycle
                finalizeAfterSourceEmpty(b, removedTotal);

                if(m.size == 0) pendingConversions.remove(b);
            }

            // only handle one source type per tick to avoid weird multi-swaps
            break;
        }
    }
    
    private void finalizeAfterSourceEmpty(Building b, float removedTotal){
        if(removedTotal <= EPS) return;

        // for Dump, we've already streamed everything out — nothing to do
        if(conversionPlacement == ConversionPlacement.Dump) return;

        float producedTotal = removedTotal * conversionRatio;

        // for Split, only the buffer fraction is deferred to here; ground half was streamed per tick
        if(conversionPlacement == ConversionPlacement.Split){
            producedTotal *= conversionSplitBufferFraction;
        }

        if(producedTotal <= EPS) return;

        if(!canAcceptThisLiquid(b)){
            dumpAround(b.tile, producedTotal);
            return;
        }

        float cap = b.block.liquidCapacity;
        float cur = b.liquids.get(this);
        float free = Math.max(0f, cap - cur);

        float add = Math.min(producedTotal, free);
        if(add > 0f) b.liquids.add(this, add);

        float spill = producedTotal - add;
        if(spill > EPS) dumpAround(b.tile, spill);
    }


    /** Split the given amount evenly across valid neighbor tiles and deposit as puddles. */
    private void dumpAround(Tile center, float amount){
        if(center == null || amount <= EPS) return;

        Seq<Tile> targets = new Seq<>();
        Point2[] dirs = conversionDumpUseDiagonals ? Geometry.d8 : Geometry.d4;
        for(Point2 d : dirs){
            Tile t = center.nearby(d.x, d.y);
            if(t != null){
                targets.add(t);
            }
        }
        if(targets.isEmpty()){
            // fallback: drop on the center tile
            Puddles.deposit(center, this, amount);
            return;
        }

        float per = amount / targets.size;
        for(Tile t : targets){
            Puddles.deposit(t, this, per);
        }
    }
}
