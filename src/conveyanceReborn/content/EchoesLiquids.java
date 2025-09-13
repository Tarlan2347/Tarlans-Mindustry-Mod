package conveyanceReborn.content;

import arc.graphics.Color;
import arc.struct.ObjectSet;
import conveyanceReborn.type.EchoesLiquid;
import conveyanceReborn.type.EchoesLiquid.ConversionPlacement;
import mindustry.content.Liquids;

public class EchoesLiquids {
	public static EchoesLiquid nyctum, wdNyctum;
	public static EchoesLiquid testFluid;

    public static void load(){
    	nyctum = new EchoesLiquid("liquid-nyctum", Color.valueOf("1e122e")){{
    	    // --- Vanilla Liquid properties ---
    	    localizedName = "[#6e3eac]W.D.G - Nyctum[]";
    	    description = "[slate]A dangerous biological fluid used as a weapon, coolant, industrial intermediary, and flux. Quickly spreads to any adjacent fluid-containing block it touches, damaging them in the process. Viscous, though it moves on its own.[]\n\n[#ff0000]Rapidly damages any block touching or containing it.[]";
    	    details = "[slate]Nyctum.\n\nA hostile, invasive, biotic black sludge oft called 'Void Fluid', drawn through breaches in reality via splitting the shell of the Void itself - a process pioneered by a scientist remembered later only by his initials, 'W.D.G.' Its high viscosity makes transportation difficult, combined with its violent reactivity with Terran matter. Used as a biological and geographical weapon, tool, agent, coolant, and fuel, among industrial applications requiring solvents, fluxes, floatations, biotech, and more.\n\nControl and careful planning is needed to safely utilize this alien nightmare-tar.[]";
    	    heatCapacity = heatCapacityFromPercentBoost(1000);
    	    temperature = 0.495f;          // just below coolant cutoff
    	    viscosity = 0.2f;              // simulation-friendly
    	    flammability = 0.095f;         // just under coolant cutoff
    	    explosiveness = 10.0f;		   // violent if heated up
    	    boilPoint = 10.0f;
    	    capPuddles = false;            // can grow uncontrollably
    	    moveThroughBlocks = true;      // creeps through structures
    	    incinerable = false;           // can’t be disposed of
    	    blockReactive = true;          // placeholder, WIP in base game
    	    coolant = true;                // usable as coolant, but fragile conditions
    	    barColor = Color.valueOf("1e122e");
            effect = EchoesStatusEffects.nycticAssimilation;

    	    // Visual identity
    	    //colorFrom = Color.valueOf("0a0010");
    	    //colorTo   = Color.valueOf("1e122e");
    	    gasColor  = Color.valueOf("0a0010");
    	    
    	    canStayOn = ObjectSet.with(
        	        Liquids.water,
        	        Liquids.oil,
        	        Liquids.cryofluid,
        	        Liquids.arkycite,
        	        Liquids.slag,
        	        Liquids.gallium,
        	        Liquids.neoplasm
		    );

    	    // --- EchoesLiquid hazard properties ---
    	    hasDamage = true;
    	    blockDamagePerSecond = 5f;
    	    unitDamagePerSecond = 10f;     // moderate hazard
    	    damagesBlocks = true;
    	    damagesUnits = true;           // corrodes units
    	    damagesContainers = true;      // eats into storage tanks
    	    containerDamagePerSecond = 2.5f;
    	    containerCorrosionThreshold = 0.3f;

    	    unitAffectsGround = true;
    	    unitAffectsHover  = true;
    	    unitAffectsFlying = false;     // grounded corruption theme


    	    // --- EchoesLiquid conversion properties ---
    	    convertsOtherLiquids = true;
    	    convertibleLiquids = ObjectSet.with(
    	        Liquids.water,
    	        Liquids.oil,
    	        Liquids.cryofluid,
    	        Liquids.arkycite,
    	        Liquids.slag,
    	        Liquids.gallium,
    	        Liquids.neoplasm
    	    );
    	    conversionRatio = 2.0f;
    	    conversionDamagePerSecond = 1.0f;
    	    conversionDamagePerUnit = 0.5f;
    	    conversionUnitsPerSecond = 10f;
    	    conversionDumpUseDiagonals = true;
    	    conversionPlacement = ConversionPlacement.Split;
    	    conversionSplitBufferFraction = 0.5f;
    	    scaleConversionRateOnTargetAmount = true;
    	}};
    }
    
    /** Converts an arbitrary percentage boost increase into heat capacity, where 100 is 100% (no boost). */
    public static float heatCapacityFromPercentBoost(float percentBoost) {
    	return ((percentBoost - 100) / 50);
    }
    // DEV NOTES:
    
	// heatCapacityFromPercentBoost VALUE METHOD:
	// - heatCapacity * 50 + 100 = boost (with the Duo Turret)
	
	// '277' as listed, translates to about 238.85% buff on the 'Duo' turret.
	// 0.3f (30) -> 115%
	// 0.4f (40) -> 120%.
	// 0.9f (90) -> 145%.
	// 1.5f (150) -> 175%.
	// 1.7f (170) -> 185%.
	// 1.8f (180) -> 190%.
	// 2.777f (277) -> 238.85%.
	//float heatCapacity = 0;
	// percentBoost = ((heatCap * 50) + 100);
	// We need to solve for 'heatCap'.
	// (percentBoost - 100) = (50 * heatCap).
	// ((percentBoost - 100) / 50) = heatCap.
	// Make this method:
	//heatCapacity = ((percentBoost - 100) / 50);
	// Return final heatCapacityValue.
}
