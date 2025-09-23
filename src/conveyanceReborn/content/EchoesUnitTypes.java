package conveyanceReborn.content;

import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.stroke;

import arc.graphics.Color;
import arc.graphics.g2d.Lines;
import arc.math.Interp;
import arc.math.Mathf;
import arc.util.Time;
import mindustry.content.Fx;
import mindustry.content.StatusEffects;
import mindustry.entities.Effect;
import mindustry.entities.bullet.ArtilleryBulletType;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.entities.bullet.BulletType;
import mindustry.entities.bullet.ExplosionBulletType;
import mindustry.entities.effect.ExplosionEffect;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.WaveEffect;
import mindustry.entities.effect.WrapEffect;
import mindustry.entities.part.FlarePart;
import mindustry.entities.part.RegionPart;
import mindustry.entities.pattern.ShootPattern;
import mindustry.gen.LegsUnit;
import mindustry.gen.Sounds;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.UnitType;
import mindustry.type.Weapon;
import mindustry.type.ammo.PowerAmmoType;
import mindustry.type.unit.ErekirUnitType;
import mindustry.type.unit.MissileUnitType;
import mindustry.type.weapons.PointDefenseWeapon;

public class EchoesUnitTypes {

    //legs
    public static UnitType enhancedMerui, enhancedCleroi, enhancedAnthicus, enhancedCollaris;

