package conveyanceReborn.content;

import static mindustry.content.Items.erekirItems;
import static mindustry.content.Items.serpuloItems;

import arc.graphics.Color;
import conveyanceReborn.graphics.EchoesPal;
import mindustry.type.Item;

public class EchoesItems {
    public static Item
    // "Junk" denotes materials that cannot be used to build and cannot be stored in the Core, however it may have uses in crafting, ammo, boosting, etc.
    // "Material" denotes materials that can be used to build and can be stored in the Core, among other uses and applications.
    // "Fluid" denotes fluids much like junk but specifically for liquids.
	// Early Stage - Pre-Azuretine:
    umbrelith, // Material
    dust, // Junk
    rawVerdantine, // Junk
    verdantine, // Material
    brimnite, // Junk
    
	// Mid Stage - Pre-Perialight:
    rawAzuretine, // Junk
    azuretine, // Material
    nyctum, // Fluid
    glarium, // Material
    azureticSlurry, // Fluid
    xirium, // Material
    brimnicSlurry, // Fluid
    umbrite, // Junk
    
    perialight // Endgame
    ;

    public static void load(){
    	// Prenotes:
    	//  - Starter drill for the void has a mine tier of 3, instead of 2 like vanilla.
    	// Early Stage - Pre-Azuretine:
    	umbrelith = new Item("item-umbrelith", Color.valueOf("262626")){{
            hardness = 1; // Needs tier 1 drill to mine (or by hand).
            cost = 1.2f; // 1.2 ticks added to build time, per item (later averaged with other costs).
            healthScaling = 0.1f; // Block health is multiplied by 1 + scaling, summed with any other item type boosts. This adds 10% health.
            alwaysUnlocked = false; // Always unlocked in research.
            flammability = 0f; // Not flammable.
            explosiveness = 0f; // Not explosive.
            radioactivity = 0f; // Not radio-active.
            charge = 0f; // Not charged.
            /** If true, this material is used by buildings. If false, this material will be incinerated in certain cores. */
            buildable = true;
            lowPriority = true; // If true, this item is of the lowest priority to drills
    	}};
    	dust = new Item("item-dust", Color.valueOf("1c1c1c")){{
            hardness = 2; // Needs tier 2 drill to mine - not mine-able by hand though.
            cost = 0.0f; // No ticks added to build time - not a construction resource.
            alwaysUnlocked = false; // Always unlocked in research.
            flammability = 0f; // Not flammable.
            explosiveness = 0f; // Not explosive.
            radioactivity = 0f; // Not radio-active.
            charge = 0f; // Not charged.
            /** If true, this material is used by buildings. If false, this material will be incinerated in certain cores. */
            buildable = false;
            lowPriority = true; // If true, this item is of the lowest priority to drills
    	}};
    	rawVerdantine = new Item("item-raw-verdantine", Color.valueOf("479438")){{
            hardness = 3; // Needs tier 3 drill to mine.
            cost = 0.0f; // No ticks added to build time - not a construction resource.
            alwaysUnlocked = false; // Always unlocked in research.
            flammability = 0f; // Not flammable.
            explosiveness = 0f; // Not explosive.
            radioactivity = 0f; // Not radio-active.
            charge = 0f; // Not charged.
            /** If true, this material is used by buildings. If false, this material will be incinerated in certain cores. */
            buildable = false;
            lowPriority = false; // If true, this item is of the lowest priority to drills
    	}};
    	verdantine = new Item("item-verdantine", Color.valueOf("479438")){{
            hardness = 0; // Not mined - a refined substance.
            cost = 0.5f; // 0.5 ticks added to build time, 1 per 2 items (later averaged with other costs)
            alwaysUnlocked = false; // Always unlocked in research.
            flammability = 0f; // Not flammable.
            explosiveness = 0f; // Not explosive.
            radioactivity = 0f; // Not radio-active.
            charge = 0f; // Not charged.
            /** If true, this material is used by buildings. If false, this material will be incinerated in certain cores. */
            buildable = true;
            lowPriority = false; // If true, this item is of the lowest priority to drills
    	}};
    	brimnite = new Item("item-brimnite", Color.valueOf("7e3535")){{
            hardness = 3; // Needs tier 3 drill to mine.
            cost = 0.0f; // No ticks added to build time - not a construction resource.
            alwaysUnlocked = false; // Always unlocked in research.
            flammability = 1.2f; // 0.3 is flammable threshold, multiplies the effect of burning in generators and the length / damage of fires. 1.0 is coal identical.
            explosiveness = 0.02f; // Barely but very slightly explosive. Volatile and slightly damaging in burners, depending on rate.
            radioactivity = 0f; // Not radio-active.
            charge = 0f; // Not charged.
            /** If true, this material is used by buildings. If false, this material will be incinerated in certain cores. */
            buildable = false;
            lowPriority = false; // If true, this item is of the lowest priority to drills
    	}};
    	
    	/** Near-Endgame material. Overblown stats are intentional. The Ultimate Answer. */
    	perialight = new Item("item-perialight", EchoesPal.perialightBright) {{
    		localizedName = "[#8ceefa]Perialight[]";
    		// The display name of the item. Defaults to a capitalized version of the internal name.
    		hardness = 42;
    		// The drill tier required to mine this item, whether by hand or by tool.
    		// 0 = no drill, 1 = copper, 2 = lead, 3 = titanium, 4 = thorium, 5+ = modded drills.
    		// Perialight requires a tier 42 drill to mine 
    		cost = 42.0f;
    		// 42 ticks added to build time, per item (later averaged with other costs).
    		// For Perialight, it takes only 1.42 items (singular) to add a full second to build time.
    		// For a block using 10 Perialight, it would take 14.2 seconds to build, just from the Perialight alone.
    		// 100 Perialight -> 142 seconds, or 2 minutes and 22 seconds, just from the Perialight alone.
    		healthScaling = 42.0f;
    		// Block health is multiplied by 1 + scaling, summed with any other item type boosts.
    		// For parialight alone, this adds 4200% health, or 42x the health (100hp -> 4200hp).
    		
    		flammability = 42.0f;
    		// Flammability of 0.3 or above is considered flammable, and acts as a multiplier for power output in generators, as well as the length and damage of fires.
    		// A common ouput of 60pu/s from coal becomes 2520pu/s with perialight, at 42.0f flammability.
    		explosiveness = 42.0f;
    		// Explosiveness determines the explosiveness when set on fire, and the explosiveness when a container full of the item is destroyed.
    		// Explosiveness also causes the generator suffer damage when used as fuel, depending on the rate.
    		radioactivity = 42.0f;
    		// Radioactivity directly scales the power output of RTG reactors.
    		charge = 42.0f;
    		// Charge seems to do very little, however explosions release lightning if charge is high.
    		
    		buildable = true;
    		// If true, this material is used by buildings. If false, this material will be incinerated in certain cores.
    		lowPriority = false;
    		// If true, this item is of the lowest priority to drills
    		alwaysUnlocked = true;
    		// Always unlocked in research.
    		hidden = false;
    		// Hidden items do not appear in the build menu and cannot be used in building construction.
    	}};
    	
        erekirItems.addAll(perialight);
        serpuloItems.addAll();
    }
}
