package conveyanceReborn.type;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.struct.Seq;
import arc.util.Time;
import arc.util.Tmp;
import mindustry.Vars;
import mindustry.entities.Puddles;
import mindustry.gen.Puddle;
import mindustry.graphics.Drawf;
import mindustry.type.CellLiquid;
import mindustry.type.Liquid;
import mindustry.world.Tile;

/** A CellLiquid that can spread into multiple target liquids instead of just one. */
public class EchoesMultiCellLiquid extends CellLiquid {
	public float multiCellMaxLiquid = 70f; // default ~70 in vanilla

    /** List of liquids this one will try to spread into. */
    public Seq<Liquid> spreadTargets = new Seq<>();

    public EchoesMultiCellLiquid(String name, Color color){
        super(name, color);
    }

    public EchoesMultiCellLiquid(String name){
        super(name);
    }

    @Override
    public void update(Puddle puddle){
        if(!Vars.state.rules.fire) return;

        for(Liquid target : spreadTargets){
            float scaling = Mathf.pow(Mathf.clamp(puddle.amount / multiCellMaxLiquid), 2f);
            boolean reacted = false;

            // spread into adjacent buildings containing the target liquid
            for(var point : Geometry.d4c){
                Tile tile = puddle.tile.nearby(point);
                if(tile != null && tile.build != null && tile.build.liquids != null &&
                   tile.build.liquids.get(target) > 0.0001f){
                    float amount = Math.min(tile.build.liquids.get(target), maxSpread * Time.delta * scaling);
                    tile.build.liquids.remove(target, amount * removeScaling);
                    Puddles.deposit(tile, this, amount * spreadConversion);
                    reacted = true;
                }
            }

            // damage thing it is on if it contains the target
            if(spreadDamage > 0 && puddle.tile.build != null && puddle.tile.build.liquids != null &&
               puddle.tile.build.liquids.get(target) > 0.0001f){
                reacted = true;
                float amountSpread = Math.min(puddle.tile.build.liquids.get(target) * spreadConversion, maxSpread * Time.delta) / 2f;
                for(var dir : Geometry.d4){
                    Tile other = puddle.tile.nearby(dir);
                    if(other != null){
                        Puddles.deposit(puddle.tile, other, puddle.liquid, amountSpread);
                    }
                }
                puddle.tile.build.damage(spreadDamage * Time.delta * scaling);
            }

            // spread to nearby puddles
            for(var point : Geometry.d4){
                Tile tile = puddle.tile.nearby(point);
                if(tile != null){
                    var other = Puddles.get(tile);
                    if(other != null && other.liquid == target){
                        float amount = Math.min(other.amount, Math.max(maxSpread * Time.delta * scaling, other.amount * 0.25f * scaling));
                        other.amount -= amount;
                        puddle.amount += amount;
                        reacted = true;
                        if(other.amount <= multiCellMaxLiquid / 3f){
                            other.remove();
                            Puddles.deposit(tile, puddle.tile, this, Math.max(amount, multiCellMaxLiquid / 3f));
                        }
                    }
                }
            }
        }
        if(puddle.tile != null && puddle.tile.build != null){
            float scaling = Mathf.pow(Mathf.clamp(puddle.amount / multiCellMaxLiquid), 2f);

            // deals slow chip damage even if no spreadTargets are around
            puddle.tile.build.damage(0.2f * Time.delta * scaling);  
            // ^ tweak 0.05f to balance — higher = nastier
        }
    }
    
 // In EchoesMultiCellLiquid
    public void corrodeBuilding(mindustry.gen.Building build){
        if(build == null || build.liquids == null) return;
        float stored = build.liquids.get(this);
        if(stored > 0.001f){
            float scaling = Mathf.pow(Mathf.clamp(stored / multiCellMaxLiquid), 2f);
            build.damageContinuous(0.2f * scaling);
        }
    }

    @Override
    public float react(Liquid other, float amount, Tile tile, float x, float y){
        return spreadTargets.contains(other) ? amount : 0f;
    }
    
    @Override
    public void drawPuddle(Puddle puddle){
        super.drawPuddle(puddle); // draws the base puddle

        // Replace vanilla scaling with our own
        float amount = puddle.amount, x = puddle.x, y = puddle.y;
        float f = Mathf.clamp(amount / (multiCellMaxLiquid / 1.5f)); // use your variable
        float smag = puddle.tile.floor().isLiquid ? 0.8f : 0f, sscl = 25f;
        float length = f * 6f;

        rand.setSeed(puddle.id);
        for(int i = 0; i < 3; i++){
            Tmp.v1.trns(rand.random(360f), rand.random(length));
            float vx = x + Tmp.v1.x, vy = y + Tmp.v1.y;

            Fill.circle(
                vx + Mathf.sin(Time.time + i * 532, sscl, smag),
                vy + Mathf.sin(Time.time + i * 53, sscl, smag),
                f * 5f
            );
        }

        Draw.color();

        if(lightColor.a > 0.001f && f > 0){
            Drawf.light(x, y, 30f * f, lightColor, color.a * f * 0.8f);
        }
    }

}
