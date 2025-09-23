package conveyanceReborn.content;

import arc.audio.Sound;
import arc.graphics.Color;
import conveyanceReborn.graphics.EchoesPal;
import mindustry.content.Blocks;
import mindustry.content.Items;
import mindustry.gen.Sounds;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.Block;
import mindustry.world.blocks.defense.AutoDoor;
import mindustry.world.blocks.defense.ShieldWall;
import mindustry.world.blocks.defense.Wall;

public class EchoesWalls {
	
    public static Wall
    enhancedBerylliumWall,
    enhancedBerylliumWallLarge,
    enhancedTungstenWall,
    enhancedTungstenWallLarge,
    enhancedBlastDoor,
    enhancedReinforcedSurgeWall,
    enhancedReinforcedSurgeWallLarge,
    enhancedCarbideWall,
    enhancedCarbideWallLarge,
    enhancedShieldedWall,
    
    hyperBerylliumWall,
    hyperBerylliumWallLarge,
    hyperTungstenWall,
    hyperTungstenWallLarge,
    hyperBlastDoor,
    hyperReinforcedSurgeWall,
    hyperReinforcedSurgeWallLarge,
    hyperCarbideWall,
    hyperCarbideWallLarge,
    hyperShieldedWall,
    
    superfluousBerylliumWall,
    superfluousBerylliumWallLarge,
    superfluousTungstenWall,
    superfluousTungstenWallLarge,
    superfluousBlastDoor,
    superfluousReinforcedSurgeWall,
    superfluousReinforcedSurgeWallLarge,
    superfluousCarbideWall,
    superfluousCarbideWallLarge,
    superfluousShieldedWall,
    
    perialightWall
    ;
    // Wall tier class for easy creation of multiple tiers.
    public static class WallTier {
        public final String prefix;
        public final int mult;
        public final int costMult;
        public final String desc;

