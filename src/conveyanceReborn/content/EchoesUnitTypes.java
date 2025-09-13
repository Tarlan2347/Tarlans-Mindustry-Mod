package conveyanceReborn.content;

import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.stroke;

import arc.graphics.Color;
import arc.graphics.g2d.Lines;
import arc.math.Interp;
import mindustry.content.Blocks;
import mindustry.content.Fx;
import mindustry.entities.Effect;
import mindustry.entities.bullet.ArtilleryBulletType;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.WaveEffect;
import mindustry.gen.LegsUnit;
import mindustry.gen.Legsc;
import mindustry.gen.Sounds;
import mindustry.gen.Unit;
import mindustry.gen.Unitc;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.type.UnitType;
import mindustry.type.Weapon;
import mindustry.type.unit.ErekirUnitType;

public class EchoesUnitTypes {

    //legs
    public static UnitType enhancedMerui;

    public static void load(){
        enhancedMerui = new ErekirUnitType("enhanced-merui"){{
        	localizedName = "Enhanced Merui";
        	description = "Fires long-ramnger artillery at enemy targets. Can step over most terrain. Can target flying targets.";
        	details = "While the Merui design is a pinnacle of low-tech locomotion and defense bypass, many realised the neccessity to increase its tier to stronger units before long, hence later development as the \"Cleroi\".\nHowever some were enraptured by the first's simplicity, and refused to give way to developmental progress. As such, the 'Enhanced Merui' was designed via copying and interior alteration of the base, combined with increased advancements in the manipulation of materials on a microscopic level. The result was this.\nA mech unit that, while appearing nearly the same, bears vastly superior firepower and durability for its size.";

            Color mainColor = Color.valueOf("9e90e6"); // Slightly more 'lavender' rather than 'baby blue'.
        	constructor = LegsUnit::create;

            speed = 0.72f * 1.5f;
            drag = 0.11f * 1.5f;
            hitSize = 9f;
            rotateSpeed = 3f * 1.5f;
            health = 680 * 2;
            armor = 4f * 1.5f;
            legStraightness = 0.3f;
            stepShake = 0f;

            legCount = 6;
            legLength = 8f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -2f;
            legBaseOffset = 3f;
            legMaxLength = 1.1f;
            legMinLength = 0.2f;
            legLengthScl = 0.96f;
            legForwardScl = 1.1f;
            legGroupSize = 3;
            rippleScale = 0.2f;

            legMoveSpace = 1f;
            allowLegStep = true;
            hovering = true;
            legPhysicsLayer = false;

            shadowElevation = 0.1f;
            groundLayer = Layer.legUnit - 1f;
            targetAir = true;
            researchCostMultiplier = 0f;

            weapons.add(new Weapon("merui-weapon"){{
                shootSound = Sounds.missile;
                mirror = false;
                showStatSprite = false;
                x = 0f;
                y = 1f;
                shootY = 4f;
                reload = 63f / 1.5f;
                cooldownTime = 42f / 1.5f;
                heatColor = Pal.turretHeat;

                bullet = new ArtilleryBulletType(3f * 1.5f, (int)(40 * 1.5f)){{
                    shootEffect = new MultiEffect(Fx.shootSmallColor, new Effect(9, e -> {
                        color(Color.white, e.color, e.fin());
                        stroke(0.7f + e.fout());
                        Lines.square(e.x, e.y, e.fin() * 5f, e.rotation + 45f);

                        Drawf.light(e.x, e.y, 23f, e.color, e.fout() * 0.7f);
                    }));

                    collidesTiles = true;
                    collidesAir = true;
                    backColor = hitColor = mainColor;
                    frontColor = Color.white;

                    knockback = 0.8f * 1.5f;
                    lifetime = 46f * 1.5f;
                    width = height = 9f;
                    splashDamageRadius = 19f * 1.5f;
                    splashDamage = 30f * 2f;

                    trailLength = (int)(27 * 1.5f);
                    trailWidth = 2.5f;
                    trailEffect = Fx.none;
                    trailColor = backColor;

                    trailInterp = Interp.slope;

                    shrinkX = 0.6f;
                    shrinkY = 0.2f;

                    hitEffect = despawnEffect = new MultiEffect(Fx.hitSquaresColor, new WaveEffect(){{
                        colorFrom = colorTo = mainColor;
                        sizeTo = (splashDamageRadius + 2f) * 1.5f;
                        lifetime = 9f * 1.5f;
                        strokeFrom = 2f;
                    }});
                }};
            }});
        }};
    }
}
