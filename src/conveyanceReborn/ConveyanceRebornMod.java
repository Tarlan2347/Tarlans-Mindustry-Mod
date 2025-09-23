package conveyanceReborn;

import java.awt.ItemSelectable;

import arc.Events;
import arc.graphics.Color;
import arc.math.Mathf;
import arc.util.Log;
import arc.util.Time;
import conveyanceReborn.content.EchoesBlocks;
import conveyanceReborn.content.EchoesFx;
import conveyanceReborn.content.EchoesItems;
import conveyanceReborn.content.EchoesLiquids;
import conveyanceReborn.content.EchoesStatusEffects;
import conveyanceReborn.content.EchoesTechTree;
import conveyanceReborn.content.EchoesTurrets;
import conveyanceReborn.content.EchoesUnitTypes;
import conveyanceReborn.content.EchoesWalls;
import conveyanceReborn.type.EchoesLiquid;
import conveyanceReborn.world.meta.EchoesAttribute;
import mindustry.Vars;
import mindustry.content.Blocks;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.entities.abilities.MoveEffectAbility;
import mindustry.entities.bullet.ArtilleryBulletType;
import mindustry.entities.bullet.BulletType;
import mindustry.entities.bullet.ExplosionBulletType;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.WaveEffect;
import mindustry.game.EventType.ContentInitEvent;
import mindustry.game.EventType.Trigger;
import mindustry.gen.Groups;
import mindustry.gen.Sounds;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.mod.Mod;
import mindustry.type.Weapon;
import mindustry.type.unit.MissileUnitType;
import mindustry.world.blocks.defense.turrets.ItemTurret;
import mindustry.world.blocks.defense.turrets.PowerTurret;

public class ConveyanceRebornMod extends Mod{

    public ConveyanceRebornMod(){
        Log.info("Loaded SuperfluousMod constructor.");

        //listen for game load event
        //Events.on(ClientLoadEvent.class, e -> {
        //    //show dialog upon startup
        //    Time.runTask(10f, () -> {
        //        BaseDialog dialog = new BaseDialog("frog");
        //        dialog.cont.add("behold").row();
        //        //mod sprites are prefixed with the mod name (this mod is called 'example-java-mod' in its config)
        //        dialog.cont.image(Core.atlas.find("example-java-mod-frog")).pad(20f).row();
        //        dialog.cont.button("I see", dialog::hide).size(100f, 50f);
        //        dialog.show();
        //    });
        //});
    }
    
    @Override
    public void init(){
	    Events.on(ContentInitEvent.class, e -> {
	    	var afflict = (PowerTurret)Blocks.afflict;
	    	afflict.maxHeatEfficiency = 8f; // Changed from 2 (200% max -> 800% max). H E H .
	    	afflict.heatRequirement = 10f; // Same as old.
	    	afflict.reload = 50f; // half previous.
	    });
        super.init();
    }


    @Override
    public void loadContent(){
        Log.info("Loading Echoes Items...");
        new EchoesItems();
		EchoesItems.load();
        Log.info("Loading Echoes Attributes...");
    	new EchoesAttribute();
		EchoesAttribute.load();
        Log.info("Loading Echoes Status Effects...");
        EchoesFx.load();
        new EchoesStatusEffects();
		EchoesStatusEffects.load();
        Log.info("Loading Echoes Liquids...");
        new EchoesLiquids();
		EchoesLiquids.load();
        Log.info("Loading Echoes Unit Types...");
        new EchoesUnitTypes();
        EchoesUnitTypes.load();
        Log.info("Loading Echoes Blocks...");
        new EchoesBlocks();
		EchoesBlocks.load();
		Log.info("Loading Echoes Walls...");
		new EchoesWalls();
        EchoesWalls.load();
        Log.info("Loading Echoes Turrets...");
        new EchoesTurrets();
        EchoesTurrets.load();
        Log.info("Loading Echoes Tech Trees...");
        EchoesTechTree.load();
        Log.info("Loaded Echoes Reborn!");
        
        // Handle damage to buildings that contain damaging liquids
        
        Events.run(Trigger.update, () -> {
            if(Vars.state.isPaused() || !Vars.state.isGame()) return;

            Groups.build.each(b -> {
                if(b.liquids == null) return;

                // iterate over all liquids stored in this building
                b.liquids.each((liquid, amount) -> {
                    if(!(liquid instanceof EchoesLiquid echoes)) return;
                    if(!echoes.hasDamage || !echoes.damagesContainers) return; // new flag you add

                    float capacity = b.block.liquidCapacity;
                    if(capacity <= 0f) return;

                    float percentFull = amount / capacity;
                    if(percentFull > echoes.containerCorrosionThreshold){
                        float scaling = Mathf.pow(percentFull - echoes.containerCorrosionThreshold, 2f);
                        float dps = echoes.containerDamagePerSecond * scaling;
                        b.damageContinuous(dps * Time.delta);
                    }
                });
                
            });
        });
        

        ((ItemTurret)Blocks.scathe).ammoTypes.put(Items.beryllium, new BulletType(0f, 0f){{
            shootEffect = Fx.shootBig;
            smokeEffect = Fx.shootSmokeMissileColor;
            Color berylGreen = Color.valueOf("92dd7e");
            hitColor = berylGreen;
            ammoMultiplier = 3f;
            rangeChange = (-160);
        	
            spawnUnit = new MissileUnitType("scathe-missile-beryl"){{
                reloadMultiplier = 2.6f;
                speed = 5.6f;
                maxRange = 6f;
                lifetime = 60f * 5.5f;
                outlineColor = Pal.darkOutline;
                engineColor = trailColor = berylGreen;
                engineLayer = Layer.effect;
                engineSize = 2.6f;
                engineOffset = 10f;
                rotateSpeed = 0.28f;
                trailLength = 16;
                missileAccelTime = 50f;
                lowAltitude = true;
                loopSound = Sounds.missileTrail;
                loopSoundVolume = 0.6f;
                deathSound = Sounds.largeExplosion;
                targetAir = true; // Turret will not attack air, but unit can target.
                targetUnderBlocks = false;

                fogRadius = 6f;

                health = 180;

                weapons.add(new Weapon(){{
                    shootCone = 360f;
                    mirror = false;
                    reload = 1f;
                    deathExplosionEffect = Fx.massiveExplosion;
                    shootOnDeath = true;
                    shake = 10f;
                    bullet = new ExplosionBulletType(250f, 40f){{
                        ammoMultiplier = 3f;
                        reloadMultiplier = 2.6f;
                        rangeChange = (-160);
                        hitColor = berylGreen;
                        shootEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheExplosion, Fx.scatheLight, new WaveEffect(){{
                            lifetime = 10f;
                            strokeFrom = 4f;
                            sizeTo = 130f;
                        }});

                        collidesAir = false;
                        buildingDamageMultiplier = 0.1f;
                    }};
                }});

                abilities.add(new MoveEffectAbility(){{
                    effect = Fx.missileTrailSmokeSmall;
                    rotation = 180f;
                    y = -9f;
                    color = Color.grays(0.6f).lerp(berylGreen, 0.5f).a(0.4f);
                    interval = 12f;
                }});
            }};
        }});
        