        public WallTier(String prefix, int mult, int costMult, String desc) {
            this.prefix = prefix;
            this.mult = mult;
            this.costMult = costMult;
            this.desc = desc;
        }
    }
    // Wall loader.
    public static void load(){
    		/* REMOVED UNTIL FURTHER NOTICE - MOVING FOCUS TO PERIALIGHT
        WallTier tier = new WallTier("Enhanced", 2, 3, "Protects structures from enemy projectiles.");
        enhancedBerylliumWall = buildWall(tier, "beryllium-wall", Blocks.berylliumWall);
        enhancedBerylliumWallLarge = buildWall(tier, "beryllium-wall-large", Blocks.berylliumWallLarge);
        enhancedTungstenWall = buildWall(tier, "tungsten-wall", Blocks.tungstenWall);
        enhancedTungstenWallLarge = buildWall(tier, "tungsten-wall-large", Blocks.tungstenWallLarge);
        enhancedReinforcedSurgeWall = buildWall(tier, "reinforced-surge-wall", Blocks.reinforcedSurgeWall);
        enhancedReinforcedSurgeWallLarge = buildWall(tier, "reinforced-surge-wall-large", Blocks.reinforcedSurgeWallLarge);
        enhancedCarbideWall = buildWall(tier, "carbide-wall", Blocks.carbideWall);
        enhancedCarbideWallLarge = buildWall(tier, "carbide-wall-large", Blocks.carbideWallLarge);
        //Special cases with unique descriptions:
        enhancedBlastDoor = makeEnhancedWallAuto("enhanced-blast-door", Blocks.blastDoor, "A wall that opens when allied ground units are in range. Cannot be manually controlled.", tier.mult, tier.costMult, tier.prefix);
        enhancedShieldedWall = makeEnhancedWallAuto("enhanced-shielded-wall", Blocks.shieldedWall, "Protects structures from enemy projectiles, reflecting most bullets upon impact. Deploys a shield that absorbs most projectiles when power is provided. Conducts power.", tier.mult, tier.costMult, tier.prefix);

        tier = new WallTier("Hyper", 4, 9, "Brought to you by Hyperium Subsidies! Protects structures from enemy projectiles.");
        hyperBerylliumWall = buildWall(tier, "beryllium-wall", Blocks.berylliumWall);
        hyperBerylliumWallLarge = buildWall(tier, "beryllium-wall-large", Blocks.berylliumWallLarge);
        hyperTungstenWall = buildWall(tier, "tungsten-wall", Blocks.tungstenWall);
        hyperTungstenWallLarge = buildWall(tier, "tungsten-wall-large", Blocks.tungstenWallLarge);
        hyperReinforcedSurgeWall = buildWall(tier, "reinforced-surge-wall", Blocks.reinforcedSurgeWall);
        hyperReinforcedSurgeWallLarge = buildWall(tier, "reinforced-surge-wall-large", Blocks.reinforcedSurgeWallLarge);
        hyperCarbideWall = buildWall(tier, "carbide-wall", Blocks.carbideWall);
        hyperCarbideWallLarge = buildWall(tier, "carbide-wall-large", Blocks.carbideWallLarge);
    	//Special cases with unique descriptions:
		hyperBlastDoor = makeEnhancedWallAuto("hyper-blast-door", Blocks.blastDoor, "Brought to you by Hyperium Subsidies! A wall that opens when allied ground units are in range. Cannot be manually controlled.", tier.mult, tier.costMult, tier.prefix);
        hyperShieldedWall = makeEnhancedWallAuto("hyper-shielded-wall", Blocks.shieldedWall, "Brought to you by Hyperium Subsidies! Protects structures from enemy projectiles, reflecting most bullets upon impact. Deploys a shield that absorbs most projectiles when power is provided. Conducts power.", tier.mult, tier.costMult, tier.prefix);

        tier = new WallTier("Superfluous", 8, 18, "Brought to you by Superfluous Regards, where we give only the best...to the worst! Protects structures from enemy projectiles.");
        superfluousBerylliumWall = buildWall(tier, "beryllium-wall", Blocks.berylliumWall);
        superfluousBerylliumWallLarge = buildWall(tier, "beryllium-wall-large", Blocks.berylliumWallLarge);
        superfluousTungstenWall = buildWall(tier, "tungsten-wall", Blocks.tungstenWall);
        superfluousTungstenWallLarge = buildWall(tier, "tungsten-wall-large", Blocks.tungstenWallLarge);
        superfluousReinforcedSurgeWall = buildWall(tier, "reinforced-surge-wall", Blocks.reinforcedSurgeWall);
        superfluousReinforcedSurgeWallLarge = buildWall(tier, "reinforced-surge-wall-large", Blocks.reinforcedSurgeWallLarge);
        superfluousCarbideWall = buildWall(tier, "carbide-wall", Blocks.carbideWall);
        superfluousCarbideWallLarge = buildWall(tier, "carbide-wall-large", Blocks.carbideWallLarge);
    	//Special cases with unique descriptions:
		superfluousBlastDoor = makeEnhancedWallAuto("superfluous-blast-door", Blocks.blastDoor, "Brought to you by Superfluous Regards, where we give only the best...to the worst! A wall that opens when allied ground units are in range. Cannot be manually controlled.", tier.mult, tier.costMult, tier.prefix);
        superfluousShieldedWall = makeEnhancedWallAuto("superfluous-shielded-wall", Blocks.shieldedWall, "Brought to you by Superfluous Regards, where we give only the best...to the worst! Protects structures from enemy projectiles, reflecting most bullets upon impact. Deploys a shield that absorbs most projectiles when power is provided. Conducts power.", tier.mult, tier.costMult, tier.prefix);
        	*/
        perialightWall = new ShieldWall("perialight-wall") {{
            // Localizations:
			localizedName = "[#8ceefa]Perialight Wall[]";
			description = "Protects structures from enemy projectiles, reflecting most bullets upon impact and releasing lightning. Deploys a shield that absorbs most projectiles. Conducts power. Requires Perialight to build.";
			details = "[slate]Perialight's unique properties allow it to store and discharge vast amounts of energy, this being seperate from its natural luminescence and ambient energy emmision. This, combined with its extreme hardness due to a tetrahedral helical, quadruple-bond crystal lattice, give it its unparralleled reputation amongst those who can afford its extraction.[]";
			
            // Base Stats:
			size = 1; // 1x1 block size. Erekir shielded wall, which is the base inspiration, is 2x2.
			health = 6000; // ~1.442x Erekir shielded wall health (4180).
			armor = 40f; // Erekir reinforced surge wall armor has 20 - ~2x here.
			chanceDeflect = 24f; // Erekir shielded wall has an 8% chance to deflect projectiles. Massively buffed here (extreme hardness).
			buildCostMultiplier = 0.1f; // Multiplies final build time of the block, NOT price. - Anuken, you should really change this name.
            // 2.38 seconds - AFTER perialight's 42-tick per item time cost. 1/10th default.

            // Requirements:
			requirements(Category.defense, ItemStack.with(
                Items.phaseFabric, 40, // For reference, Erekir reinforced surge wall requires 20 phase fabric for 2x2 - a deviation as explained later.
				Items.carbide, 36, // Erekir carbide wall requires only 6 carbide.
				Items.thorium, 24, // Erekir carbide wall requires only 6 thorium.
				Items.surgeAlloy, 12, // Erekir reinforced surge wall requires only 6 surge alloy.
				Items.tungsten, 12, // Erekir reinforced surge wall requires only 6 tungsten.
                // As extrapolateable, 6 is the common wall material quantity denominator for vanilla walls. Costs are in counts of six per 1x1 tiles.
                // No vanilla walls require more than two item types - except Erekir shielded wall (3 item types).
				EchoesItems.perialight, 6 // Custom Item; gatekeeper cost.
			));

            // Active Cosmetics:
		    lightColor = EchoesPal.perialightDark; // Color of light emitted by the wall when active. Color defined in a palette class.
		    lightRadius = 12 * 8f; // Radius of light emitted by the wall when active. Tile size is 8x8 - therefore 12 tiles.
			glowColor = EchoesPal.perialightMid.a(0.5f); // Our shield emission glow color when active. Color defined in a palette class.

            // Power Stats:
			hasPower = conductivePower = outputsPower = consumesPower = true; // All true.
			consumePower(1f / 60f); // 1 PU per second to keep the shield active.
            // Lore-wise, Perialight produces energy passively, but this instance may be for stabilization.
            // Yes, I think of these things even in ridiculous mods where 'superfluous' is a genuine tier class.

            // Shield Stats:
			shieldHealth = 1500f; // Erekir shielded wall has 900 shield health. ~1.67x that.
			breakCooldown = 60 * 10f; // Erekir shielded wall has a 10 second break cooldown. Equal.
			regenSpeed = 20f; // Erekir shielded wall (and the base class) as 2f regen speed. Unclear if that is per-tick or per-second. Either way, 10x increase.

            // Lightning Stats:
			lightningChance = 0.25f; // Vanilla reinforced surge wall has a 5% (0.05f) chance to release lightning. ~5x here.
			lightningDamage = 100f; // Vanilla reinforced surge wall bears 30 damage. ~3.33...x here.
			lightningLength = 17; // Vanilla reinforced surge wall has a lightning length of 17. Identical.
		    lightningColor = EchoesPal.perialightBright.a(0.5f); // Color of lightning blasts. Color defined in a palette class.
		    lightningSound = Sounds.explosion; // Explosion sound for lightning strikes. Vanilla base class uses Sounds.spark.
		}}; // End of Perialight Wall definition
    }
    
