package conveyanceReborn.content;

import arc.graphics.Color;
import arc.util.Log;
import conveyanceReborn.graphics.EchoesPal;
import mindustry.content.Blocks;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.content.Liquids;
import mindustry.entities.Effect;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.part.RegionPart;
import mindustry.entities.pattern.ShootSpread;
import mindustry.gen.Sounds;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.blocks.defense.turrets.ItemTurret;
import mindustry.world.blocks.defense.turrets.Turret;
import mindustry.world.consumers.ConsumeLiquid;
import mindustry.world.draw.DrawTurret;
import mindustry.world.meta.Env;

public class EchoesTurrets {
	static String cheapDesc = "Brought to you by Cheap Inc - we're the worst!";
	static String enhancedDesc = "We're not just basic, we're better.";
	static String hyperDesc = "Brought to you by [#4099FF]Hyperium Subsidies[]!";
	static String superfluousDesc = "Brought to you by [#FFE357]Superfluous Regards[], where we give only the best...to the worst!";
	static String perialiticDesc = "Brought to you by [#64EBE8]Perialitic Aetheric Technologies[]: our products are out of this reality - and the interstice!";
	static String cheapEnder = "Weaker than the base version.";
	static String enhancedEnder = "Stronger than the base version.";
	static String hyperEnder = "Stronger than the enhanced version.";
	static String superfluousEnder = "Stronger than the hyper version.";
	static String perialiticEnder = "Your warranty has been voided.";
	static String cheapDetails = "While the base model was an effective emplacement for dealing with threats, Cheap Incorporated has taken to heart the myriad requests for a more affordable solution. After much deliberation an alternative has been created for those unable to fund their defense infrastructure - a cheaper, though weaker, compromise.";
	static String enhancedDetails = "The base model was a good start, but it could be better. These unnamed, untrademarked, and unregistered individuals have taken the original design and improved upon it, making it stronger and more reliable for those who can afford a bit more. However, the price remains at a premium.";
	static String hyperDetails = "The enhanced model was an effective upgrade. But Hyperium Subsidies saw only poor execution combined with limitless potential - best placed instead in the hands of government-backed Hyperium-based defense R&D labs. With their funding, they have created a far more powerful version of the original design, capable of dealing with even the most extreme threats. The price is high, but so is the quality.";
	static String superfluousDetails = "Superfluous Regards is always on the lookout for ways to improve upon existing designs. Their latest creation is a testament to their dedication to excellence, taking the already impressive hyper model and pushing it even further through pure, unadulterated atomic-scale subversion! With unparalleled firepower and durability, this turret is the ultimate choice for those who demand the best - and for equally unparalleled prices!";
	static String perialiticDetails = "Perialitic Aetheric Technologies has long been at the forefront of interdimensional research and development. Their latest creation, the perialitic model, is a testament to their expertise in harnessing the power of the interstice itself. By tapping into the very fabric of reality, they have created a turret that is not only incredibly powerful, but also capable of adapting to any threat - no matter how bizarre or otherworldly. However, such cutting-edge technology comes at a steep price, and the warranty has been voided due to the unpredictable nature of interdimensional travel.";
    enum Tier {
        CHEAP(1/2f, 1f/3f, 1f/1.5f, -25f, "Cheap", cheapDesc, cheapEnder, cheapDetails, Color.red),
        ENHANCED(2f, 3f, 1.5f, 25f, "Enhanced", enhancedDesc, enhancedEnder, enhancedDetails, Color.red),
        HYPER(4f, 9f, 2f, 50f, "[#4099FF]Hyper[]", hyperDesc, hyperEnder, hyperDetails, Color.red),
        SUPERFLUOUS(8f, 27f, 4f, 75f, "[#FFE357]Superfluous[]", superfluousDesc, superfluousEnder, superfluousDetails, Color.red),
    	PERIALITIC(84f, 54f, 8f, 100f, "[#64EBE8]Perialitic[]", perialiticDesc, perialiticEnder, perialiticDetails, EchoesPal.perialightDark);

        final float primaryMultiplier, costMultiplier, minorMultiplier, colorShift;
        final String title, desc, ender, details;
        final Color heatColor;
        Tier(float main, float cost, float other, float colorShift, String title, String desc, String ender, String details, Color heatColor) {
            this.primaryMultiplier = main; this.costMultiplier = cost; this.minorMultiplier = other; this.colorShift = colorShift;
            this.title = title; this.desc = desc; this.ender = ender; this.details = details;
            this.heatColor = heatColor;
        }
    }
	