    public static void load(){
    	/** Merui from Vanilla:
    	merui = new ErekirUnitType("merui"){{
            speed = 0.72f;
            drag = 0.11f;
            hitSize = 9f;
            rotateSpeed = 3f;
            health = 680;
            armor = 4f;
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
            targetAir = false;
            researchCostMultiplier = 0f;

            weapons.add(new Weapon("merui-weapon"){{
                shootSound = Sounds.missile;
                mirror = false;
                showStatSprite = false;
                x = 0f;
                y = 1f;
                shootY = 4f;
                reload = 63f;
                cooldownTime = 42f;
                heatColor = Pal.turretHeat;

                bullet = new ArtilleryBulletType(3f, 40){{
                    shootEffect = new MultiEffect(Fx.shootSmallColor, new Effect(9, e -> {
                        color(Color.white, e.color, e.fin());
                        stroke(0.7f + e.fout());
                        Lines.square(e.x, e.y, e.fin() * 5f, e.rotation + 45f);

                        Drawf.light(e.x, e.y, 23f, e.color, e.fout() * 0.7f);
                    }));

                    collidesTiles = true;
                    backColor = hitColor = Pal.techBlue;
                    frontColor = Color.white;

                    knockback = 0.8f;
                    lifetime = 46f;
                    width = height = 9f;
                    splashDamageRadius = 19f;
                    splashDamage = 30f;

                    trailLength = 27;
                    trailWidth = 2.5f;
                    trailEffect = Fx.none;
                    trailColor = backColor;

                    trailInterp = Interp.slope;

                    shrinkX = 0.6f;
                    shrinkY = 0.2f;

                    hitEffect = despawnEffect = new MultiEffect(Fx.hitSquaresColor, new WaveEffect(){{
                        colorFrom = colorTo = Pal.techBlue;
                        sizeTo = splashDamageRadius + 2f;
                        lifetime = 9f;
                        strokeFrom = 2f;
                    }});
                }};
            }});

        }};
        */
        enhancedMerui = new ErekirUnitType("enhanced-merui"){{
        	localizedName = "Enhanced Merui";
        	description = "Fires long-range artillery at enemy targets. Can step over most terrain. Can target flying targets.";
        	details = "While the Merui design is a pinnacle of low-tech locomotion and defense bypass, many realised the necessity to increase its tier to stronger units before long, hence later development as the \"Cleroi\".\nHowever some were enraptured by the first's simplicity, and refused to give way to developmental progress. As such, the 'Enhanced Merui' was designed via copying and interior alteration of the base, combined with increased advancements in the manipulation of materials on a microscopic level. The result was this.\nA mech unit that, while appearing nearly the same, bears vastly superior firepower and durability for its size.";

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

            weapons.add(new Weapon("enhanced-merui-weapon"){{
                shootSound = Sounds.missile;
                mirror = false;
                showStatSprite = true;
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
        
        // Cleroi from Vanilla:
        /**
        cleroi = new ErekirUnitType("cleroi"){{
            speed = 0.6f;
            drag = 0.1f;
            hitSize = 14f;
            rotateSpeed = 3f;
            health = 1100;
            armor = 5f;
            stepShake = 0f;

            legCount = 4;
            legLength = 14f;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -3f;
            legBaseOffset = 5f;
            legMaxLength = 1.1f;
            legMinLength = 0.2f;
            legLengthScl = 0.95f;
            legForwardScl = 0.7f;

            legMoveSpace = 1f;
            hovering = true;

            shadowElevation = 0.2f;
            groundLayer = Layer.legUnit - 1f;

            for(int i = 0; i < 5; i++){
                int fi = i;
                parts.add(new RegionPart("-spine"){{
                    y = 21f / 4f - 45f / 4f * fi / 4f;
                    moveX = 21f / 4f + Mathf.slope(fi / 4f) * 1.25f;
                    moveRot = 10f - fi * 14f;
                    float fin = fi  / 4f;
                    progress = PartProgress.reload.inv().mul(1.3f).add(0.1f).sustain(fin * 0.34f, 0.14f, 0.14f);
                    layerOffset = -0.001f;
                    mirror = true;
                }});
            }

            weapons.add(new Weapon("cleroi-weapon"){{
                shootSound = Sounds.blaster;
                x = 14f / 4f;
                y = 33f / 4f;
                reload = 33f;
                layerOffset = -0.002f;
                alternate = false;
                heatColor = Color.red;
                cooldownTime = 25f;
                smoothReloadSpeed = 0.15f;
                recoil = 2f;

                bullet = new BasicBulletType(3.5f, 30){{
                    backColor = trailColor = hitColor = Pal.techBlue;
                    frontColor = Color.white;
                    width = 7.5f;
                    height = 10f;
                    lifetime = 40f;
                    trailWidth = 2f;
                    trailLength = 4;
                    shake = 1f;

                    trailEffect = Fx.missileTrail;
                    trailParam = 1.8f;
                    trailInterval = 6f;

                    splashDamageRadius = 30f;
                    splashDamage = 43f;

                    hitEffect = despawnEffect = new MultiEffect(Fx.hitBulletColor, new WaveEffect(){{
                        colorFrom = colorTo = Pal.techBlue;
                        sizeTo = splashDamageRadius + 3f;
                        lifetime = 9f;
                        strokeFrom = 3f;
                    }});

                    shootEffect = new MultiEffect(Fx.shootBigColor, new Effect(9, e -> {
                        color(Color.white, e.color, e.fin());
                        stroke(0.7f + e.fout());
                        Lines.square(e.x, e.y, e.fin() * 5f, e.rotation + 45f);

                        Drawf.light(e.x, e.y, 23f, e.color, e.fout() * 0.7f);
                    }));
                    smokeEffect = Fx.shootSmokeSquare;
                    ammoMultiplier = 2;
                }};
            }});

            weapons.add(new PointDefenseWeapon("cleroi-point-defense"){{
                x = 16f / 4f;
                y = -20f / 4f;
                reload = 9f;

                targetInterval = 9f;
                targetSwitchInterval = 12f;
                recoil = 0.5f;

                bullet = new BulletType(){{
                    shootSound = Sounds.lasershoot;
                    shootEffect = Fx.sparkShoot;
                    hitEffect = Fx.pointHit;
                    maxRange = 100f;
                    damage = 38f;
                }};
            }});
        }};
        */
        enhancedCleroi = new ErekirUnitType("enhanced-cleroi"){{
			localizedName = "Enhanced Cleroi";
			description = "Fires dual shells at enemy targets. Targets enemy projectiles with point defense turrets. Can step over most terrain.";
			details = "The Cleroi design was admittedly and inarguably a vast improvement over the Merui, standing a larger and more diverse unit capable of holding its own in more dangerous situations. Much like the Merui, the Cleroi was taken in stride, but some saw the potential for further improvement. By applying similar microscopic material manipulation techniques as used in the Enhanced Merui, the 'Enhanced Cleroi' was born.\nA mech unit which bears vastly superior firepower and durability in the same package, albeit with the now-standard lavender paintjob.";

			Color mainColor = Color.valueOf("9E90E6"); // Slightly more 'lavender' rather than 'baby blue'.
			constructor = LegsUnit::create;

			speed = 0.6f * 1.5f;
			drag = 0.1f * 1.5f;
			hitSize = 14f;
			rotateSpeed = 3f * 1.5f;
			health = 1100 * 2;
			armor = 5f * 1.5f;
			stepShake = 0f;

			legCount = 4;
			legLength = 14f;
			lockLegBase = true;
			legContinuousMove = true;
			legExtension = -3f;
			legBaseOffset = 5f;
			legMaxLength = 1.1f;
			legMinLength = 0.2f;
			legLengthScl = 0.95f;
			legForwardScl = 0.7f;

			legMoveSpace = 1f;
			hovering = true;

			shadowElevation = 0.2f;
			groundLayer = Layer.legUnit - 1f;
			targetAir = true;
			researchCostMultiplier = 0f;

			for(int i = 0; i < 5; i++){
				int fi = i;
				parts.add(new RegionPart("-spine"){{
					y = 21f / 4f - 45f / 4f * fi / 4f;
					moveX = 21f / 4f + Mathf.slope(fi / 4f) * 1.25f;
					moveRot = 10f - fi * 14f;
					float fin = fi  / 4f;
					progress = PartProgress.reload.inv().mul(1.3f).add(0.1f).sustain(fin * 0.34f, 0.14f, 0.14f);
					layerOffset = -0.001f;
					mirror = true;
				}});
			}
			weapons.add(new Weapon("enhanced-cleroi-weapon"){{
				shootSound = Sounds.blaster;
				x = 14f / 4f;
				y = 33f / 4f;
				reload = 33f / 1.5f;
				layerOffset = -0.002f;
				alternate = false;
				heatColor = Color.red;
				cooldownTime = 25f / 1.5f;
				smoothReloadSpeed = 0.15f;
				recoil = 2f;

				bullet = new BasicBulletType(3.5f * 1.5f, (int)(30 * 1.5f)){{
					backColor = trailColor = hitColor = mainColor;
					frontColor = Color.white;
					width = 7.5f;
					height = 10f;
					lifetime = 40f * 1.5f;
					trailWidth = 2f;
					trailLength = (int)(4 * 1.5f);
					shake = 1f;

					trailEffect = Fx.missileTrail;
					trailParam = 1.8f;
					trailInterval = 6f;

					splashDamageRadius = 30f * 1.5f;
					splashDamage = 43f * 2f;

					hitEffect = despawnEffect = new MultiEffect(Fx.hitBulletColor, new WaveEffect(){{
						colorFrom = colorTo = mainColor;
						sizeTo = (splashDamageRadius + 3f) * 1.5f;
						lifetime = 9f * 1.5f;
						strokeFrom = 3f;
					}});

					shootEffect = new MultiEffect(Fx.shootBigColor, new Effect(9, e -> {
						color(Color.white, e.color, e.fin());
						stroke(0.7f + e.fout());
						Lines.square(e.x, e.y, e.fin() * 5f, e.rotation + 45f);

						Drawf.light(e.x, e.y, 23f, e.color, e.fout() * 0.7f);
					}));
					smokeEffect = Fx.shootSmokeSquare;
					ammoMultiplier = 2;
				}};
			}});
			weapons.add(new PointDefenseWeapon("enhanced-cleroi-point-defense"){{
				x = 16f / 4f;
				y = -20f / 4f;
				reload = 9f / 1.5f;

				targetInterval = 9f / 1.5f;
				targetSwitchInterval = 12f / 1.5f;
				recoil = 0.5f;

				bullet = new BulletType(){{
					shootSound = Sounds.lasershoot;
					shootEffect = Fx.sparkShoot;
					hitEffect = Fx.pointHit;
					maxRange = 100f * 1.5f;
					damage = 38f * 1.5f;
				}};
			}});
		}};
		
		/**
		 * BASE ANTHICUS
		 * 
		 * anthicus = new ErekirUnitType("anthicus"){{
            speed = 0.65f;
            drag = 0.1f;
            hitSize = 21f;
            rotateSpeed = 3f;
            health = 2900;
            armor = 7f;
            fogRadius = 40f;
            stepShake = 0f;

            legCount = 6;
            legLength = 18f;
            legGroupSize = 3;
            lockLegBase = true;
            legContinuousMove = true;
            legExtension = -3f;
            legBaseOffset = 7f;
            legMaxLength = 1.1f;
            legMinLength = 0.2f;
            legLengthScl = 0.95f;
            legForwardScl = 0.9f;

            legMoveSpace = 1f;
            hovering = true;

            shadowElevation = 0.2f;
            groundLayer = Layer.legUnit - 1f;

            for(int j = 0; j < 3; j++){
                int i = j;
                parts.add(new RegionPart("-blade"){{
                    layerOffset = -0.01f;
                    heatLayerOffset = 0.005f;
                    x = 2f;
                    moveX = 6f + i * 1.9f;
                    moveY = 8f + -4f * i;
                    moveRot = 40f - i * 25f;
                    mirror = true;
                    progress = PartProgress.warmup.delay(i * 0.2f);
                    heatProgress = p -> Mathf.absin(Time.time + i * 14f, 7f, 1f);

                    heatColor = Pal.techBlue;
                }});
            }

            weapons.add(new Weapon("anthicus-weapon"){{
                shootSound = Sounds.missileLarge;
                x = 29f / 4f;
                y = -11f / 4f;
                shootY = 1.5f;
                showStatSprite = false;
                reload = 130f;
                layerOffset = 0.01f;
                heatColor = Color.red;
                cooldownTime = 60f;
                smoothReloadSpeed = 0.15f;
                shootWarmupSpeed = 0.05f;
                minWarmup = 0.9f;
                rotationLimit = 70f;
                rotateSpeed = 2f;
                inaccuracy = 20f;
                shootStatus = StatusEffects.slow;
                alwaysShootWhenMoving = true;

                rotate = true;

                shoot = new ShootPattern(){{
                    shots = 2;
                    shotDelay = 6f;
                }};

                parts.add(new RegionPart("-blade"){{
                    mirror = true;
                    moveRot = -25f;
                    under = true;
                    moves.add(new PartMove(PartProgress.reload, 1f, 0f, 0f));

                    heatColor = Color.red;
                    cooldownTime = 60f;
                }});

                parts.add(new RegionPart("-blade"){{
                    mirror = true;
                    moveRot = -50f;
                    moveY = -2f;
                    moves.add(new PartMove(PartProgress.reload.shorten(0.5f), 1f, 0f, -15f));
                    under = true;

                    heatColor = Color.red;
                    cooldownTime = 60f;
                }});

                bullet = new BulletType(){{
                    shootEffect = new MultiEffect(Fx.shootBigColor, new Effect(9, e -> {
                        color(Color.white, e.color, e.fin());
                        stroke(0.7f + e.fout());
                        Lines.square(e.x, e.y, e.fin() * 5f, e.rotation + 45f);

                        Drawf.light(e.x, e.y, 23f, e.color, e.fout() * 0.7f);
                    }), new WaveEffect(){{
                        colorFrom = colorTo = Pal.techBlue;
                        sizeTo = 15f;
                        lifetime = 12f;
                        strokeFrom = 3f;
                    }});

                    smokeEffect = Fx.shootBigSmoke2;
                    shake = 2f;
                    speed = 0f;
                    keepVelocity = false;
                    inaccuracy = 2f;

                    spawnUnit = new MissileUnitType("anthicus-missile"){{
                        trailColor = engineColor = Pal.techBlue;
                        engineSize = 1.75f;
                        engineLayer = Layer.effect;
                        speed = 3.7f;
                        maxRange = 6f;
                        lifetime = 60f * 1.5f;
                        outlineColor = Pal.darkOutline;
                        health = 55;
                        lowAltitude = true;

                        parts.add(new FlarePart(){{
                            progress = PartProgress.life.slope().curve(Interp.pow2In);
                            radius = 0f;
                            radiusTo = 35f;
                            stroke = 3f;
                            rotation = 45f;
                            y = -5f;
                            followRotation = true;
                        }});

                        weapons.add(new Weapon(){{
                            shootSound = Sounds.none;
                            shootCone = 360f;
                            mirror = false;
                            reload = 1f;
                            shootOnDeath = true;
                            bullet = new ExplosionBulletType(140f, 25f){{
                                shootEffect = new MultiEffect(Fx.massiveExplosion, new WrapEffect(Fx.dynamicSpikes, Pal.techBlue, 24f), new WaveEffect(){{
                                    colorFrom = colorTo = Pal.techBlue;
                                    sizeTo = 40f;
                                    lifetime = 12f;
                                    strokeFrom = 4f;
                                }});
                            }};
                        }});
                    }};
                }};
            }});
        }};
		 * */
		
		enhancedAnthicus = new ErekirUnitType("enhanced-anthicus"){{
			localizedName = "Enhanced Anthicus";
			description = "Fires powerful missiles that launch homing explosive drones upon detonation. Can step over most terrain.";
			details = "The Anthicus, the Tier III of the mech lines, and the direct upgrade and evo of the Cleroi, was already more than capable of dealing with most threats thanks to its heavy armor and devastating missile arsenal. However, some cried fealty to the design and rose to obsessive preservation when they saw the TIVs rolling up the assembly docks. And thereby applying nanoscopic material composites and advanced circuits, similar to as used in the Enhanced Merui and Cleroi, the 'Enhanced Anthicus' was born. A crystallization of the Anthicus' already formidable design, now with even greater firepower and durability.";

			Color mainColor = Color.valueOf("9E90E6"); // Slightly more 'lavender' rather than 'baby blue'.
			constructor = LegsUnit::create;

			speed = 0.65f * 1.5f;
			drag = 0.1f * 1.5f;
			hitSize = 21f;
			rotateSpeed = 3f * 1.5f;
			health = 2900 * 2;
			armor = 7f * 1.5f;
			fogRadius = 40f;
			stepShake = 0f;

			legCount = 6;
			legLength = 18f;
			legGroupSize = 3;
			lockLegBase = true;
			legContinuousMove = true;
			legExtension = -3f;
			legBaseOffset = 7f;
			legMaxLength = 1.1f;
			legMinLength = 0.2f;
			legLengthScl = 0.95f;
			legForwardScl = 0.9f;

			legMoveSpace = 1f;
			hovering = true;

			shadowElevation = 0.2f;
			groundLayer = Layer.legUnit - 1f;
			targetAir = true;
			researchCostMultiplier = 0f;

			for(int j = 0; j < 3; j++){
				int i = j;
				parts.add(new RegionPart("-blade"){{
					layerOffset = -0.01f;
					heatLayerOffset = 0.005f;
					x = 2f;
					moveX = 6f + i * 1.9f;
					moveY = 8f + -4f * i;
					moveRot = 40f - i * 25f;
					mirror = true;
					progress = PartProgress.warmup.delay(i * 0.2f);
					heatProgress = p -> Mathf.absin(Time.time + i * 14f, 7f, 1f);

					heatColor = mainColor;
				}});
			}
			weapons.add(new Weapon("enhanced-anthicus-weapon"){{
				shootSound = Sounds.missileLarge;
				x = 29f / 4f;
				y = -11f / 4f;
				shootY = 1.5f;
				showStatSprite = true;
				reload = 130f / 1.5f;
				layerOffset = 0.01f;
				heatColor = Color.red;
				cooldownTime = 60f / 1.5f;
				smoothReloadSpeed = 0.15f;
				shootWarmupSpeed = 0.05f;
				minWarmup = 0.9f;
				rotationLimit = 70f;
				rotateSpeed = 2f * 1.5f;
				inaccuracy = 20f;
				shootStatus = StatusEffects.slow;
				alwaysShootWhenMoving = true;

				rotate = true;

				shoot = new ShootPattern(){{
					shots = 2;
					shotDelay = 6f / 1.5f;
				}};

				parts.add(new RegionPart("-blade"){{
					mirror = true;
					moveRot = -25f;
					under = true;
					moves.add(new PartMove(PartProgress.reload, 1f, 0f, 0f));

					heatColor = Color.red;
					cooldownTime = 60f;
				}});

				parts.add(new RegionPart("-blade"){{
					mirror = true;
					moveRot = -50f;
					moveY = -2f;
					moves.add(new PartMove(PartProgress.reload.shorten(0.5f), 1f, 0f, -15f));
					under = true;

					heatColor = Color.red;
					cooldownTime = 60f;
				}});
				bullet = new BulletType(){{
					shootEffect = new MultiEffect(Fx.shootBigColor, new Effect(9, e -> {
						color(Color.white, e.color, e.fin());
						stroke(0.7f + e.fout());
						Lines.square(e.x, e.y, e.fin() * 5f, e.rotation + 45f);

						Drawf.light(e.x, e.y, 23f, e.color, e.fout() * 0.7f);
					}), new WaveEffect(){{
						colorFrom = colorTo = mainColor;
						sizeTo = 15f;
						lifetime = 12f;
						strokeFrom = 3f;
					}});

					smokeEffect = Fx.shootBigSmoke2;
					shake = 2f;
					speed = 0f;
					keepVelocity = false;
					inaccuracy = 2f;

					spawnUnit = new MissileUnitType("enhanced-anthicus-missile"){{
						trailColor = engineColor = mainColor;
						engineSize = 1.75f;
						engineLayer = Layer.effect;
						speed = 3.7f * 1.5f;
						maxRange = 6f * 1.5f;
						lifetime = 60f * 1.5f * 1.5f;
						outlineColor = Pal.darkOutline;
						health = 55 * 2;
						lowAltitude = true;

						parts.add(new FlarePart(){{
							progress = PartProgress.life.slope().curve(Interp.pow2In);
							radius = 0f;
							radiusTo = 35f;
							stroke = 3f;
							rotation = 45f;
							y = -5f;
							followRotation = true;
						}});
						weapons.add(new Weapon(){{
							shootSound = Sounds.none;
							shootCone = 360f;
							mirror = false;
							reload = 1f;
							shootOnDeath = true;
							bullet = new ExplosionBulletType(140f * 2f, 25f * 1.5f){{
								shootEffect = new MultiEffect(Fx.massiveExplosion, new WrapEffect(Fx.dynamicSpikes, mainColor, 24f), new WaveEffect(){{
									colorFrom = colorTo = mainColor;
									sizeTo = 40f * 1.5f;
									lifetime = 12f * 1.5f;
									strokeFrom = 4f;
								}});
							}};
						}});
					}};
				}};
			}});
		}};
		
		/**BASE
		 * 
        collaris = new ErekirUnitType("collaris"){{
            drag = 0.1f;
            speed = 1.1f;
            hitSize = 44f;
            health = 18000;
            armor = 9f;
            rotateSpeed = 1.6f;
            lockLegBase = true;
            legContinuousMove = true;
            legStraightness = 0.6f;
            baseLegStraightness = 0.5f;

            legCount = 8;
            legLength = 30f;
            legForwardScl = 2.1f;
            legMoveSpace = 1.05f;
            rippleScale = 1.2f;
            stepShake = 0.5f;
            legGroupSize = 2;
            legExtension = -6f;
            legBaseOffset = 19f;
            legStraightLength = 0.9f;
            legMaxLength = 1.2f;

            ammoType = new PowerAmmoType(2000);

            legSplashDamage = 32;
            legSplashRange = 32;
            drownTimeMultiplier = 2f;

            hovering = true;
            shadowElevation = 0.4f;
            groundLayer = Layer.legUnit;

            targetAir = false;
            alwaysShootWhenMoving = true;

            weapons.add(new Weapon("collaris-weapon"){{
                shootSound = Sounds.pulseBlast;
                mirror = true;
                rotationLimit = 30f;
                rotateSpeed = 0.4f;
                rotate = true;

                x = 48 / 4f;
                y = -28f / 4f;
                shootY = 64f / 4f;
                recoil = 4f;
                reload = 130f;
                cooldownTime = reload * 1.2f;
                shake = 7f;
                layerOffset = 0.02f;
                shadow = 10f;

                shootStatus = StatusEffects.slow;
                shootStatusDuration = reload + 1f;

                shoot.shots = 1;
                heatColor = Color.red;

                for(int i = 0; i < 5; i++){
                    int fi = i;
                    parts.add(new RegionPart("-blade"){{
                        under = true;
                        layerOffset = -0.001f;
                        heatColor = Pal.techBlue;
                        heatProgress = PartProgress.heat.add(0.2f).min(PartProgress.warmup);
                        progress = PartProgress.warmup.blend(PartProgress.reload, 0.1f);
                        x = 13.5f / 4f;
                        y = 10f / 4f - fi * 2f;
                        moveY = 1f - fi * 1f;
                        moveX = fi * 0.3f;
                        moveRot = -45f - fi * 17f;

                        moves.add(new PartMove(PartProgress.reload.inv().mul(1.8f).inv().curve(fi / 5f, 0.2f), 0f, 0f, 36f));
                    }});
                }

                bullet = new ArtilleryBulletType(5.5f, 260){{
                    collidesTiles = collides = true;
                    lifetime = 70f;
                    shootEffect = Fx.shootBigColor;
                    smokeEffect = Fx.shootSmokeSquareBig;
                    frontColor = Color.white;
                    trailEffect = new MultiEffect(Fx.artilleryTrail, Fx.artilleryTrailSmoke);
                    hitSound = Sounds.none;
                    width = 18f;
                    height = 24f;

                    lightColor = trailColor = hitColor = backColor = Pal.techBlue;
                    lightRadius = 40f;
                    lightOpacity = 0.7f;

                    trailWidth = 4.5f;
                    trailLength = 19;
                    trailChance = -1f;

                    despawnEffect = Fx.none;
                    despawnSound = Sounds.dullExplosion;

                    hitEffect = despawnEffect = new ExplosionEffect(){{
                        lifetime = 34f;
                        waveStroke = 4f;
                        waveColor = sparkColor = trailColor;
                        waveRad = 25f;
                        smokeSize = 0f;
                        smokeSizeBase = 0f;
                        sparks = 10;
                        sparkRad = 25f;
                        sparkLen = 8f;
                        sparkStroke = 3f;
                    }};

                    splashDamage = 85f;
                    splashDamageRadius = 20f;

                    fragBullets = 15;
                    fragVelocityMin = 0.5f;
                    fragRandomSpread = 130f;
                    fragLifeMin = 0.3f;
                    despawnShake = 5f;

                    fragBullet = new BasicBulletType(5.5f, 50){{
                        pierceCap = 2;
                        pierceBuilding = true;

                        homingPower = 0.09f;
                        homingRange = 150f;

                        lifetime = 50f;
                        shootEffect = Fx.shootBigColor;
                        smokeEffect = Fx.shootSmokeSquareBig;
                        frontColor = Color.white;
                        hitSound = Sounds.none;
                        width = 12f;
                        height = 20f;

                        lightColor = trailColor = hitColor = backColor = Pal.techBlue;
                        lightRadius = 40f;
                        lightOpacity = 0.7f;

                        trailWidth = 2.2f;
                        trailLength = 7;
                        trailChance = -1f;

                        collidesAir = false;

                        despawnEffect = Fx.none;
                        splashDamage = 46f;
                        splashDamageRadius = 30f;

                        hitEffect = despawnEffect = new MultiEffect(new ExplosionEffect(){{
                            lifetime = 30f;
                            waveStroke = 2f;
                            waveColor = sparkColor = trailColor;
                            waveRad = 5f;
                            smokeSize = 0f;
                            smokeSizeBase = 0f;
                            sparks = 5;
                            sparkRad = 20f;
                            sparkLen = 6f;
                            sparkStroke = 2f;
                        }}, Fx.blastExplosion);
                    }};
                }};
            }});
        }};
        */
		
		/**
		 * 
		 * 
    /** number of legs this unit has (must have the correct type to function!) 
    public int legCount = 4;
    /** size of groups in which legs move. for example, insects (6 legs) usually move legs in groups of 3. 
    public int legGroupSize = 2;

    /** total length of a leg (both segments) 
    public float legLength = 10f,
    /** how fast individual legs move towards their destination (non-linear) 
    legSpeed = 0.1f,
    /** scale for how far in front (relative to unit velocity) legs try to place themselves; if legs lag behind a unit, increase this number 
    legForwardScl = 1f,
    /** leg offset from the center of the unit 
    legBaseOffset = 0f
    /** scaling for space between leg movements 
    legMoveSpace = 1f,
    /** for legs without "joints", this is how much the second leg sprite is moved "back" by, so it covers the joint region (it's hard to explain without an image) 
    legExtension = 0,
    /** Higher values of this field make groups of legs move less in-sync with each other. 
    legPairOffset = 0,
    /** scaling for how far away legs *try* to be from the body (not their actual length); e.g. if set to 0.5, legs will appear somewhat folded 
    legLengthScl = 1f,
    /** if legStraightness > 0, this is the scale for how far away legs are from the body horizontally 
    legStraightLength = 1f,
    /** maximum length of an individual leg as fraction of real length 
    legMaxLength = 1.75f,
    /** minimum length of an individual leg as fraction of real length 
    legMinLength = 0f,
    /** splash damage dealt when a leg touches the ground 
    legSplashDamage = 0f,
    /** splash damage radius of legs 
    legSplashRange = 5,
    /** how straight the leg base/origin is (0 = circular, 1 = line) 
    baseLegStraightness = 0f,
    // how straight the leg outward angles are (0 = circular, 1 = horizontal line)
    legStraightness = 0f;
    
    */
		
		enhancedCollaris = new ErekirUnitType("enhanced-collaris"){{
			int enhancement1 = 2;
			int enhancement2 = 3;
			localizedName = "Enhanced Collaris";
			description = "Fires powerful artillery shells that fragment into homing shrapnel upon detonation. Can step over most terrain.";
			details = "The Collaris, Tier V of the mech lines, was already a behemoth among mechs, capable of shrugging off most attacks and dealing devastating damage in return. Where no further tiers remained, those who sepecialized in refitting and obsessive tradition stole the show. Applying atomic-scale recrystalization and solidstate quantum entaglement, the 'Enhanced Collaris' was born. The result was nothing short of utterly apocalyptic on the battlefield.";

			Color mainColor = Color.valueOf("9E90E6"); // Slightly more 'lavender' rather than 'baby blue'.
			constructor = LegsUnit::create;

			drag = 0.1f;
			speed = 1.1f * enhancement1;
			hitSize = 44f;
			health = 18000 * 3;
			armor = 9f * 2f;
			rotateSpeed = 1.6f * enhancement1;
			lockLegBase = true;
			legContinuousMove = true;
			legStraightness = 0.6f - 0.2f; // Legs take up slightly more of the circle.
			baseLegStraightness = 0.5f;

			legCount = 8 + 2;
			legLength = 30f;
			legSpeed = 0.1f * 2;
			legLengthScl = 1.2f * 2f;
			legForwardScl = 2.1f * 3f;
			legMoveSpace = 1.05f;
			rippleScale = 1.2f;
			stepShake = 0.5f * 2f;
			legGroupSize = 2;
			legExtension = -6f;
			legBaseOffset = 19f;
			legStraightLength = 0.9f;
			legMaxLength = 1.2f;

			ammoType = new PowerAmmoType(2000 * 3);

			legSplashDamage = 32 * enhancement2;
			legSplashRange = 32 * enhancement1;
			drownTimeMultiplier = 2f * enhancement2;

			hovering = true;
			shadowElevation = 0.4f;
			groundLayer = Layer.legUnit;
			targetAir = false;
			alwaysShootWhenMoving = true;
			researchCostMultiplier = 0f;
			weapons.add(new Weapon("enhanced-collaris-weapon"){{
				shootSound = Sounds.pulseBlast;
				mirror = true;
				rotationLimit = 30f;
				rotateSpeed = 0.4f * enhancement1;
				rotate = true;

				x = 48 / 4f;
				y = -28f / 4f;
				shootY = 64f / 4f;
				recoil = 4f;
				reload = 130f / enhancement1;
				cooldownTime = reload * 1.2f / enhancement1;
				shake = 7f;
				layerOffset = 0.02f;
				shadow = 10f;

				shootStatus = StatusEffects.slow;
				shootStatusDuration = reload + 1f;

				shoot.shots = 1;
				heatColor = Color.red;

				for(int i = 0; i < 5; i++){
					int fi = i;
					parts.add(new RegionPart("-blade"){{
						under = true;
						layerOffset = -0.001f;
						heatColor = mainColor;
						heatProgress = PartProgress.heat.add(0.2f).min(PartProgress.warmup);
						progress = PartProgress.warmup.blend(PartProgress.reload, 0.1f);
						x = 13.5f / 4f;
						y = 10f / 4f - fi * 2f;
						moveY = 1f - fi * 1f;
						moveX = fi * 0.3f;
						moveRot = -45f - fi * 17f;

						moves.add(new PartMove(PartProgress.reload.inv().mul(1.8f).inv().curve(fi / 5f, 0.2f), 0f, 0f, 36f));
					}});
				}
				bullet = new ArtilleryBulletType(5.5f * enhancement1, (int)(260 * enhancement2)){{
					collidesTiles = collides = true;
					lifetime = 70f * enhancement1;
					shootEffect = Fx.shootBigColor;
					smokeEffect = Fx.shootSmokeSquareBig;
					frontColor = Color.white;
					trailEffect = new MultiEffect(Fx.artilleryTrail, Fx.artilleryTrailSmoke);
					hitSound = Sounds.none;
					width = 18f;
					height = 24f;
					lightColor = trailColor = hitColor = backColor = mainColor;
					lightRadius = 40f;
					lightOpacity = 0.7f;
					trailWidth = 4.5f;
					trailLength = (int)(19 * enhancement1);
					trailChance = -1f;
					despawnEffect = Fx.none;
					despawnSound = Sounds.dullExplosion;
					hitEffect = despawnEffect = new ExplosionEffect(){{
						lifetime = 34f * enhancement1;
						waveStroke = 4f;
						waveColor = sparkColor = trailColor;
						waveRad = 25f * enhancement1;
						smokeSize = 0f;
						smokeSizeBase = 0f;
						sparks = 10;
						sparkRad = 25f * enhancement1;
						sparkLen = 8f * enhancement1;
						sparkStroke = 3f;
					}};
					splashDamage = 85f * 3f;
					splashDamageRadius = 20f * enhancement1;
					fragBullets = 15 * enhancement1;
					fragVelocityMin = 0.5f;
					fragRandomSpread = 130f;
					fragLifeMin = 0.3f;
					despawnShake = 5f;
					fragBullet = new BasicBulletType(5.5f * enhancement1, (int)(50 * enhancement2)){{
						pierceCap = 2;
						pierceBuilding = true;
						homingPower = 0.09f * enhancement1;
						homingRange = 150f * enhancement1;
						lifetime = 50f * enhancement1;
						shootEffect = Fx.shootBigColor;
						smokeEffect = Fx.shootSmokeSquareBig;
						frontColor = Color.white;
						hitSound = Sounds.none;
						width = 12f;
						height = 20f;
						lightColor = trailColor = hitColor = backColor = mainColor;
						lightRadius = 40f;
						lightOpacity = 0.7f;
						trailWidth = 2.2f;
						trailLength = (int)(7 * enhancement1);
						trailChance = -1f;
						collidesAir = false;
						despawnEffect = Fx.none;
						splashDamage = 46f * enhancement2;
						splashDamageRadius = 30f * enhancement1;
						hitEffect = despawnEffect = new MultiEffect(new ExplosionEffect(){{
							lifetime = 30f * enhancement1;
							waveStroke = 2f;
							waveColor = sparkColor = trailColor;
							waveRad = 5f * enhancement1;
							smokeSize = 0f;
							smokeSizeBase = 0f;
							sparks = 5;
							sparkRad = 20f * enhancement1;
							sparkLen = 6f * enhancement1;
							sparkStroke = 2f;
						}}, Fx.blastExplosion);
					}};
				}};
			}});
			weapons.add(new Weapon("enhanced-collaris-secondary-weapon"){{ // half stats of main:
				shootSound = Sounds.pulseBlast;
				mirror = true;
				rotationLimit = 30f;
				rotateSpeed = 0.4f * 2f;
				rotate = true;

				// x = 48 / 4f;
				// y = 28f / 4f;
				// we need to offset to make them closer to the center, otherwise they overlap mains.
				x = (24f) / 4f;
				y = (-28f / 2) / 4f;
				shootY = 64f / 4f;
				recoil = 4f;
				reload = 130f / enhancement2;
				cooldownTime = reload * 1.2f / enhancement2;
				shake = 7f;
				layerOffset = 0.02f;
				shadow = 10f;

				shootStatus = StatusEffects.slow;
				shootStatusDuration = reload + 1f;

				shoot.shots = 1;
				heatColor = Color.red;

				for(int i = 0; i < 5; i++){
					int fi = i;
					parts.add(new RegionPart("-blade"){{
						under = true;
						layerOffset = -0.001f;
						heatColor = mainColor;
						heatProgress = PartProgress.heat.add(0.2f).min(PartProgress.warmup);
						progress = PartProgress.warmup.blend(PartProgress.reload, 0.1f);
						x = 13.5f / 4f;
						y = -10f / 4f + fi * 2f;
						moveY = -1f + fi * 1f;
						moveX = fi * 0.3f;
						moveRot = -45f - fi * 17f;

						moves.add(new PartMove(PartProgress.reload.inv().mul(1.8f).inv().curve(fi / 5f, 0.2f), 0f, 0f, 36f));
					}});
				}
				bullet = new ArtilleryBulletType(5.5f * enhancement1, (int)(260 / 2)){{
					collidesTiles = collides = true;
					lifetime = 70f;
					shootEffect = Fx.shootBigColor;
					smokeEffect = Fx.shootSmokeSquareBig;
					frontColor = Color.white;
					trailEffect = new MultiEffect(Fx.artilleryTrail, Fx.artilleryTrailSmoke);
					hitSound = Sounds.none;
					width = 18f;
					height = 24f;
					lightColor = trailColor = hitColor = backColor = mainColor;
					lightRadius = 40f;
					lightOpacity = 0.7f; 
					trailWidth = 4.5f;
					trailLength = (int)(19 / 2);
					trailChance = -1f;
					despawnEffect = Fx.none;
					despawnSound = Sounds.dullExplosion;
					hitEffect = despawnEffect = new ExplosionEffect(){{
						lifetime = 34f;
						waveStroke = 4f;
						waveColor = sparkColor = trailColor;
						waveRad = 25f;
						smokeSize = 0f;
						smokeSizeBase = 0f;
						sparks = 10;
						sparkRad = 25f;
						sparkLen = 8f;
						sparkStroke = 3f;
					}};
					splashDamage = 85f;
					splashDamageRadius = 20f;
					fragBullets = 15;
					fragVelocityMin = 0.5f;
					fragRandomSpread = 130f;
					fragLifeMin = 0.3f;
					despawnShake = 5f;
					fragBullet = new BasicBulletType(5.5f * enhancement1, 50){{
						pierceCap = 2;
						pierceBuilding = true;
						homingPower = 0.09f;
						homingRange = 150f;
						lifetime = 50f;
						shootEffect = Fx.shootBigColor;
						smokeEffect = Fx.shootSmokeSquareBig;
						frontColor = Color.white;
						hitSound = Sounds.none;
						width = 12f;
						height = 20f;
						lightColor = trailColor = hitColor = backColor = mainColor;
						lightRadius = 40f;
						lightOpacity = 0.7f;
						trailWidth = 2.2f;
						trailLength = (int)(7);
						trailChance = -1f;
						collidesAir = false;
						despawnEffect = Fx.none;
						splashDamage = 46f;
						splashDamageRadius = 30f;
						hitEffect = despawnEffect = new MultiEffect(new ExplosionEffect(){{
							lifetime = 30f;
							waveStroke = 2f;
							waveColor = sparkColor = trailColor;
							waveRad = 5f;
							smokeSize = 0f;
							smokeSizeBase = 0f;
							sparks = 5;
							sparkRad = 20f;
							sparkLen = 6f;
							sparkStroke = 2f;
						}}, Fx.blastExplosion);
					}};
				}};
			}});
		}};
    }
  }
								