    // Build a wall of a given tier from a base block:
    private static Wall buildWall(WallTier tier, String id, Block base){
        return makeEnhancedWallAuto(
            tier.prefix.toLowerCase() + "-" + id,
            base,
            tier.desc,
            tier.mult,
            tier.costMult,
            tier.prefix
        );
    }
    
    // Auto check for the instance type of incoming block, then make the appropriate enhanced wall type, all in one method:
    private static Wall makeEnhancedWallAuto(String name, Block base, String desc, int enhancement, int enhancementCost, String customPrefix){
    	if(base == null){ throw new IllegalArgumentException("Base block cannot be null!"); }
    	// New explicit pre-check for specifically reinforced surge walls, to ensure lightning properties are copied over correctly.
    	if(base instanceof Wall && base == Blocks.reinforcedSurgeWall || base == Blocks.reinforcedSurgeWallLarge || base == Blocks.surgeWall || base == Blocks.surgeWallLarge){
			Wall surgeBase = (Wall) base;
			return new Wall(name){{
				copyBaseStats(this, surgeBase, desc, enhancement, enhancementCost, customPrefix);
				lightningChance = Math.min(1f, surgeBase.lightningChance * enhancement); // Cap at 100% chance to strike.
				lightningDamage = surgeBase.lightningDamage * enhancement;
				lightningLength = surgeBase.lightningLength * enhancement;
			}};
		} else if(base instanceof Wall && ((Wall) base).lightningChance > 0f){ // TODO: THIS GUY AIN'T WORKING PROPERLY, NEEDS TO BE FIXED LATER
		    Wall surgeLike = (Wall) base;
		    return new Wall(name){{
		        copyBaseStats(this, surgeLike, desc, enhancement, enhancementCost, customPrefix);
		        lightningChance = Math.min(1f, lightningChance * enhancement); // Cap at 100% chance to strike.
		        lightningDamage = surgeLike.lightningDamage * enhancement;
		        lightningLength = surgeLike.lightningLength * enhancement;
		    }};
		} else if(base instanceof ShieldWall){ // Shield walls and AutoDoors have no required order, but both must go before the base Wall type.
			ShieldWall shieldBase = (ShieldWall) base;
			return new ShieldWall(name){{
	            copyBaseStats(this, shieldBase, desc, enhancement, enhancementCost, customPrefix);
	            shieldHealth = shieldBase.shieldHealth * enhancement;
	            breakCooldown = Math.max(1f, shieldBase.breakCooldown / enhancement); // Higher enhancement = faster recharge, but never zero.
	            regenSpeed = shieldBase.regenSpeed * enhancement;
	            chanceDeflect = Math.min(100f, shieldBase.chanceDeflect * enhancement); // Cap at 100% chance to deflect.
	            hasPower = shieldBase.hasPower;
	            outputsPower = false;
	            hasPower = true;
	            consumesPower = true;
	            conductivePower = true;
	        }};
		} else if(base instanceof AutoDoor){ // Shield walls and AutoDoors have no required order, but both must go before the base Wall type.
		    AutoDoor doorBase = (AutoDoor) base;
		    return new AutoDoor(name){{
		        copyBaseStats(this, doorBase, desc, enhancement, enhancementCost, customPrefix);
		    }};
		} else if(base instanceof Wall){ // Base wall must always go last, as all other wall types are also walls.
			Wall wallBase = (Wall) base;
			return new Wall(name){{
	            copyBaseStats(this, wallBase, desc, enhancement, enhancementCost, customPrefix);
	        }};
		} else { // Error catch, in case a non-wall block is passed in.
			throw new IllegalArgumentException("Base block must be a Wall, ShieldWall, or AutoDoor, but got: " + base.getClass().getName());
		}
	}
    
    
    
