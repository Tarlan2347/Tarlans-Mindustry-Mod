package conveyanceReborn.world.blocks.power;

import static mindustry.Vars.tilesize;
import static mindustry.Vars.world;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import mindustry.Vars;
import mindustry.core.Renderer;
import mindustry.entities.TargetPriority;
import mindustry.game.Team;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.world.Tile;
import mindustry.world.blocks.power.BeamNode;
import mindustry.world.blocks.power.PowerBlock;
import mindustry.world.blocks.power.PowerGraph;
import mindustry.world.blocks.power.PowerNode;
import mindustry.world.meta.Env;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatUnit;

import java.util.Arrays;

/** A minimal power block: cast ONE ray from the north face's far-left tile straight up.
 *  Raycasting and rendering use tile centers only. */
public class MultiBeamNode extends PowerBlock {

    private static final int maxRange = 30; // unused here, but keep parity with vanilla

    public int range = 5;

    public TextureRegion laser, laserEnd;

    public Color  laserColor1 = Color.white;
    public Color  laserColor2 = Color.valueOf("ffd9c2");
    public float  pulseScl = 7f, pulseMag = 0.05f;
    public float  laserWidth = 0.4f;

    public MultiBeamNode(String name){
        super(name);
        consumesPower = outputsPower = false;
        drawDisabled = false;
        envEnabled |= Env.space;
        allowDiagonal = false;
        underBullets = true;
        priority = TargetPriority.transport;
    }

    @Override
    public void load(){
        super.load();
        laser    = Core.atlas.find(name + "-beam",     "power-beam");
        laserEnd = Core.atlas.find(name + "-beam-end", "power-beam-end");
    }

    @Override
    public void setBars(){
        super.setBars();
        addBar("power",     PowerNode.makePowerBalance());
        addBar("batteries", PowerNode.makeBatteryBalance());
    }

    @Override
    public void setStats(){
        super.setStats();
        stats.add(Stat.powerRange, range, StatUnit.blocks);
    }

    @Override
    public void init(){
        super.init();
    }
    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid){
        if (size == 0) {}
        if (size == 1) {
	        float offset = 0.75f;
	        int maxRange = range;
	        Building validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x, y + r);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x) * tilesize, (y + offset) * tilesize,
	                (x) * tilesize, ((y + offset) + maxRange) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	
	    	
	    	
	    	// Reset vals.
	    	offset = 0.75f;
	    	maxRange = range;
	        validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x, y - r);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x) * tilesize, (y - offset) * tilesize,
	                (x) * tilesize, ((y - offset) - maxRange) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	
	    	
	    	
	    	// Reset vals.
	    	offset = 0.75f;
	    	maxRange = range;
	        validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x + r, y);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x + offset) * tilesize, (y) * tilesize,
	                ((x + offset) + maxRange) * tilesize, (y) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	
	    	
	    	
	    	// Reset vals.
	    	offset = 0.75f;
	    	maxRange = range;
	        validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x - r, y);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x - offset) * tilesize, (y) * tilesize,
	                ((x - offset) - maxRange) * tilesize, (y) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
        }
        if (size == 2) {
	    	// Set Vals
	    	// NORTH 1
	        float offset = 0.75f;
	        int maxRange = range;
	        Building validBuilding = null;
	    	for (int r = 2; r < range + 3; r++) {
	            var building = world.build(x, y + r);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 2;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 2;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x) * tilesize, (y + 1 + offset) * tilesize,
	                (x) * tilesize, ((y + 1 + offset) + maxRange) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	// Reset Vals
	    	// NORTH 2
	        offset = 0.75f;
	        maxRange = range;
	        validBuilding = null;
	    	for (int r = 2; r < range + 3; r++) {
	            var building = world.build(x + 1, y + r);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 2;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 2;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x + 1) * tilesize, (y + 1 + offset) * tilesize,
	                (x + 1) * tilesize, ((y + 1 + offset) + maxRange) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	
	    	
	    	// Reset Vals
	    	// SOUTH 1
	        offset = 0.75f;
	        maxRange = range;
	        validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x, y - r);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x) * tilesize, (y - offset) * tilesize,
	                (x) * tilesize, ((y - offset) - maxRange) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	// Reset Vals
	    	// SOUTH 2
	        offset = 0.75f;
	        maxRange = range;
	        validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x + 1, y - r);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x + 1) * tilesize, (y - offset) * tilesize,
	                (x + 1) * tilesize, ((y - offset) - maxRange) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	
	    	
	    	// Reset Vals
	    	// EAST 1
	        offset = 0.75f;
	        maxRange = range;
	        validBuilding = null;
	    	for (int r = 2; r < range + 3; r++) {
	            var building = world.build(x + r, y);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 2;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 2;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x + 1 + offset) * tilesize, (y) * tilesize,
	                ((x + 1 + offset) + maxRange) * tilesize, (y) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	// Reset Vals
	    	// EAST 2
	        offset = 0.75f;
	        maxRange = range;
	        validBuilding = null;
	    	for (int r = 2; r < range + 3; r++) {
	            var building = world.build(x + r, y + 1);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 2;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 2;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x + 1 + offset) * tilesize, (y + 1) * tilesize,
	                ((x + 1 + offset) + maxRange) * tilesize, (y + 1) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	
	    	
	    	// Reset Vals
	    	// WEST 1
	        offset = 0.75f;
	        maxRange = range;
	        validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x - r, y);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x - offset) * tilesize, (y) * tilesize,
	                ((x - offset) - maxRange) * tilesize, (y) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
	    	// Reset Vals
	    	// WEST 2
	        offset = 0.75f;
	        maxRange = range;
	        validBuilding = null;
	    	for (int r = 1; r < range + 2; r++) {
	            var building = world.build(x - r, y + 1);
	            if(building != null && building.isInsulated()){
	            	maxRange = r - 1;
	            	break;
	            }
	            if(building != null && building.block.hasPower && building.team == Vars.player.team()){
	            	maxRange = r - 1;
	            	validBuilding = building;
	            	break;
	            }
	    	}
	    	Drawf.dashLine( // Render dashed beam preview until end point.
	                Pal.placing,
	                (x - offset) * tilesize, (y + 1) * tilesize,
	                ((x - offset) - maxRange) * tilesize, (y + 1) * tilesize
	            );
	    	if(validBuilding != null){
	            Drawf.square(validBuilding.x, validBuilding.y, validBuilding.block.size * tilesize/2f + 2.5f, 0f);
	        }
        }
    }
    public class MultiBeamNodeBuild extends Building {}
}
