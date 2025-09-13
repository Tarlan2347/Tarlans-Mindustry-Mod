package conveyanceReborn.content;

import static mindustry.content.Items.erekirItems;
import static mindustry.content.Items.serpuloItems;

import arc.graphics.Color;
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
    	perialight = new Item("item-perialight", Color.valueOf("44ffdd")) {{
    		localizedName = "Perialight";
    		hardness = 42;
    		cost = 42.0f;
    		healthScaling = 42.0f;
    		
    		flammability = 42.0f;
    		explosiveness = 42.0f;
    		radioactivity = 42.0f;
    		charge = 42.0f;
    		
    		buildable = true;
    		lowPriority = false;
    		alwaysUnlocked = true;
    		hidden = false;
    	}};
    	
        erekirItems.addAll();
        serpuloItems.addAll();
    }
}