    private static String makeEnhancedName(Block base, String customPrefix){
        String name = base.localizedName;
        SizePrefix prefix = SizePrefix.findMatch(name);

        if(prefix != null){
            return prefix.getText() + " " + customPrefix + " " +
                   name.substring(prefix.getText().length()).trim();
        }
        return customPrefix + " " + name;
    }

    public enum SizePrefix {
        TINY("Tiny"),
        SMALL("Small"),
        LARGE("Large"),
        HUGE("Huge"),
        GIGANTIC("Gigantic"),
        COLOSSAL("Colossal"),
    	ENORMOUS("Enormous"),
    	MASSIVE("Massive"),
    	TITANIC("Titanic");
    	// TODO: Add more prefixes when I find more in other mods - not that I'm realistically going to be doing this with theirs, but hey, just in case. Who knows, maybe Anuken will suffer an aneurysm and go insane.

        private final String text;

        SizePrefix(String text){ this.text = text; }

        public String getText(){ return text; }

        public static SizePrefix findMatch(String name){
            for(SizePrefix prefix : values()){
                if(name.toLowerCase().startsWith(prefix.text.toLowerCase() + " ")){
                    return prefix;
                }
            }
            return null;
        }
    }


    
    
    
    private static <T extends Wall> void copyBaseStats(T target, T source, String desc, int enhancement, int enhancementCost, String customPrefix){
        target.health = source.health * enhancement;
        target.armor = source.armor * enhancement;
        target.buildCostMultiplier = 1f / enhancement;
        target.size = source.size;
        target.localizedName = makeEnhancedName(source, customPrefix);
        target.requirements(Category.defense, ItemStack.mult(source.requirements, enhancementCost));
        target.description = desc;
        if(source.hasPower && source.consPower != null){ target.consumePower(source.consPower.usage * enhancementCost); }
    }
}