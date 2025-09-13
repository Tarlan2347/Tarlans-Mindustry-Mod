package conveyanceReborn.content;

import static mindustry.type.ItemStack.with;

import arc.graphics.Color;
import arc.math.Interp;
import arc.math.Mathf;
import conveyanceReborn.world.blocks.defense.EchoesRegenProjector_2;
import conveyanceReborn.world.blocks.distribution.MultiDuct;
import conveyanceReborn.world.blocks.power.EchoesBeamNode;
import conveyanceReborn.world.blocks.power.MultiBeamNode;
import conveyanceReborn.world.meta.EchoesAttribute;
import mindustry.content.Blocks;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.content.Liquids;
import mindustry.content.StatusEffects;
import mindustry.content.UnitTypes;
import mindustry.entities.UnitSorts;
import mindustry.entities.abilities.ForceFieldAbility;
import mindustry.entities.abilities.MoveEffectAbility;
import mindustry.entities.bullet.ArtilleryBulletType;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.entities.bullet.BulletType;
import mindustry.entities.bullet.ExplosionBulletType;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.RadialEffect;
import mindustry.entities.effect.WaveEffect;
import mindustry.entities.part.DrawPart.PartMove;
import mindustry.entities.part.DrawPart.PartProgress;
import mindustry.entities.part.RegionPart;
import mindustry.entities.part.ShapePart;
import mindustry.entities.pattern.ShootAlternate;
import mindustry.gen.LegsUnit;
import mindustry.gen.Sounds;
import mindustry.graphics.CacheLayer;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.type.LiquidStack;
import mindustry.type.Weapon;
import mindustry.type.unit.MissileUnitType;
import mindustry.world.Block;
import mindustry.world.blocks.defense.Wall;
import mindustry.world.blocks.defense.turrets.ItemTurret;
import mindustry.world.blocks.distribution.DuctRouter;
import mindustry.world.blocks.distribution.Junction;
import mindustry.world.blocks.environment.Floor;
import mindustry.world.blocks.environment.OreBlock;
import mindustry.world.blocks.environment.Prop;
import mindustry.world.blocks.environment.StaticWall;
import mindustry.world.blocks.liquid.Conduit;
import mindustry.world.blocks.payloads.PayloadMassDriver;
import mindustry.world.blocks.power.BeamNode;
import mindustry.world.blocks.power.LongPowerNode;
import mindustry.world.blocks.power.ThermalGenerator;
import mindustry.world.blocks.production.AttributeCrafter;
import mindustry.world.blocks.production.BeamDrill;
import mindustry.world.blocks.production.Drill;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.world.blocks.production.HeatCrafter;
import mindustry.world.blocks.units.UnitFactory;
import mindustry.world.blocks.units.UnitFactory.UnitPlan;
import mindustry.world.consumers.ConsumeLiquid;
import mindustry.world.draw.DrawArcSmelt;
import mindustry.world.draw.DrawBlurSpin;
import mindustry.world.draw.DrawCircles;
import mindustry.world.draw.DrawDefault;
import mindustry.world.draw.DrawFlame;
import mindustry.world.draw.DrawGlowRegion;
import mindustry.world.draw.DrawHeatInput;
import mindustry.world.draw.DrawHeatRegion;
import mindustry.world.draw.DrawLiquidRegion;
import mindustry.world.draw.DrawLiquidTile;
import mindustry.world.draw.DrawMulti;
import mindustry.world.draw.DrawPulseShape;
import mindustry.world.draw.DrawRegion;
import mindustry.world.draw.DrawShape;
import mindustry.world.draw.DrawTurret;
import mindustry.world.meta.Attribute;
import mindustry.world.meta.BlockGroup;
import mindustry.world.meta.Env;

public class EchoesBlocks {
    public static Block
    

    //environment
    dust, looseUmbrelith, umbrelith, verlith, umbrelithTiles, cobaltMoss, violusIntrusion, nyctum, umbrelithEnvironmentWall, verlithWall,
    //boulders
    umbrelithBoulder,
    //old metal floors
    //new metal floors
    //colored
    //ores
    oreVerdantine, oreBrimnite,
    //wall ores
    //crafting
    verdantineProcessor, nyctumExtractor,
    enhancedSiliconArcFurnace, hyperSiliconArcFurnace, superfluousSiliconArcFurnace, enhancedSurgeCrucible,
    //crafting - erekir
    //sandbox
    //defense
    umbrelithWallSmall, umbrelithWallMedium, verdantineWallSmall, verdantineWallMedium,
    smallRfGen, mediumRfGen, largeRfGen,
    //walls - erekir
    //defense - erekir
    //campaign only
    //transport
    transportTube, transportTubeRouter, transportTubeJunction, pipe, enhancedLargePayloadMassDriver,
    //transport - alternate
    //liquid
    //liquid - reinforced
    //power
    //power - erekir
    enhancedTurbineCondenser, enhancedVentCondenser,
    hyperTurbineCondenser, hyperVentCondenser,
    superfluousTurbineCondenser,
    beamRelay, enhancedBeamNode, enhancedBeamRelay, enhancedBeamTower, enhancedBeamLink, // Lots o' connectors now.
    //production
    oreDrill, oreDrillSmall,
    enhancedPlasmaBore, hyperPlasmaBore, superfluousPlasmaBore,
    //storage
    //storage - erekir
    //turrets
    kilo,
    enhancedScathe,
    //turrets - erekir
    //units
    //units - erekir
    enhancedMechFabricator;
    //payloads
    //logic
    //campaign
    