    public static Turret
    cheapBreach, enhancedBreach, hyperBreach, superfluousBreach, perialiticBreach,
    cheapDiffuse, enhancedDiffuse, hyperDiffuse, superfluousDiffuse, perialiticDiffuse;
    public static void load() {
		Log.info("Loading Echoes Turrets");
    	cheapBreach = makeBreach("cheap-breach", Tier.CHEAP);
    	enhancedBreach = makeBreach("enhanced-breach", Tier.ENHANCED);
    	hyperBreach = makeBreach("hyper-breach", Tier.HYPER);
    	superfluousBreach = makeBreach("superfluous-breach", Tier.SUPERFLUOUS);
    	perialiticBreach = makeBreach("perialitic-breach", Tier.PERIALITIC);
    	cheapDiffuse = makeDiffuse("cheap-diffuse", Tier.CHEAP);
    	enhancedDiffuse = makeDiffuse("enhanced-diffuse", Tier.ENHANCED);
    	hyperDiffuse = makeDiffuse("hyper-diffuse", Tier.HYPER);
    	superfluousDiffuse = makeDiffuse("superfluous-diffuse", Tier.SUPERFLUOUS);
    	perialiticDiffuse = makeDiffuse("perialitic-diffuse", Tier.PERIALITIC);
    }
    private static ItemTurret makeBreach(String name, Tier tier) {
        var tr = new ItemTurret(name){{
            localizedName = tier.title + " Breach";
            description = tier.desc + "\n" + Blocks.breach.description + "\n" + tier.ender;
            details = tier.details;

            requirements(Category.turret, ItemStack.mult(Blocks.breach.requirements, tier.costMultiplier));

            Effect sfe = new MultiEffect(Fx.shootBigColor, Fx.colorSparkBig);
            ammo(
                Items.beryllium, new BasicBulletType(7.5f, 85f * tier.primaryMultiplier){{
                    width = 12f; height = 20f; hitSize = 7f;
                    shootEffect = sfe; smokeEffect = Fx.shootBigSmoke;
                    ammoMultiplier = Math.max(1, Math.round(1f * tier.minorMultiplier));
                    pierce = pierceBuilding = true; pierceCap = Math.max(1, Math.round(2f * tier.primaryMultiplier));
                    frontColor = Color.white; backColor = trailColor = Pal.berylShot.shiftHue(tier.colorShift); // Vanilla shiftHue auto-remaps within 0-360, so no need to manual mod. We can simply pass in our desired hue shift.
                    trailWidth = 2.1f; trailLength = 10;
                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    buildingDamageMultiplier = 0.3f * tier.minorMultiplier;
                }},
                Items.tungsten, new BasicBulletType(8f, 95f * tier.primaryMultiplier){{
                    width = 13f; height = 19f; hitSize = 7f;
                    shootEffect = sfe; smokeEffect = Fx.shootBigSmoke;
                    ammoMultiplier = Math.max(1, Math.round(2f * tier.minorMultiplier));
                    pierce = pierceBuilding = true; pierceCap = Math.max(1, Math.round(4f * tier.primaryMultiplier));
                    frontColor = Color.white; backColor = trailColor = Pal.tungstenShot.shiftHue(tier.colorShift); // Vanilla shiftHue auto-remaps within 0-360, so no need to manual mod. We can simply pass in our desired hue shift.
                    trailWidth = 2.2f; trailLength = 11;
                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    rangeChange = (float) (5f*8f) * (float)(Math.log1p(tier.primaryMultiplier)); // logarithmic scaling to avoid excessive range at high tiers.
                    buildingDamageMultiplier = 0.3f * tier.minorMultiplier;
                }},
                Items.carbide, new BasicBulletType(12f, (325f/0.75f) * tier.primaryMultiplier){{
                    width = 15f; height = 21f; hitSize = 7f;
                    shootEffect = sfe; smokeEffect = Fx.shootBigSmoke;
                    ammoMultiplier = Math.max(1, Math.round(2f * tier.minorMultiplier));
                    reloadMultiplier = 0.2f * tier.minorMultiplier;
                    frontColor = Color.white; backColor = trailColor = Color.valueOf("ab8ec5").shiftHue(tier.colorShift); // Vanilla shiftHue auto-remaps within 0-360, so no need to manual mod. We can simply pass in our desired hue shift.
                    trailWidth = 2.2f; trailLength = 11;
                    trailEffect = Fx.disperseTrail; trailInterval = 2f / Math.max(1f, tier.minorMultiplier);
                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    rangeChange = (7f*8f) * (float)(Math.log1p(tier.primaryMultiplier)); // logarithmic scaling to avoid excessive range at high tiers.
                    buildingDamageMultiplier = 0.3f * tier.minorMultiplier;
                    trailRotation = true;
                    fragBullets = Math.max(1, Math.round(3f * Math.max(1f, tier.minorMultiplier / 2f)));
                    fragSpread = 25f / Math.max(1f, tier.minorMultiplier / 2f);
                    fragVelocityMin = 1f;
                    fragBullet = new BasicBulletType(8.1f, 227f * tier.primaryMultiplier){{
                        lifetime = 8f; width = 11f; height = 14f; hitSize = 7f;
                        shootEffect = sfe; frontColor = Color.white; backColor = trailColor = Color.valueOf("ab8ec5").shiftHue(tier.colorShift); // Vanilla shiftHue auto-remaps within 0-360, so no need to manual mod. We can simply pass in our desired hue shift.
                        trailWidth = 1.8f; trailLength = 11;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                        pierce = pierceBuilding = true; pierceCap = Math.max(1, Math.round(2f * tier.primaryMultiplier));
                        buildingDamageMultiplier = 0.2f * tier.minorMultiplier;
                    }};
                }},
                EchoesItems.perialight, new BasicBulletType(14f, 300f * tier.primaryMultiplier){{
					width = 12f; height = 18f; hitSize = 5f;
					shootEffect = sfe; smokeEffect = Fx.shootBigSmoke;
					ammoMultiplier = Math.max(2, Math.round(3f * tier.minorMultiplier));
					pierce = pierceBuilding = true; pierceCap = Math.max(1, Math.round(5f * tier.primaryMultiplier));
					frontColor = EchoesPal.perialightWhite; backColor = trailColor = EchoesPal.perialightDark; // Perialight cyan. YAYYYY.
					trailWidth = 2.3f; trailLength = 12;
					hitEffect = despawnEffect = Fx.hitBulletColor.wrap(EchoesPal.perialightDark);
					buildingDamageMultiplier = 0.3f * tier.minorMultiplier;
					trailRotation = true;
					fragBullets = Math.max(2, Math.round(4f * Math.max(1f, tier.minorMultiplier / 2f)));
					fragSpread = 20f / Math.max(1f, tier.minorMultiplier / 2f);
					fragVelocityMin = 1f;
					fragBullet = new BasicBulletType(9f, 250f * tier.primaryMultiplier){{
						lifetime = 8f; width = 12f; height = 18f; hitSize = 5f;
						shootEffect = sfe; frontColor = EchoesPal.perialightWhite; backColor = trailColor = EchoesPal.perialightDark; // Perialight cyan. YAYYYY.
						trailWidth = 1.9f; trailLength = 11;
						hitEffect = despawnEffect = Fx.hitBulletColor.wrap(EchoesPal.perialightDark);
						pierce = pierceBuilding = true; pierceCap = Math.max(1, Math.round(3f * tier.primaryMultiplier));
						buildingDamageMultiplier = 0.2f * tier.minorMultiplier;
						fragBullets = Math.max(1, Math.round(2f * Math.max(1f, tier.minorMultiplier / 3f)));
						fragSpread = 15f / Math.max(1f, tier.minorMultiplier / 3f);
						fragVelocityMin = 1f;
						fragBullet = new BasicBulletType(5f, 100f * tier.primaryMultiplier){{
							lifetime = 8f; width = 12f; height = 18f; hitSize = 5f;
							shootEffect = sfe; frontColor = EchoesPal.perialightWhite; backColor = trailColor = EchoesPal.perialightDark; // Perialight cyan. YAYYYY.
							trailWidth = 1.6f; trailLength = 10;
							hitEffect = despawnEffect = Fx.hitBulletColor.wrap(EchoesPal.perialightDark);
							pierce = pierceBuilding = true; pierceCap = Math.max(1, Math.round(2f * tier.primaryMultiplier));
							buildingDamageMultiplier = 0.1f * tier.minorMultiplier;
						}};
					}};
				}}
            );

            shootSound = Sounds.shootAlt;
            targetUnderBlocks = false;
            shake = 1f;
            ammoPerShot = 2;
			maxAmmo = Math.max(1, Math.round(30f * tier.minorMultiplier));

            drawer = new DrawTurret("reinforced-");
            shootY = -2f;
            outlineColor = Pal.darkOutline;
            size = 3;
            envEnabled |= Env.space;

            range = 190f * (float)(Math.log1p(tier.primaryMultiplier)); // logarithmic scaling to avoid excessive range at high tiers.
            range = Math.max(range, 190f / 2f); // Ensure minimum range to avoid extremely short range at low tiers.
            reload = 40f / tier.minorMultiplier;
            recoil = 2f;
            shootCone = 3f;
            scaledHealth = 180f * tier.primaryMultiplier;
            rotateSpeed = 1.5f * tier.minorMultiplier;

            buildTime = 60f * 9f * tier.costMultiplier;

            coolant = consume(new ConsumeLiquid(Liquids.water, (15f / 60f)));
            coolantMultiplier = 15f;
            heatColor = tier.heatColor;

            limitRange(24f + (float)((range / (190 / 2)) * Math.log1p(this.range))); // Internally added to bullet range on top of base range as a buffer. (tile extension = value / 8). Now buffed (wasn't far enough).
            buildCostMultiplier = Math.min(1, 1.0f / tier.primaryMultiplier); // Using the min function to avoid increasing build time for cheap turrets.
            // Time to build is multiplied by this factor.
            // Build time is decreased but not as fast as cost increase (t.cost > t.other).
            // Higher tiers take longer, but not as long as cost increase might suggest. 
        }};
        return tr;
    }
    private static ItemTurret makeDiffuse(String name, Tier tier) {
		var tr = new ItemTurret(name){{
			localizedName = tier.title + " Diffuse";
			description = tier.desc + "\n" + Blocks.diffuse.description + "\n" + tier.ender;
			details = tier.details;

			requirements(Category.turret, ItemStack.mult(Blocks.diffuse.requirements, tier.costMultiplier));
			ammo(
				Items.graphite, new BasicBulletType(8f, 41f * tier.primaryMultiplier){{
					knockback = 4f * tier.primaryMultiplier;
					width = 25f; height = 20f; hitSize = 7f;
					shootEffect = Fx.shootBigColor;
					smokeEffect = Fx.shootSmokeSquareSparse;
					ammoMultiplier = Math.max(1, Math.round(1f * tier.minorMultiplier));
					hitColor = backColor = trailColor = Color.valueOf("ea8878").shiftHue(tier.colorShift);
					frontColor = Pal.redLight.shiftHue(tier.colorShift);
					trailWidth = 6f; trailLength = 3;
					hitEffect = despawnEffect = Fx.hitSquaresColor;
					buildingDamageMultiplier = 0.2f * tier.minorMultiplier;
				}},
				Items.oxide, new BasicBulletType(8f, 120f * tier.primaryMultiplier){{
					knockback = 3f * tier.primaryMultiplier;
					width = 25f; height = 20f; hitSize = 7f;
					shootEffect = Fx.shootBigColor;
					smokeEffect = Fx.shootSmokeSquareSparse;
					ammoMultiplier = Math.max(1, Math.round(2f * tier.minorMultiplier));
					hitColor = backColor = trailColor = Color.valueOf("a0b380").shiftHue(tier.colorShift);
					frontColor = Color.valueOf("e4ffd6").shiftHue(tier.colorShift);
					trailWidth = 6f; trailLength = 3;
					hitEffect = despawnEffect = Fx.hitSquaresColor;
					buildingDamageMultiplier = 0.2f * tier.minorMultiplier;
				}},
				Items.silicon, new BasicBulletType(8f, 35f * tier.primaryMultiplier){{
					knockback = 3f * tier.primaryMultiplier;
					width = 25f; height = 20f; hitSize = 7f;
					homingPower = 0.045f * tier.minorMultiplier;
					shootEffect = Fx.shootBigColor;
					smokeEffect = Fx.shootSmokeSquareSparse;
					ammoMultiplier = Math.max(1, Math.round(1f * tier.minorMultiplier));
					hitColor = backColor = trailColor = Pal.graphiteAmmoBack.shiftHue(tier.colorShift);
					frontColor = Pal.graphiteAmmoFront.shiftHue(tier.colorShift);
					trailWidth = 6f; trailLength = 6;
					hitEffect = despawnEffect = Fx.hitSquaresColor;
					buildingDamageMultiplier = 0.2f * tier.minorMultiplier;
				}},
				EchoesItems.perialight, new BasicBulletType(10f, 150f * tier.primaryMultiplier){{ // Faster-travelling and harder-hitting than oxide.
					knockback = 1f * tier.primaryMultiplier; // Not exactly a knockback specialist.
					width = 20f; height = 15f; hitSize = 6f; // Ironically, it's smaller than the others.
					homingPower = 0.06f * tier.minorMultiplier; // Slightly better homing than silicon, but not by much.
					shootEffect = Fx.shootBigColor; // Same shoot effect as the others, but in perialight cyan.
					smokeEffect = Fx.shootSmokeSquareSparse; // Same smoke effect as the others, but in perialight cyan.
					ammoMultiplier = Math.max(2, Math.round(3f * tier.minorMultiplier)); // Better ammo multiplier than the others - means more shots per ammo.
					hitColor = backColor = trailColor = EchoesPal.perialightDark; // Perialight cyan. YAYYYY.
					frontColor = EchoesPal.perialightWhite; // Pale cyan, almost white.
					trailWidth = 4f; trailLength = 2; // Shorter, thinner trail. Faster speed makes it a bit more visible though.
					hitEffect = despawnEffect = Fx.hitSquaresColor.wrap(EchoesPal.perialightDark); // Same hit effect as the others.
					buildingDamageMultiplier = 0.2f * tier.minorMultiplier; // Same building damage multiplier as the others.
					fragBullets = Math.max(1, Math.round(2f * Math.max(1f, tier.minorMultiplier / 3f)));
					fragSpread = 15f / Math.max(1f, tier.minorMultiplier / 3f);
					fragVelocityMin = 1f;
					fragBullet = new BasicBulletType(5f, 100f * tier.primaryMultiplier){{
						lifetime = 8f; width = 12f; height = 18f; hitSize = 5f;
						shootEffect = Fx.shootBigColor; frontColor = EchoesPal.perialightWhite; backColor = trailColor = EchoesPal.perialightDark; // Perialight cyan. YAYYYY.
						trailWidth = 1.6f; trailLength = 10;
						hitEffect = despawnEffect = Fx.hitBulletColor.wrap(EchoesPal.perialightDark);
						pierce = pierceBuilding = true; pierceCap = Math.max(1, Math.round(2f * tier.primaryMultiplier));
						buildingDamageMultiplier = 0.1f * tier.minorMultiplier;
					}};
				}}
			);
			
			shoot = new ShootSpread(Math.max(1, Math.round(15f * tier.minorMultiplier)), 4f / tier.minorMultiplier);
            coolant = consume(new ConsumeLiquid(Liquids.water, (15f / 60f)));
            coolantMultiplier = 15f;
			inaccuracy = 0.2f;
			velocityRnd = 0.17f;
			shake = 1f;
			ammoPerShot = 3;
			maxAmmo = Math.max(1, Math.round(30f * tier.minorMultiplier));
			consumeAmmoOnce = true;
			targetUnderBlocks = false;
			shootSound = Sounds.shootAltLong;
			drawer = new DrawTurret("reinforced-"){{
					parts.add(new RegionPart("-front"){{
					progress = PartProgress.warmup;
					moveRot = -10f;
					mirror = true;
					moves.add(new PartMove(PartProgress.recoil, 0f, -3, -5f));
		            heatColor = tier.heatColor;
				}});
			}};
            heatColor = tier.heatColor;
			shootY = 5f;
			outlineColor = Pal.darkOutline;
			size = 3;
			envEnabled |= Env.space;
			reload = 30f / tier.minorMultiplier;
			recoil = 2f;
			range = 125f * (float)(Math.log1p(tier.primaryMultiplier)); // logarithmic scaling to avoid excessive range at high tiers.
            range = Math.max(range, 125f / 2f); // Ensure minimum range to avoid extremely short range at low tiers.
			shootCone = 40f;
			scaledHealth = 210f * tier.primaryMultiplier;
			rotateSpeed = 3f * tier.minorMultiplier;
            buildCostMultiplier = Math.min(1, 1.0f / tier.primaryMultiplier); // Using the min function to avoid increasing build time for cheap turrets.

            limitRange(40f + (float)((range / (190 / 2)) * Math.log1p(this.range))); // Internally added to bullet range on top of base range as a buffer. (tile extension = value / 8). Now buffed (wasn't far enough).
		}};
		return tr;
    }
}