        ((ItemTurret)Blocks.scathe).ammoTypes.put(EchoesItems.perialight, new BulletType(0f, 0f){{
            shootEffect = Fx.shootBig;
            smokeEffect = Fx.shootSmokeMissileColor;
            Color color = Color.valueOf("44ffdd");
            hitColor = color;
            ammoMultiplier = 1f;
            rangeChange = (800);
        	
            spawnUnit = new MissileUnitType("scathe-missile-perialight"){{
                reloadMultiplier = 0.5f;
                speed = 14.0f;
                maxRange = 6f;
                lifetime = 60f * 5.5f;
                outlineColor = Pal.darkOutline;
                engineColor = trailColor = color;
                engineLayer = Layer.effect;
                engineSize = 3.8f;
                engineOffset = 10f;
                rotateSpeed = 0.8f;
                trailLength = 32;
                missileAccelTime = 120f;
                lowAltitude = true;
                loopSound = Sounds.missileTrail;
                loopSoundVolume = 0.8f;
                deathSound = Sounds.largeExplosion;
                targetAir = true; // Turret will not attack air, but unit can target.
                targetUnderBlocks = false;

                fogRadius = 6f;

                health = 1000;

                weapons.add(new Weapon(){{
                    shootCone = 360f;
                    mirror = false;
                    reload = 1f;
                    deathExplosionEffect = Fx.massiveExplosion;
                    shootOnDeath = true;
                    shake = 15f;
                    bullet = new ExplosionBulletType(2500f, 240f){{
                        ammoMultiplier = 1f;
                        reloadMultiplier = 0.5f;
                        rangeChange = (800);
                        hitColor = color;
                        shootEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheExplosion, Fx.scatheLight, new WaveEffect(){{
                            lifetime = 30f;
                            strokeFrom = 4f;
                            sizeTo = 240f;
                        }});

                        collidesAir = false;
                        buildingDamageMultiplier = 0.3333f;
                        

                        fragLifeMin = 0.2f;
                        fragBullets = 8;
                        fragBullet = new ArtilleryBulletType(6.0f, 300){{
                            buildingDamageMultiplier = 0.3333f;
                            drag = 0.02f;
                            hitEffect = Fx.massiveExplosion;
                            despawnEffect = Fx.scatheSlash;
                            knockback = 0.8f;
                            lifetime = 30f;
                            width = height = 18f;
                            collidesTiles = true;
                            splashDamageRadius = 40f;
                            splashDamage = 500f;
                            backColor = trailColor = hitColor = color;
                            frontColor = Color.white;
                            smokeEffect = Fx.shootBigSmoke2;
                            despawnShake = 7f;
                            lightRadius = 30f;
                            lightColor = color;
                            lightOpacity = 0.5f;

                            trailLength = 32;
                            trailWidth = 3.5f;
                            trailEffect = Fx.none;
                            
                            fragLifeMin = 0.1f;
                            fragBullets = 4;
                            fragBullet = new ArtilleryBulletType(6.0f, 200){{
                                buildingDamageMultiplier = 0.3333f;
                                drag = 0.02f;
                                hitEffect = Fx.massiveExplosion;
                                despawnEffect = Fx.scatheSlash;
                                knockback = 1.2f;
                                lifetime = 20f;
                                width = height = 18f;
                                collidesTiles = true;
                                splashDamageRadius = 160f;
                                splashDamage = 100f;
                                backColor = trailColor = hitColor = color;
                                frontColor = Color.white;
                                smokeEffect = Fx.shootBigSmoke2;
                                despawnShake = 2f;
                                lightRadius = 30f;
                                lightColor = color;
                                lightOpacity = 0.5f;

                                trailLength = 16;
                                trailWidth = 3.5f;
                                trailEffect = Fx.none;
                            }};
                        }};
                    }};
                }});

                abilities.add(new MoveEffectAbility(){{
                    effect = Fx.missileTrailSmokeSmall;
                    rotation = 180f;
                    y = -9f;
                    color = Color.grays(0.6f).lerp(color, 0.5f).a(0.2f);
                    interval = 7f;
                }});
            }};
        }});
    }
}