    public static void load(){
    	int defaultHealth = 40;
    	// As per the vanilla game's default heath setting if undefined.
    	int voidHealth = (int)(defaultHealth * 2);
    	// Generally, void blocks have 200% 'default' health.

    	// Start Region Environment
        dust = new Floor("dust"){{
            speedMultiplier = 0.95f;
            variants = 11;
            itemDrop = EchoesItems.dust;
            playerUnmineable = true;
            // While some blocks are mineable traditionally, attributes will affect certain production blocks that can make dust or umbrelith even if drills cannot get at it - noteably in the later game stages, I think.
            attributes.set(EchoesAttribute.dust, 1.00f);
            attributes.set(EchoesAttribute.umbrelith, 0.1f);
            attributes.set(EchoesAttribute.bioactivity, 0.2f);
            attributes.set(EchoesAttribute.verdantine, 0.1f);
        }};
        
        looseUmbrelith = new Floor("loose-umbrelith"){{
            speedMultiplier = 0.9f;
            variants = 2;
            itemDrop = EchoesItems.umbrelith;
            playerUnmineable = false;
            attributes.set(EchoesAttribute.dust, 0.7f);
            attributes.set(EchoesAttribute.umbrelith, 1.0f);
            attributes.set(EchoesAttribute.bioactivity, 0.3f);
            attributes.set(EchoesAttribute.verdantine, 0.2f);
        }};
        
        umbrelith = new Floor("umbrelith"){{
            speedMultiplier = 1.10f;
            variants = 3;
            playerUnmineable = true;
            attributes.set(EchoesAttribute.dust, 0.3f);
            attributes.set(EchoesAttribute.umbrelith, 0.3f);
            attributes.set(EchoesAttribute.bioactivity, 0.8f);
            attributes.set(EchoesAttribute.verdantine, 0.3f);
        }};
        
        verlith = new Floor("verlith"){{
            speedMultiplier = 1.00f;
            variants = 3;
            playerUnmineable = true;
            attributes.set(EchoesAttribute.dust, 0.3f);
            attributes.set(EchoesAttribute.umbrelith, 0.1f);
            attributes.set(EchoesAttribute.bioactivity, 0.3f);
            attributes.set(EchoesAttribute.verdantine, 0.8f);
        }};
        
        umbrelithTiles = new Floor("umbrelith-tiles"){{
            speedMultiplier = 1.20f;
            variants = 9;
            playerUnmineable = true;
            attributes.set(EchoesAttribute.dust, 0.08f);
            attributes.set(EchoesAttribute.umbrelith, 0.18f);
            attributes.set(EchoesAttribute.bioactivity, 0.01f);
            attributes.set(EchoesAttribute.verdantine, 0.0f);
        }};
        
        cobaltMoss = new Floor("cobalt-moss"){{
            speedMultiplier = 0.7f;
            variants = 3;
            playerUnmineable = true;
            attributes.set(EchoesAttribute.dust, 0.2f);
            attributes.set(EchoesAttribute.umbrelith, 0.05f);
            attributes.set(EchoesAttribute.bioactivity, 1.0f);
            attributes.set(EchoesAttribute.verdantine, 0.05f);
        }};
        
        violusIntrusion = new Floor("violus-intrusion"){{
            speedMultiplier = 0.3f;
            variants = 1;
            playerUnmineable = true;
            attributes.set(EchoesAttribute.dust, 0.1f);
            attributes.set(EchoesAttribute.umbrelith, 1.15f);
            attributes.set(EchoesAttribute.bioactivity, 1.8f);
            attributes.set(EchoesAttribute.verdantine, 0.0f);
        }};
        
        nyctum = new Floor("pooled-nyctum"){{
            drownTime = 60*15; // Ticks by number of seconds 
            status = EchoesStatusEffects.nycticAssimilation;
            statusDuration = 60*10;
            speedMultiplier = 0.333f;
            variants = 12;
            liquidDrop = EchoesLiquids.nyctum;
            isLiquid = true;
            cacheLayer = CacheLayer.tar;
        }};
        
        umbrelithEnvironmentWall = new StaticWall("umbrelith-environment-wall"){{
            dust.asFloor().wall = umbrelith.asFloor().wall = looseUmbrelith.asFloor().wall = umbrelithTiles.asFloor().wall = nyctum.asFloor().wall = this;
            attributes.set(EchoesAttribute.dust, 0.3f);
            attributes.set(EchoesAttribute.umbrelith, 0.9f);
            attributes.set(EchoesAttribute.bioactivity, 0.8f);
            attributes.set(EchoesAttribute.verdantine, 0.3f);
        }};
        
        verlithWall = new StaticWall("verlith-wall"){{
            dust.asFloor().wall = verlith.asFloor().wall = nyctum.asFloor().wall = this;
            attributes.set(EchoesAttribute.dust, 0.3f);
            attributes.set(EchoesAttribute.umbrelith, 0.3f);
            attributes.set(EchoesAttribute.bioactivity, 0.3f);
            attributes.set(EchoesAttribute.verdantine, 0.8f);
        }};
        
        umbrelithBoulder = new Prop("umbrelith-boulder"){{
            variants = 3;
            customShadow = true;
            umbrelith.asFloor().decoration = dust.asFloor().decoration = this;
        }};
        
        oreVerdantine = new OreBlock("ore-verdantine", EchoesItems.rawVerdantine){{
        	variants = 5;
            oreDefault = true;
            oreThreshold = 0.864f;
            oreScale = 24.904762f;
            attributes.set(EchoesAttribute.dust, 0.015f);
            attributes.set(EchoesAttribute.umbrelith, 0.0f);
            attributes.set(EchoesAttribute.bioactivity, 0.05f);
            attributes.set(EchoesAttribute.verdantine, 1.2f);
        }};
        oreBrimnite = new OreBlock("ore-brimnite", EchoesItems.brimnite){{
        	variants = 5;
            oreDefault = true;
            oreThreshold = 0.864f;
            oreScale = 24.904762f;
            attributes.set(EchoesAttribute.dust, 0.019f);
            attributes.set(EchoesAttribute.umbrelith, 0.0f);
            attributes.set(EchoesAttribute.bioactivity, 0.00f);
            attributes.set(EchoesAttribute.verdantine, 0.08f);
        }};
        
    	// End Region Environment
        
        // Start Region Crafting
        
        verdantineProcessor = new GenericCrafter("verdantine-processor"){{
            requirements(Category.crafting, with(EchoesItems.umbrelith, 60));

            craftEffect = Fx.pulverizeSmall;
            outputItems = ItemStack.with(EchoesItems.verdantine, 1, EchoesItems.dust, 0.5f);
            craftTime = 60f;
            size = 2;
            hasItems = true;
            itemCapacity = 10;
            drawer = new DrawMulti(new DrawDefault(), new DrawFlame(Color.valueOf("ccff85")));
            ambientSound = Sounds.smelter;
            ambientSoundVolume = 0.07f;

            consumeItems(with(EchoesItems.rawVerdantine, 2, EchoesItems.brimnite, 1));
            squareSprite = false;
        }};
        
        nyctumExtractor = new GenericCrafter("nyctum-extractor"){{
            float secondsToCraft = 3f;
            squareSprite = false;

            requirements(Category.crafting, with(Items.titanium, 100, Items.surgeAlloy, 75,
                                                 Items.graphite, 180, Items.silicon, 120));

            // liquids are per-second → divide by 60 for per-tick
            outputLiquid = new LiquidStack(EchoesLiquids.nyctum, 12f / 60f);
            consumeLiquids(LiquidStack.with(Liquids.oil, 48f / 60f, Liquids.cryofluid, 32f / 60f));

            // items are per-cycle → scale by secondsToCraft to express "X per second"
            consumeItems(with(Items.phaseFabric, 2f * secondsToCraft,          // 2/s → 6 per 3s
                              Items.coal,       5f * secondsToCraft,          // 5/s → 15 per 3s
                              Items.sand,       3f * secondsToCraft));        // 3/s → 9 per 3s

            consumePower(380f / 60f);                                          // 380/s

            size = 3;
            hasPower = hasItems = hasLiquids = outputsLiquid = true;
            rotate = false; solid = true; envEnabled = Env.any;

            // visuals
            drawer = new DrawMulti(
                new DrawRegion("-bottom"),
                new DrawLiquidTile(Liquids.cryofluid, 4) {{alpha = 0.5f; drawLiquidLight = false; }}, // alpha allows for rendering of both 'base' liquids
                new DrawLiquidTile(Liquids.oil, 4) {{alpha = 0.5f; drawLiquidLight = false; }},
                new DrawLiquidTile(EchoesLiquids.nyctum, 4){{ drawLiquidLight = false;}}, // Nyctum 'overwrites' both base liquids visually.
                new DrawRegion("-rotator"){{ spinSprite = true; rotateSpeed = 2f; }},
                new DrawGlowRegion(){{
                    alpha = 0.7f;
                    color = Color.valueOf("422c5f");
                    glowIntensity = 0.5f;
                    glowScale = 6f;
                }},
                new DrawDefault()

            );

            liquidCapacity = 300f;
            itemCapacity = 30;
            craftTime = 60f * secondsToCraft;     // 3 seconds per cycle
            lightLiquid = EchoesLiquids.nyctum;
        }};
        
        enhancedSiliconArcFurnace = new GenericCrafter("enhanced-silicon-arc-furnace"){{
        	localizedName = "Enhanced Silicon Arc Furnace";
        	description = "Refines silicon from sand and graphite.\nHas better ratios than the base version.";
        	requirements(Category.crafting, ItemStack.mult(Blocks.siliconArcFurnace.requirements, 3));
            squareSprite = false;
            craftEffect = Fx.none;
            outputItem = new ItemStack(Items.silicon, 4 * 2);
            craftTime = 50f;
            size = 3;
            hasPower = true;
            hasLiquids = false;
            envEnabled |= Env.space | Env.underwater;
            envDisabled = Env.none;
            itemCapacity = 30 * 2;
            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawArcSmelt(), new DrawDefault());
            fogRadius = 3;
            ambientSound = Sounds.smelter;
            ambientSoundVolume = 0.12f;

            consumeItems(with(Items.graphite, 1 * 1.5f, Items.sand, 4 * 1.5f));
            consumePower(5f * 1.5f);
        }};
        
