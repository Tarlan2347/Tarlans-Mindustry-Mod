package conveyanceReborn.content;

import arc.graphics.Color;
import mindustry.type.StatusEffect;

public class EchoesStatusEffects {
    public static StatusEffect
    nycticAssimilation, // The main status effect applied by Nyctum liquid.
    echoes // The ultimate status effect. Die.
    ;

    public static void load(){
    	/** FIELDS:
    	 * 
    public float damageMultiplier = 1f;
    /** Unit health multiplier. *
    public float healthMultiplier = 1f;
    /** Unit speed multiplier. *
    public float speedMultiplier = 1f;
    /** Unit reload multiplier. *
    public float reloadMultiplier = 1f;
    /** Unit build speed multiplier. *
    public float buildSpeedMultiplier = 1f;
    /** Unit drag multiplier. *
    public float dragMultiplier = 1f;
    */
    	
        nycticAssimilation = new StatusEffect("nyctic-assimilation"){{
        	localizedName = "Nyctic Assimilation";
        	description = "[slate]Matter sloughs away, the mind reels. Escape seems impossible.[]";
            color = Color.valueOf("0a0010");
            damage = 1.5f; // 90 per second - enough to quickly kill most anything under T3.
            transitionDamage = 50f; // Instantly deal massive damage on first contact.
            speedMultiplier = 0.333f; // Massive slowness - separate from floor tile.
            healthMultiplier = 0.5f; // Entities suffer 50% reduced health while afflicted by Nyctum.
			damageMultiplier = 0.5f; // Entities only deal half damage.
			reloadMultiplier = 0.75f; // Can't shoot as fast.
			buildSpeedMultiplier = 0.5f; // Can't build squat in time.
			dragMultiplier = 0.1f; // High flying drag.
            disarm = false; // Entities CAN shoot - previously did disarm.
            effect = EchoesFx.nyctumCreeping;
            effectChance = 0.2f;
            show = true;
        }};

        echoes = new StatusEffect("echoes"){{
			localizedName = "[#8180ff]Echoes[]";
			description = "And lo, she cut her wrist once more, and bled upon the floor. Four pints lost, she told me with a smile, upon the kitchen floor. I saw no evidence of her last night's work, but I nodded all the same.";
			color = Color.valueOf("8180ff"); // A light, ghostly purple. Aster's Color.
            transitionDamage = 2399760f; // Instantly deal massive damage on first contact. Exactly 6 seconds simulated damage all at once, both on entry and on exit.
			damage = 6666f; // Instant death. Value is per-tick, so 60x this per second (or about 399,960 damage per second).
			speedMultiplier = 0.1f; // Technically can move, but very slowly.
			healthMultiplier = 0.1f; // Good luck surviving this.
			damageMultiplier = 0.1f; // Basically can't hurt anything.
			reloadMultiplier = 0.1f; // Can barely shoot.
			buildSpeedMultiplier = 0.1f; // Can't build squat in time..
			dragMultiplier = 0.1f; // High flying drag.
			disarm = false; // Can shoot.
			effect = EchoesFx.nyctumCreeping;
			effectChance = 0.5f;
			show = true;
		}};
    }
}