        hyperSiliconArcFurnace = new GenericCrafter("hyper-silicon-arc-furnace"){{
        	localizedName = "Hyper Silicon Arc Furnace";
        	description = "Brought to you by Hyperium Subsidies, this silicon arc furnace refines silicon from sand and graphite.\nHas better ratios than the enhanced version.";
        	requirements(Category.crafting, ItemStack.mult(EchoesBlocks.enhancedSiliconArcFurnace.requirements, 3));
            squareSprite = false;
            craftEffect = Fx.none;
            outputItem = new ItemStack(Items.silicon, 4 * 2 * 2);
            craftTime = 50f;
            size = 3;
            hasPower = true;
            hasLiquids = false;
            envEnabled |= Env.space | Env.underwater;
            envDisabled = Env.none;
            itemCapacity = 30 * 2 * 2;
            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawArcSmelt(), new DrawDefault());
            fogRadius = 3;
            ambientSound = Sounds.smelter;
            ambientSoundVolume = 0.12f;

            consumeItems(with(Items.graphite, 1 * 1.5f * 1.5f, Items.sand, 4 * 1.5f * 1.5f));
            consumePower(5f * 1.5f * 1.5f);
        }};
        
        superfluousSiliconArcFurnace = new GenericCrafter("superfluous-silicon-arc-furnace"){{
        	localizedName = "Superfluous Silicon Arc Furnace";
        	description = "Brought to you by Superfluous Regards TM, this silicon arc furnace refines silicon from sand and graphite.\nHas better ratios than the hyper version.";
        	requirements(Category.crafting, ItemStack.mult(EchoesBlocks.hyperSiliconArcFurnace.requirements, 5));
            squareSprite = false;
            craftEffect = Fx.none;
            outputItem = new ItemStack(Items.silicon, 4 * 2 * 2 * 3);
            craftTime = 50f;
            size = 3;
            hasPower = true;
            hasLiquids = false;
            envEnabled |= Env.space | Env.underwater;
            envDisabled = Env.none;
            itemCapacity = 30 * 2 * 2 * 2;
            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawArcSmelt(), new DrawDefault());
            fogRadius = 3;
            ambientSound = Sounds.smelter;
            ambientSoundVolume = 0.12f;

            consumeItems(with(Items.graphite, 1 * 1.5f * 1.5f * 2f, Items.sand, 4 * 1.5f * 1.5f * 2f));
            consumePower(5f * 1.5f * 1.5f * 2f);
        }};
        
        enhancedSurgeCrucible = new HeatCrafter("enhanced-surge-crucible"){{
        	localizedName = "Enhanced Surge Crucible";
        	description = "Creates Surge Alloy from silicon and metals constituent in slag. Requires heat.\nMore efficient than the base version.";
        	requirements(Category.crafting, ItemStack.mult(Blocks.surgeCrucible.requirements, 3));
        	hasItems = true;
        	hasLiquids = true;
        	hasPower = true;

            size = 3;

            itemCapacity = 20 * 2;
            heatRequirement = 10f * 1.5f;
            maxEfficiency = 4f * 1.5f;
            craftTime = 60f * 3f;
            liquidCapacity = (80f * 2) * 5;

            ambientSound = Sounds.smelter;
            ambientSoundVolume = 0.9f;

            outputItem = new ItemStack(Items.surgeAlloy, (int)(1 * 2f));

            craftEffect = new RadialEffect(Fx.surgeCruciSmoke, 4, 90f, 5f);

            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawCircles(){{
                color = Color.valueOf("ffc073").a(0.24f);
                strokeMax = 2.5f;
                radius = 10f;
                amount = 3;
            }}, new DrawLiquidRegion(Liquids.slag), new DrawDefault(), new DrawHeatInput(),
            new DrawHeatRegion(){{
                color = Color.valueOf("ff6060ff");
            }},
            new DrawHeatRegion("-vents"){{
                color.a = 1f;
            }});

            consumeItem(Items.silicon, (int)(3 * 1.5f));
            consumeLiquid(Liquids.slag, (40f * 1.5f) / 60f);
            consumePower(1.5f * 1.5f);
        }};

        
        // End Region Crafting
        
    	// Start Region Defense
    	
    	int wallHealthMultiplier = 4;
        umbrelithWallSmall = new Wall("umbrelith-wall-small"){{
            size = 1;
            requirements(Category.defense, with(EchoesItems.umbrelith, 6));
            scaledHealth = (voidHealth * (wallHealthMultiplier + 1)); // Effective health: 40 * 2 * 5 * 1.1 = 440 health
            armor = 1;
            buildCostMultiplier = 1.0f;
        }};
        
        umbrelithWallMedium = new Wall("umbrelith-wall-medium"){{
        	size = 2;
            requirements(Category.defense, ItemStack.mult(umbrelithWallSmall.requirements, 4));
            scaledHealth = (voidHealth * (wallHealthMultiplier + 1)); // Effective health: 40 * 2 * 5 * 1.1 * 4 = 1760 health
            armor = 2;
            buildCostMultiplier = 1.0f;
        }};
        
        // Not good walls, but fast to place.
        verdantineWallSmall = new Wall("verdantine-wall-small"){{
            size = 1;
            requirements(Category.defense, with(EchoesItems.verdantine, 6));
            scaledHealth = (voidHealth * wallHealthMultiplier); // Effective health: 40 * 2 * 4 = 320 health
            armor = 0;
            buildCostMultiplier = 0.333f;
        }};
        
        verdantineWallMedium = new Wall("verdantine-wall-medium"){{
            size = 2;
            requirements(Category.defense, ItemStack.mult(verdantineWallSmall.requirements, 4));
            scaledHealth = (voidHealth * wallHealthMultiplier); // Effective health: 40 * 2 * 4 * 4 = 1280 health
            armor = 0;
            buildCostMultiplier = 0.333f;
        }};
        
        smallRfGen = new EchoesRegenProjector_2("small-rf-gen"){{
        	localizedName = "Small Regenerative Field Generator";
        	description = "A small, short-range regenerative field generator, requiring [#596ab8]water[] and power to operate. Coal can be used as a booster to increase its range and healing rate.\n\n[slate]Though more expensive, power-consumptive, and coolant-requiring than most equally-sized regeneration units, multiple units can stack their healing effects if overlapping, and their square field allows for easier planning.[]";
        	// Select in a variable a liquid, here water, that can be passed into the colors and consumeLiquid functions.
            
            requirements(Category.effect, with(Items.lead, 20, Items.metaglass, 20, Items.titanium, 10));
            squareSprite = false;
            size = 1;
            baseColor = Color.valueOf("596ab8"); // Soft blue - Normal color
            boostColor = Color.valueOf("fffb85"); // Dutch Pink - Boost color
            itemCapacity = 10;
            liquidCapacity = 50f;
            hasLiquids = true;
            hasPower = true;
            hasItems = true;
            
            consumePower(30f / 60); // 30 power per second, always on
            consumeItems(with(Items.coal, 1.0f)).optional(true, true); // 1 coal per cycle, optional, is booster
            consumeLiquid(Liquids.water, 0.5f / 60f).optional(false, false); // 0.5 per second, optional, is NOT booster
            
            range = 8; // 8 tiles radius
            rangeBoost = 4f; // + 2 tiles when booster is present.
            healPercent = 3f / 60f; // full heal in ~33 seconds
            optionalMultiplier = 1.5f; // 50% stronger when booster is present.
            optionalUseTime = 60f * 5f; // 5 seconds per booster cycle.
            
            ambientSound = Sounds.hum;
			ambientSoundVolume = 0.03f;
            Color col = Color.valueOf("596ab8");
			lightRadius = 4 * 8f; // Tiles are 8x8, so 4 tiles radius.
            
            drawer = new DrawMulti(
            		new DrawRegion("-bottom"),
            		new DrawLiquidTile(Liquids.water, 4f / 4f){{ alpha = 1.0f; drawLiquidLight = false; }},
            		new DrawDefault(),
            		new DrawGlowRegion(){{ color = col; }},
            		new DrawPulseShape(false){{ layer = Layer.effect; color = col; }},
            		new DrawShape(){{ layer = Layer.effect; radius = 3.5f / 3; useWarmupRadius = true; timeScl = 2f; color = col; }}
					);
        }};

        mediumRfGen = new EchoesRegenProjector_2("med-rf-gen"){{
			localizedName = "Medium Regenerative Field Generator";
			description = "A medium, moderate-range regenerative field generator, requiring [#6ecdec]cryofluid[] and power to operate. Silicon can be used as a booster to increase its range and healing rate.\n\n[slate]Though more expensive, power-consumptive, and coolant-requiring than most equally-sized regeneration units, multiple units can stack their healing effects if overlapping, and their square field allows for easier planning.[]";
			// Select in a variable a liquid, here water, that can be passed into the colors and consumeLiquid functions.
			
			requirements(Category.effect, with(Items.titanium, 160, Items.metaglass, 80, Items.plastanium, 50, Items.graphite, 30));
			squareSprite = false;
			size = 2;
			baseColor = Color.valueOf("6ecdec"); // Soft blue - Normal color
			boostColor = Color.valueOf("fffb85"); // Dutch Pink - Boost color
			itemCapacity = 20;
			liquidCapacity = 100f;
			hasLiquids = true;
			hasPower = true;
			hasItems = true;
			
			consumePower(150 / 60); // 90 power per second, always on
			consumeItems(with(Items.silicon, 1.5f)).optional(true, true); // 1 coal per cycle, optional, is booster
			consumeLiquid(Liquids.cryofluid, 2f / 60f).optional(false, false); // 1 per second, optional, is NOT booster
			
			range = 16; // 16 tiles radius
			rangeBoost = 8f; // + 4 tiles when booster is present.
			healPercent = 9f / 60f; // full heal in ~11 seconds
			optionalMultiplier = 1.85f; // 50% stronger when booster is present.
			optionalUseTime = 60f * 5f; // 5 seconds per booster cycle.
			
			ambientSound = Sounds.hum;
			ambientSoundVolume = 0.04f;
			Color col = Color.valueOf("6ecdec");
			emitLight = true;
			lightColor = col;
			lightRadius = 16 * 8f; // Tiles are 8x8, so 16 tiles radius.
            
            drawer = new DrawMulti(
            		new DrawRegion("-bottom"),
            		new DrawLiquidTile(Liquids.cryofluid, 4f / 4f){{ alpha = 1.0f; drawLiquidLight = true; }},
            		new DrawDefault(),
            		new DrawGlowRegion(){{ color = col; }},
            		new DrawPulseShape(false){{ layer = Layer.effect; color = col; }},
            		new DrawShape(){{ layer = Layer.effect; radius = 3.5f / 2; useWarmupRadius = true; timeScl = 2f; color = col; }}
					);
        }};
        
        largeRfGen = new EchoesRegenProjector_2("large-rf-gen"){{
			localizedName = "Large Regenerative Field Generator";
			description = "A large, long-range regenerative field generator, requiring [#6ecdec]cryofluid[] and power to operate. Phase Fabric can be used as a booster to increase its range and healing rate.\n\n[slate]Though more expensive, power-consumptive, and coolant-requiring than most equally-sized regeneration units, multiple units can stack their healing effects if overlapping, and their square field allows for easier planning.[]";
			// Select in a variable a liquid, here water, that can be passed into the colors and consumeLiquid functions.
			
			requirements(Category.effect, with(Items.titanium, 240, Items.plastanium, 240, Items.surgeAlloy, 180, Items.silicon, 360, Items.metaglass, 50));
			squareSprite = false;
			size = 3;
			baseColor = Color.valueOf("6ecdec"); // Soft blue - Normal color
			boostColor = Color.valueOf("fffb85"); // Dutch Pink - Boost color
			itemCapacity = 40;
			liquidCapacity = 200f;
			hasLiquids = true;
			hasPower = true;
			hasItems = true;
			
			consumePower(600f / 60f); // 600/s. Equivalent to 2/3rds of a single thorium reactor (900/s).
			consumeItems(with(Items.phaseFabric, 1.5f)).optional(true, true); // 2 phase fabric per cycle, optional, is booster
			consumeLiquid(Liquids.cryofluid, 9.0f / 60f).optional(false, false); // 8/s. Equivalent to 1.5x a cryofluid mixer (6/s).
			
			range = 32; // 16 tiles radius
			rangeBoost = 16f; // + 4 tiles when booster is present.
			healPercent = 12f / 60f; // full heal in ~8 seconds
			optionalMultiplier = 2.25f; // +125% stronger when booster is present.
			optionalUseTime = 60f * 4f; // 4 seconds per booster cycle.
			
			ambientSound = Sounds.hum;
			ambientSoundVolume = 0.04f;
			Color col = Color.valueOf("6ecdec");
			emitLight = true;
			lightColor = col;
			lightRadius = 32 * 8f; // Tiles are 8x8, so 16 tiles radius.
            
            drawer = new DrawMulti(
            		new DrawRegion("-bottom"),
            		new DrawLiquidTile(Liquids.cryofluid, 4f / 4f){{ alpha = 1.0f; drawLiquidLight = true; }},
            		new DrawDefault(),
            		new DrawGlowRegion(){{ color = col; }},
            		new DrawPulseShape(false){{ layer = Layer.effect; color = col; }},
            		new DrawShape(){{ layer = Layer.effect; radius = 3.5f; useWarmupRadius = true; timeScl = 2f; color = col; }}
					);
        }};
		
    	// End Region Defense
    	
        // Start Region Power - Erekir
        
        enhancedTurbineCondenser = new ThermalGenerator("enhanced-turbine-condenser"){{
        	localizedName = "Enhanced Turbine Condenser";
        	description = "Generates power when placed on vents. Produces a small amount of water.\nGenerates more power with a somewhat higher ratio of water than the basic turbine.";
        	requirements(Category.power, ItemStack.mult(Blocks.turbineCondenser.requirements, 3));
            attribute = Attribute.steam;
            group = BlockGroup.liquids;
            displayEfficiencyScale = 1f / 9f;
            minEfficiency = 9f - 0.0001f;
            powerProduction = (3f * 1.5f) / 9f;
            displayEfficiency = false;
            generateEffect = Fx.turbinegenerate;
            effectChance = 0.04f;
            size = 3;
            ambientSound = Sounds.hum;
            ambientSoundVolume = 0.06f;

            drawer = new DrawMulti(new DrawDefault(), new DrawBlurSpin("-rotator", 0.6f * 9f){{
                blurThresh = 0.01f;
            }});

            hasLiquids = true;
            outputLiquid = new LiquidStack(Liquids.water, (5f * 2.0f) / 60f / 9f);
            liquidCapacity = 20f;
            fogRadius = 3;
            squareSprite = false;
        }};

        enhancedVentCondenser = new AttributeCrafter("enhanced-vent-condenser"){{
        	localizedName = "Enhanced Vent Condenser";
        	description = "Condenses vent gasses into water. Consumes power.\nGenerates more water with a somewhat higher ratio of water to power than the basic condenser.";
        	requirements(Category.production, ItemStack.mult(Blocks.ventCondenser.requirements, 3));
            attribute = Attribute.steam;
            group = BlockGroup.liquids;
            minEfficiency = 9f - 0.0001f;
            baseEfficiency = 0f;
            displayEfficiency = false;
            craftEffect = Fx.turbinegenerate;
            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawBlurSpin("-rotator", 6f), new DrawRegion("-mid"), new DrawLiquidTile(Liquids.water, 38f / 4f), new DrawDefault());
            craftTime = 120f;
            size = 3;
            ambientSound = Sounds.hum;
            ambientSoundVolume = 0.06f;
            hasLiquids = true;
            boostScale = 1f / 9f;
            itemCapacity = 0;
            outputLiquid = new LiquidStack(Liquids.water, (30 * 2) / 60f);
            consumePower(0.5f * 1.5f);
            liquidCapacity = 60f;
            squareSprite = false;
        }};

        hyperTurbineCondenser = new ThermalGenerator("hyper-turbine-condenser"){{
        	localizedName = "Hyper Turbine Condenser";
        	description = "Brought to you by Hyperium Subsidies, this vent turbine generates considerable amounts of power when placed on vents. Produces a small amount of water.\nGenerates more power with a somewhat higher ratio of water than the enhanced turbine.";
        	requirements(Category.power, ItemStack.mult(EchoesBlocks.enhancedTurbineCondenser.requirements, 3));
            attribute = Attribute.steam;
            group = BlockGroup.liquids;
            displayEfficiencyScale = 1f / 9f;
            minEfficiency = 9f - 0.0001f;
            powerProduction = (3f * 1.5f * 1.5f) / 9f;
            displayEfficiency = false;
            generateEffect = Fx.turbinegenerate;
            effectChance = 0.04f;
            size = 3;
            ambientSound = Sounds.hum;
            ambientSoundVolume = 0.06f;

            drawer = new DrawMulti(new DrawDefault(), new DrawBlurSpin("-rotator", 0.6f * 9f){{
                blurThresh = 0.01f;
            }});

            hasLiquids = true;
            outputLiquid = new LiquidStack(Liquids.water, (5f * 2.0f * 2.0f) / 60f / 9f);
            liquidCapacity = 20f * 1.5f;
            fogRadius = 3;
            squareSprite = false;
        }};

        hyperVentCondenser = new AttributeCrafter("hyper-vent-condenser"){{
        	localizedName = "Hyper Vent Condenser";
        	description = "Brought to you by Hyperium Subsidies, this vent condenser condenses vent gasses into considerable volumes of water. Consumes power.\nGenerates more water with a somewhat higher ratio of water to power than the enhanced condenser.";
        	requirements(Category.production, ItemStack.mult(EchoesBlocks.enhancedVentCondenser.requirements, 3));
            attribute = Attribute.steam;
            group = BlockGroup.liquids;
            minEfficiency = 9f - 0.0001f;
            baseEfficiency = 0f;
            displayEfficiency = false;
            craftEffect = Fx.turbinegenerate;
            drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawBlurSpin("-rotator", 6f), new DrawRegion("-mid"), new DrawLiquidTile(Liquids.water, 38f / 4f), new DrawDefault());
            craftTime = 120f;
            size = 3;
            ambientSound = Sounds.hum;
            ambientSoundVolume = 0.06f;
            hasLiquids = true;
            boostScale = 1f / 9f;
            itemCapacity = 0;
            outputLiquid = new LiquidStack(Liquids.water, (30 * 2 * 2) / 60f);
            consumePower(0.5f * 1.5f * 1.5f);
            liquidCapacity = 60 * 1.5f * 1.5f;
            squareSprite = false;
        }};

        superfluousTurbineCondenser = new ThermalGenerator("superfluous-turbine-condenser"){{
        	localizedName = "Superfluous Turbine Condenser";
        	description = "Brought to you by Superfluous Regards TM, this vent turbine generates considerable amounts of power when placed on vents. Produces a small amount of water.\nGenerates more power with a somewhat higher ratio of water than the hyper turbine.";
        	requirements(Category.power, ItemStack.mult(EchoesBlocks.hyperTurbineCondenser.requirements, 5));
            attribute = Attribute.steam;
            group = BlockGroup.liquids;
            displayEfficiencyScale = 1f / 9f;
            minEfficiency = 9f - 0.0001f;
            powerProduction = (3f * 1.5f * 1.5f * 2f) / 9f;
            displayEfficiency = false;
            generateEffect = Fx.turbinegenerate;
            effectChance = 0.04f;
            size = 3;
            ambientSound = Sounds.hum;
            ambientSoundVolume = 0.06f;

            drawer = new DrawMulti(new DrawDefault(), new DrawBlurSpin("-rotator", 0.6f * 9f){{
                blurThresh = 0.01f;
            }});

            hasLiquids = true;
            outputLiquid = new LiquidStack(Liquids.water, (5f * 2.0f * 2.0f * 3.0f) / 60f / 9f);
            liquidCapacity = 20f * 1.5f * 1.5f * 2f;
            fogRadius = 3;
            squareSprite = false;
        }};
        
        beamRelay = new EchoesBeamNode("beam-relay"){{
        	localizedName = "Beam Relay";
        	description = "Transmits power to other blocks orthogonally. Stores a moderate amount of power.\nOptional mid-tier.";
            requirements(Category.power, with(Items.beryllium, 16, Items.silicon, 8));
            size = 2;
            consumesPower = outputsPower = true;
            range = 19;
            scaledHealth = 90;
            fogRadius = 2;
            buildCostMultiplier = 1.5f; // Right in between.

            consumePowerBuffered(9000f);
            squareSprite = false;
        }};

        enhancedBeamNode = new EchoesBeamNode("enhanced-beam-node"){{
        	localizedName = "Enhanced Beam Node";
        	description = "Transmits power to other blocks orthogonally. Stores a small amount of power.\nSignificantly longer reach and capacity than the base version.";
        	requirements(Category.power, ItemStack.mult(Blocks.beamNode.requirements, 3));
            consumesPower = outputsPower = true;
            health = 90;
            range = (int)(10 * 1.5f);
            fogRadius = 2;
            buildCostMultiplier = 2.5f;

            consumePowerBuffered(2000f);
            squareSprite = false;
        }};
        
        enhancedBeamRelay = new EchoesBeamNode("enhanced-beam-relay"){{
        	localizedName = "Enhanced Beam Relay";
        	description = "Transmits power to other blocks orthogonally. Stores a moderate amount of power.\nSignificantly longer reach and capacity than the base version.";
        	requirements(Category.power, ItemStack.mult(EchoesBlocks.beamRelay.requirements, 3));
            size = 2;
            consumesPower = outputsPower = true;
            range = (int)(19 * 1.4f);
            scaledHealth = 90;
            fogRadius = 3;
            buildCostMultiplier = 1.5f; // Right in between.

            consumePowerBuffered(18000f);
            squareSprite = false;
        }};
        
        enhancedBeamTower = new EchoesBeamNode("enhanced-beam-tower"){{
        	localizedName = "Enhanced Beam Tower";
        	description = "Transmits power to other blocks orthogonally. Stores a large amount of power. Long range.\nSignificantly longer reach and capacity than the base version.";
        	requirements(Category.power, ItemStack.mult(Blocks.beamTower.requirements, 3));
            size = 3;
            consumesPower = outputsPower = true;
            range = (int)(23 * 1.5f);
            scaledHealth = 90;
            fogRadius = 3;

            consumePowerBuffered(80000f);
            squareSprite = false;
        }};
        

        enhancedBeamLink = new LongPowerNode("enhanced-beam-link"){{
        	localizedName = "Enhanced Beam Link";
        	description = "Transmits power over vast distances. Only capable of connecting to adjacent blocks or other beam links.\nCapable of two connections."; // Same base desc as vanilla (like all the others.)
            requirements(Category.power, ItemStack.mult(Blocks.beamLink.requirements, 3));
            size = 3;
            maxNodes = 2;
            laserRange = 600f; // Negligible increase. Maximum map size is 600x600 - 500 range was literally larger than any playable areas. This is just for show.
            autolink = false;
            sameBlockConnection = true;
            laserColor2 = Color.valueOf("ffd9c2");
            laserScale = 0.8f;
            scaledHealth = 130;
            squareSprite = false;
        }};
        
        // End Region Power - Erekir
        
        
        // Start Region Production
        
        
        oreDrill = new Drill("ore-drill"){{
            requirements(Category.production, with(EchoesItems.umbrelith, 10));
            tier = 3;
            drillTime = 600;
            size = 2;
            liquidBoostIntensity = 1.6f;
            warmupSpeed = 0.01f;
            ambientSound = Sounds.drill;
            ambientSoundVolume = 0.02f;
            hardnessDrillMultiplier = 75;
            consumeLiquid(Liquids.water, 0.06f).optional(true, true); // Optional booster
        }};
        oreDrillSmall = new Drill("ore-drill-small"){{
            requirements(Category.production, ItemStack.mult(oreDrill.requirements, 0.25f));
            tier = 3;
            drillTime = 400;
            size = 1;
            liquidBoostIntensity = 1.6f;
            warmupSpeed = 0.01f;
            ambientSound = Sounds.drill;
            ambientSoundVolume = 0.015f;
            hardnessDrillMultiplier = 75;
            consumeLiquid(Liquids.water, 0.03f).optional(true, true); // Optional booster
        }};

        /**
         * BASE:
         * 
        plasmaBore = new BeamDrill("plasma-bore"){{
            requirements(Category.production, with(Items.beryllium, 40));
            consumePower(0.15f);

            drillTime = 160f;
            tier = 3;
            size = 2;
            range = 5;
            fogRadius = 3;
            researchCost = with(Items.beryllium, 10);

            consumeLiquid(Liquids.hydrogen, 0.25f / 60f).boost();
        }};

        */
        enhancedPlasmaBore = new BeamDrill("enhanced-plasma-bore"){{
        	localizedName = "Enhanced Plasma Bore";
        	description = "When facing an ore wall, outputs items indefinitely. Requires small amounts of power. Optionally uses hydrogen to boost efficiency.\nMore efficient than the base plasma bore.";
            requirements(Category.production, ItemStack.mult(Blocks.plasmaBore.requirements, 3));
            consumePower(0.15f * 1.25f);

            drillTime = (160f / 1.5f);
            tier = 3;
            size = 2;
            range = (int)(5 * 1.25f);
            fogRadius = 3;

            consumeLiquid(Liquids.hydrogen, (0.25f * 1.5f) / 60f).boost();
            optionalBoostIntensity = 2.5f * 1.1f;
        }};
        hyperPlasmaBore = new BeamDrill("hyper-plasma-bore"){{
        	localizedName = "Hyper Plasma Bore";
        	description = "Brought to you by Hyperium Subsidies, this plasma bore, when facing an ore wall, outputs items indefinitely. Requires small amounts of power. Optionally uses hydrogen to boost efficiency.\nMore efficient than the enhanced plasma bore.";
            requirements(Category.production, ItemStack.mult(EchoesBlocks.enhancedPlasmaBore.requirements, 3));
            consumePower(0.15f * 1.25f * 1.25f);

            drillTime = ((160f / 1.5f) / 1.5f);
            tier = 3;
            size = 2;
            range = (int)(5 * 1.25f * 1.25f);
            fogRadius = 3;

            consumeLiquid(Liquids.hydrogen, (0.25f * 1.5f * 1.5f) / 60f).boost();
            optionalBoostIntensity = 2.5f * 1.1f * 1.1f;
        }};
        superfluousPlasmaBore = new BeamDrill("superfluous-plasma-bore"){{
        	localizedName = "Superfluous Plasma Bore";
        	description = "Brought to you by Superfluous Regards TM, this plasma bore, when facing an ore wall, outputs items indefinitely. Requires small amounts of power. Optionally uses hydrogen to boost efficiency.\nMore efficient than the hyper plasma bore.";
            requirements(Category.production, ItemStack.mult(EchoesBlocks.hyperPlasmaBore.requirements, 3));
            consumePower(0.15f * 1.25f * 1.25f * 1.5f);

            drillTime = (((160f / 1.5f) / 1.5f)) / 2f;
            tier = 3;
            size = 2;
            range = (int)(5 * 1.25f * 1.25f * 1.25f);
            fogRadius = 3;

            consumeLiquid(Liquids.hydrogen, (0.25f * 1.5f * 1.5f * 2f) / 60f).boost();
            optionalBoostIntensity = 2.5f * 1.1f * 1.1f * 1.2f;
        }};
       
        
        // End Region Production
         
        // Start Region Distribution
    	
        transportTube = new MultiDuct("transport-tube"){{
        	// The block's internal (java) identity, then the class type, then the string ID used for assets and localizations.
        	// We have a custom duct variant that has a larger-than-1 capacity.
            requirements(Category.distribution, with(EchoesItems.umbrelith, 1));
            // The cost of building this block.
            transparentColor = new Color(0.1f, 0.1f, 0.1f, 0.2f);
            scaledHealth = voidHealth;
            // Health per tile occupied. Default 40, for vanilla fall-backs.
            speed = 10f;
            capacity = 5;
        }};
        
        transportTubeRouter = new DuctRouter("transport-tube-router"){{
            requirements(Category.distribution, with(EchoesItems.umbrelith, 10));
            health = voidHealth;
            speed = 2f;
            regionRotated1 = 1;
            solid = false;
        }};
        
        transportTubeJunction = new Junction("transport-tube-junction"){{
            requirements(Category.distribution, with(EchoesItems.umbrelith, 15));
            speed = 20;
            displayedSpeed = 120;
            capacity = 10;
            health = voidHealth;
        }};
        
        pipe = new Conduit("pipe"){{
            requirements(Category.liquid, with(EchoesItems.verdantine, 1));
            liquidCapacity = 10f;
            health = voidHealth * 2;
            explosivenessScale = flammabilityScale = 10f/20f;
        }};
        

        enhancedLargePayloadMassDriver = new PayloadMassDriver("enhanced-large-payload-mass-driver"){{
            requirements(Category.units, ItemStack.mult(Blocks.largePayloadMassDriver.requirements, 4));
            regionSuffix = "-dark";
            size = 5;
            reload = 130f / 2;
            chargeTime = 100f / 2;
            range = 2100f * 1.5f;
            maxPayloadSize = 4f;
            consumePower(3f * 5f); // per tick. comes out to around 900 power units per second.
        }};

        
        // End Region Distribution
        
        // Start Region Turrets
        
        kilo = new ItemTurret("kilo"){{
            requirements(Category.turret, with(EchoesItems.umbrelith, 35, EchoesItems.verdantine, 25));
            ammo(
            		EchoesItems.verdantine,  new BasicBulletType(6f, 12){{
                    width = 7f;
                    height = 12f;
                    lifetime = 60f;
                    ammoMultiplier = 3;
                    homingPower = 0.1f;
                    
                    trailLength = 3;
                    trailWidth = 1.8f;

                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    hitColor = backColor = trailColor = Color.valueOf("5AE85A");
                    frontColor = Color.valueOf("B6FF72");
                }},

            		EchoesItems.umbrelith,  new BasicBulletType(3.0f, 24){{
                    width = 9f;
                    height = 15f;
                    lifetime = 60f;
                    ammoMultiplier = 2;
                    pierce = true;
                    pierceCap = 1;
                    pierceDamageFactor = 0.33f;
                    rangeChange = 48f;
                    reloadMultiplier = 0.8f;
                    
                    trailLength = 8;
                    trailWidth = 1.5f;

                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    hitColor = backColor = trailColor = Color.valueOf("6E6E6E");
                    frontColor = Color.valueOf("C8C8C8");
                }},
            		EchoesItems.brimnite, new BasicBulletType(5f, 15){{
                    width = 9f;
                    height = 12f;
                    ammoMultiplier = 2;
                    lifetime = 60f;
                    reloadMultiplier = 1.0f;

                    trailLength = 4;
                    trailWidth = 1.9f;

                    hitEffect = despawnEffect = Fx.hitBulletColor;
                    hitColor = backColor = trailColor = Color.valueOf("FF3B2F");
                    frontColor = Color.valueOf("FF8C42");
                    
                    status = StatusEffects.burning;   // which status to apply
                    statusDuration = 60f * 3f;        // in ticks (60 = 1 second)
                }}
            );

            shoot = new ShootAlternate(6.5f);

            recoils = 2;
            drawer = new DrawTurret(){{
                for(int i = 0; i < 2; i ++){
                    int f = i;
                    parts.add(new RegionPart("-barrel-" + (i == 0 ? "l" : "r")){{
                        progress = PartProgress.recoil;
                        recoilIndex = f;
                        under = true;
                        moveY = -3.5f;
                    }});
                }
            }};

            recoil = 0.5f;
            shootY = 5f;
            reload = 30f;
            range = 200;
            shootCone = 15f;
            ammoUseEffect = Fx.casing1;
            health = voidHealth * 3;
            inaccuracy = 2f;
            rotateSpeed = 10f;
            coolant = consumeCoolant(0.2f);
            size = 2;

            limitRange(5f);
        }};
        
        
        
        enhancedScathe = new ItemTurret("enhanced-scathe"){{
        	localizedName = "Enhanced Scathe";
        	description = "Launches powerful missiles at ground units over vast distances. Stronger than the base scathe.";
        	requirements(Category.turret, ItemStack.mult(Blocks.scathe.requirements, 3));

            predictTarget = false;

            ammo(
            Items.carbide, new BulletType(0f, 0f){{
                shootEffect = Fx.shootBig;
                smokeEffect = Fx.shootSmokeMissileColor;
                hitColor = Pal.redLight;
                ammoMultiplier = 1f;

                spawnUnit = new MissileUnitType("enhanced-scathe-missile"){{
                    speed = 4.6f * 1.5f;
                    maxRange = 6f;
                    lifetime = 60f * 5.5f * 1.5f;
                    outlineColor = Pal.darkOutline;
                    engineColor = trailColor = Pal.redLight;
                    engineLayer = Layer.effect;
                    engineSize = 3.1f;
                    engineOffset = 10f;
                    rotateSpeed = 0.25f * 1.5f;
                    trailLength = (int)(18 * 1.5f);
                    missileAccelTime = 50f * 1.5f;
                    lowAltitude = true;
                    loopSound = Sounds.missileTrail;
                    loopSoundVolume = 0.6f;
                    deathSound = Sounds.largeExplosion;
                    targetAir = false;
                    targetUnderBlocks = false;

                    fogRadius = 6f;

                    health = (int)(210 * 1.5f);

                    weapons.add(new Weapon(){{
                        shootCone = 360f;
                        mirror = false;
                        reload = 1f;
                        deathExplosionEffect = Fx.massiveExplosion;
                        shootOnDeath = true;
                        shake = 10f;
                        bullet = new ExplosionBulletType(1000f * 1.5f, 65f * 1.5f){{
                            hitColor = Pal.redLight;
                            shootEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheExplosion, Fx.scatheLight, new WaveEffect(){{
                                lifetime = 10f;
                                strokeFrom = 4f;
                                sizeTo = 130f * 1.5f;
                            }});

                            collidesAir = false;
                            buildingDamageMultiplier = 0.1f * 1.5f;

                            ammoMultiplier = 1f;
                            fragLifeMin = 0.1f;
                            fragBullets = 7;
                            fragBullet = new ArtilleryBulletType(3.4f * 1.5f, (int)(32 * 1.5f)){{
                                buildingDamageMultiplier = 0.1f * 1.5f;
                                drag = 0.02f;
                                hitEffect = Fx.massiveExplosion;
                                despawnEffect = Fx.scatheSlash;
                                knockback = 0.8f * 1.5f;
                                lifetime = 23f;
                                width = height = 18f;
                                collidesTiles = false;
                                splashDamageRadius = 40f * 1.5f;
                                splashDamage = 100f * 2f;
                                backColor = trailColor = hitColor = Pal.redLight;
                                frontColor = Color.white;
                                smokeEffect = Fx.shootBigSmoke2;
                                despawnShake = 7f;
                                lightRadius = 30f * 1.5f;
                                lightColor = Pal.redLight;
                                lightOpacity = 0.5f;

                                trailLength = (int)(20 * 1.5f);
                                trailWidth = 3.5f;
                                trailEffect = Fx.none;
                            }};
                        }};
                    }});

                    abilities.add(new MoveEffectAbility(){{
                        effect = Fx.missileTrailSmoke;
                        rotation = 180f;
                        y = -9f;
                        color = Color.grays(0.6f).lerp(Pal.redLight, 0.5f).a(0.4f);
                        interval = 7f;
                    }});
                }};
            }},

            Items.phaseFabric, new BulletType(0f, 0f){{
                shootEffect = Fx.shootBig;
                smokeEffect = Fx.shootSmokeMissileColor;
                hitColor = Color.valueOf("ffd37f");
                ammoMultiplier = 3f;
                reloadMultiplier = 0.8f;

                spawnUnit = new MissileUnitType("enhanced-scathe-missile-phase"){{
                    speed = 4f * 1.5f;
                    maxRange = 6f;
                    lifetime = 60f * 6.1f * 1.5f;
                    outlineColor = Pal.darkOutline;
                    engineColor = trailColor = Color.valueOf("ffd37f");
                    engineLayer = Layer.effect;
                    engineSize = 3.1f;
                    engineOffset = 10f;
                    rotateSpeed = 0.2f * 1.5f;
                    trailLength = (int)(18 * 1.5f);
                    missileAccelTime = 50f * 1.5f;
                    lowAltitude = true;
                    loopSound = Sounds.missileTrail;
                    loopSoundVolume = 0.6f;
                    deathSound = Sounds.largeExplosion;
                    targetAir = false;
                    targetUnderBlocks = false;

                    parts.add(new ShapePart(){{
                        progress = PartProgress.constant(1f);
                        color = Pal.accent;
                        sides = 6;
                        radius = 3f;
                        rotateSpeed = 3f;
                        hollow = true;
                        layer = Layer.effect;
                        y = 1.8f;
                    }});

                    fogRadius = 6f;

                    health = (int)(500 * 1.5f);

                    weapons.add(new Weapon(){{
                        shootCone = 360f;
                        mirror = false;
                        reload = 1f;
                        deathExplosionEffect = Fx.massiveExplosion;
                        shootOnDeath = true;
                        shake = 10f;
                        bullet = new ExplosionBulletType(400f * 1.5f, 120f * 1.5f){{
                            //stats must be mirrored to the bullet that the unit uses
                            reloadMultiplier = 0.8f;
                            ammoMultiplier = 3f;

                            hitColor = engineColor;
                            shootEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheExplosion, Fx.scatheLight, new WaveEffect(){{
                                lifetime = 10f;
                                strokeFrom = 4f;
                                sizeTo = 130f * 1.5f;
                            }});

                            collidesAir = false;
                            buildingDamageMultiplier = 0.1f * 1.5f;

                            fragLifeMin = 0.1f;
                            fragBullets = 7;
                            fragBullet = new ArtilleryBulletType(3.4f * 1.5f, (int)(32 * 1.5f)){{
                                buildingDamageMultiplier = 0.2f * 1.5f;
                                drag = 0.02f;
                                hitEffect = Fx.massiveExplosion;
                                despawnEffect = Fx.scatheSlash;
                                knockback = 0.8f * 1.5f;
                                lifetime = 23f;
                                width = height = 18f;
                                collidesTiles = false;
                                splashDamageRadius = 56f * 1.5f;
                                splashDamage = 164f * 2f;
                                backColor = trailColor = hitColor = engineColor;
                                frontColor = Color.white;
                                smokeEffect = Fx.shootBigSmoke2;
                                despawnShake = 7f;
                                lightRadius = 30f * 1.5f;
                                lightColor = engineColor;
                                lightOpacity = 0.5f;

                                trailLength = (int)(20 * 1.5f);
                                trailWidth = 3.5f;
                                trailEffect = Fx.none;
                            }};
                        }};
                    }});

                    abilities.add(new MoveEffectAbility(){{
                        effect = Fx.missileTrailSmoke;
                        rotation = 180f;
                        y = -9f;
                        color = Color.grays(0.6f).lerp(Pal.redLight, 0.5f).a(0.4f);
                        interval = 7f;
                    }});

                    abilities.add(new ForceFieldAbility(90f * 1.5f, 0, 2000f * 1.5f, 999999999f));

                }};
            }},

            Items.surgeAlloy, new BulletType(0f, 0f){{
                shootEffect = Fx.shootBig;
                smokeEffect = Fx.shootSmokeMissileColor;
                hitColor = Color.valueOf("f7e97e");

                ammoMultiplier = 1f;
                rangeChange = -8f*(9f / 1.5f);
                reloadMultiplier = 0.9f;

                spawnUnit = new MissileUnitType("enhanced-scathe-missile-surge"){{
                    speed = 4.4f * 1.5f;
                    maxRange = 6f;
                    lifetime = 60f * 1.4f * 1.5f;
                    outlineColor = Pal.darkOutline;
                    engineColor = trailColor = Color.valueOf("f7e97e");
                    engineLayer = Layer.effect;
                    engineSize = 3.1f;
                    engineOffset = 10f;
                    rotateSpeed = 0.25f * 1.5f;
                    trailLength = (int)(18 * 1.5f);
                    missileAccelTime = 30f * 1.5f;
                    lowAltitude = true;
                    loopSound = Sounds.missileTrail;
                    loopSoundVolume = 0.6f;
                    deathSound = Sounds.largeExplosion;
                    targetAir = false;
                    targetUnderBlocks = false;

                    fogRadius = 6f;

                    health = (int)(400 * 1.5f);

                    weapons.add(new Weapon(){{
                        shootCone = 360f;
                        rotate = true;
                        rotationLimit = rotateSpeed = 0f;
                        reload = 1f;
                        deathExplosionEffect = Fx.massiveExplosion;
                        shootOnDeath = true;
                        shake = 10f;
                        bullet = new ExplosionBulletType(1800f * 1.5f, 40f * 1.5f){{
                            //mirror stats
                            ammoMultiplier = 1f;
                            rangeChange = -8f*(9f / 1.5f);
                            reloadMultiplier = 0.9f;
                            lightning = (int)(10 * 1.5f);
                            lightningDamage = 45f * 1.5f;
                            lightningLength = (int)(12 * 1.5f);

                            hitColor = engineColor;
                            shootEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheExplosionSmall);

                            collidesAir = false;
                            buildingDamageMultiplier = 0.1f * 1.5f;

                            fragLifeMin = 0.1f;
                            fragBullets = 5;
                            fragRandomSpread = 0f;
                            fragSpread = 20f * 1.5f;
                            fragBullet = new BulletType(){{
                                shootEffect = Fx.shootBig;
                                smokeEffect = Fx.shootSmokeMissileColor;
                                hitColor = engineColor;
                                ammoMultiplier = 1f;

                                spawnUnit = new MissileUnitType("enhanced-scathe-missile-surge-split"){{
                                    speed = 4.8f * 1.5f;
                                    maxRange = 6f;
                                    lifetime = 60f * 3.5f * 1.5f;
                                    outlineColor = Pal.darkOutline;
                                    engineColor = trailColor = Color.valueOf("f7e97e");
                                    engineLayer = Layer.effect;
                                    engineSize = 2.2f;
                                    engineOffset = 8f;
                                    rotateSpeed = 1.4f * 1.5f;
                                    trailLength = (int)(12 * 1.5f);
                                    lowAltitude = true;
                                    loopSound = Sounds.missileTrail;
                                    loopSoundVolume = 0.6f;
                                    deathSound = Sounds.largeExplosion;
                                    targetAir = false;
                                    targetUnderBlocks = false;

                                    fogRadius = 6f;

                                    health = 100 * 1.5f;

                                    weapons.add(new Weapon(){{
                                        shootCone = 360f;
                                        mirror = false;
                                        reload = 1f;
                                        deathExplosionEffect = Fx.massiveExplosion;
                                        shootOnDeath = true;
                                        shake = 10f;
                                        bullet = new ExplosionBulletType(180f * 1.5f, 35f * 1.5f){{
                                            lightning = (int)(4 * 1.5f);
                                            lightningDamage = 25f * 1.5f;
                                            lightningLength = (int)(6 * 1.5f);

                                            hitColor = engineColor;
                                            shootEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheExplosionSmall, Fx.scatheLightSmall, new WaveEffect(){{
                                                lifetime = 10f;
                                                strokeFrom = 4f;
                                                sizeTo = 100f * 1.5f;
                                            }});

                                            collidesAir = false;
                                            buildingDamageMultiplier = 0.1f * 1.5f;
                                        }};
                                    }});

                                    abilities.add(new MoveEffectAbility(){{
                                        effect = Fx.missileTrailSmokeSmall;
                                        rotation = 180f;
                                        y = -9f;
                                        color = Color.grays(0.6f).lerp(Color.valueOf("f7e97e"), 0.5f).a(0.4f);
                                        interval = 5f;
                                    }});
                                }};
                            }};
                        }};
                    }});

                    abilities.add(new MoveEffectAbility(){{
                        effect = Fx.missileTrailSmoke;
                        rotation = 180f;
                        y = -9f;
                        color = Color.grays(0.6f).lerp(Color.valueOf("f7e97e"), 0.5f).a(0.4f);
                        interval = 7f;
                    }});
                }};
            }}
            );

            drawer = new DrawTurret("reinforced-"){{
                parts.add(new RegionPart("-blade"){{
                    progress = PartProgress.warmup;
                    heatProgress = PartProgress.warmup;
                    heatColor = Color.red;
                    moveRot = -22f;
                    moveX = 0f;
                    moveY = -5f;
                    mirror = true;
                    children.add(new RegionPart("-side"){{
                        progress = PartProgress.warmup.delay(0.6f);
                        heatProgress = PartProgress.recoil;
                        heatColor = Color.red;
                        mirror = true;
                        under = false;
                        moveY = -4f;
                        moveX = 1f;

                        moves.add(new PartMove(PartProgress.recoil, 1f, 6f, -40f));
                    }});
                }},
                new RegionPart("-mid"){{
                    progress = PartProgress.recoil;
                    heatProgress = PartProgress.warmup.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.warmup);
                    mirror = false;
                    under = true;
                    moveY = -5f;
                }}, new RegionPart("-missile"){{
                    progress = PartProgress.reload.curve(Interp.pow2In);

                    colorTo = new Color(1f, 1f, 1f, 0f);
                    color = Color.white;
                    mixColorTo = Pal.accent;
                    mixColor = new Color(1f, 1f, 1f, 0f);
                    outline = false;
                    under = true;

                    layerOffset = -0.01f;

                    moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -4f, 0f));
                }});
            }};

            recoil = 0.5f * 1.75f;

            fogRadiusMultiplier = 0.4f;
            coolantMultiplier = 15f * 1.25f;
            shootSound = Sounds.missileLaunch;

            minWarmup = 0.94f;
            newTargetInterval = 40f;
            unitSort = UnitSorts.strongest;
            shootWarmupSpeed = 0.03f * 1.5f;
            targetAir = false;
            targetUnderBlocks = false;

            shake = 6f;
            ammoPerShot = (int)(15 * 1.5f);
            maxAmmo = (int)(45 * 2f);
            shootY = -1;
            outlineColor = Pal.darkOutline;
            size = 4;
            envEnabled |= Env.space;
            reload = 600f / 1.5f;
            range = (int)(1350 * 1.5f);
            shootCone = 1f;
            scaledHealth = (int)(220 * 1.5f);
            rotateSpeed = 0.9f * 1.5f;

            coolant = consume(new ConsumeLiquid(Liquids.water, (15f * 1.5f) / 60f));
            limitRange();
        }};
        

        // TODO REGION UNITS

        enhancedMechFabricator = new UnitFactory("enhanced-mech-fabricator"){{
        	localizedName = "Enhanced Mech Fabricator";
        	description = "Constructs Enhanced Merui units."; // Outputted units can be used directly, or moved into refabricators for upgrading.;
            requirements(Category.units, ItemStack.mult(Blocks.mechFabricator.requirements, 3));
            size = 3;
            configurable = false;
            plans.add(new UnitPlan(EchoesUnitTypes.enhancedMerui, 60f * 40f, with(Items.beryllium, (int)(50 * 1.5f), Items.silicon, (int)(70 * 1.5f))));
            regionSuffix = "-dark";
            fogRadius = 3;
            consumePower(1.5f * 1.5f);
        }};
    }
}