package conveyanceReborn.world.blocks.power;

import static mindustry.Vars.tilesize;
import static mindustry.Vars.world;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.Point2;
import mindustry.Vars;
import mindustry.entities.TargetPriority;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.graphics.Pal;
import mindustry.world.Tile;
import mindustry.world.blocks.power.PowerBlock;
import mindustry.world.blocks.power.PowerNode;
import mindustry.world.meta.Env;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatUnit;

import java.util.ArrayList;
import java.util.List;

/** Beam node that scans orthogonally from edge anchors and links graphs to the *first* power block on each ray.
 * Visual beams are cached per re-link tick; power links are the only persisted state. */
public class EchoesBeamNode extends PowerBlock {

    @SuppressWarnings("unused")
    private static final int maxRange = 30;

    public int range = 5;

    // visuals
    public TextureRegion laser, laserEnd;
    public Color  laserColor1 = Color.white;
    public Color  laserColor2 = Color.valueOf("ffd9c2");
    public float  pulseScl = 7f, pulseMag = 0.05f;
    public float  laserWidth = 0.4f;

    // preview tuning
    private static final float TRACK_OFFSET = 0.75f;
    private static final float HIGHLIGHT_PAD = 2.5f;
    private static final int   EXTRA_LOOKAHEAD = 1;

    public EchoesBeamNode(String name){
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
        updateClipRadius((range + size + 1) * tilesize);
    }

    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid){
        EdgeAnchors anchors = computeEdgeAnchors(x, y, size);

        for(Point2 a : anchors.north) drawBeamFromAnchor(a.x, a.y, 0,  1);
        for(Point2 a : anchors.south) drawBeamFromAnchor(a.x, a.y, 0, -1);
        for(Point2 a : anchors.east ) drawBeamFromAnchor(a.x, a.y, 1,  0);
        for(Point2 a : anchors.west ) drawBeamFromAnchor(a.x, a.y,-1,  0);
    }

    /** Dashed preview during placement. */
    private void drawBeamFromAnchor(int ax, int ay, int dx, int dy){
        int maxR = range + EXTRA_LOOKAHEAD;
        int stop = -1;
        Building target = null;

        for(int r = 1; r <= maxR; r++){
            int tx = ax + dx * r, ty = ay + dy * r;
            Building b = world.build(tx, ty);
            if(b == null) continue;

            if(b.isInsulated()){
                stop = r - 1;
                break;
            }
            if(b.block.hasPower && b.team == Vars.player.team()){
                stop = r - 1;
                target = b;
                break;
            }
        }

        int drawLen = (stop >= 0 ? stop : range);

        float sx = (ax + (dx != 0 ? (dx > 0 ? TRACK_OFFSET : -TRACK_OFFSET) : 0f)) * tilesize;
        float sy = (ay + (dy != 0 ? (dy > 0 ? TRACK_OFFSET : -TRACK_OFFSET) : 0f)) * tilesize;
        float ex = sx + dx * drawLen * tilesize;
        float ey = sy + dy * drawLen * tilesize;

        Drawf.dashLine(Pal.placing, sx, sy, ex, ey);

        if(target != null){
            Drawf.square(target.x, target.y, target.block.size * tilesize / 2f + HIGHLIGHT_PAD, 0f);
        }
    }

    /** Edge tiles for any size (odd/even) footprint. */
    private EdgeAnchors computeEdgeAnchors(int x, int y, int size){
        List<Point2> north = new ArrayList<>();
        List<Point2> south = new ArrayList<>();
        List<Point2> east  = new ArrayList<>();
        List<Point2> west  = new ArrayList<>();

        int half = size / 2;

        if(size % 2 == 1){
            for(int i = -half; i <= half; i++){
                north.add(new Point2(x + i, y + half));
                south.add(new Point2(x + i, y - half));
                east .add(new Point2(x + half, y + i));
                west .add(new Point2(x - half, y + i));
            }
        }else{
            for(int i = 0; i < size; i++){
                north.add(new Point2(x + i, y + half));
                south.add(new Point2(x + i, y - (half - 1)));
                east .add(new Point2(x + half, y + i));
                west .add(new Point2(x - (half - 1), y + i));
            }
        }

        return new EdgeAnchors(north, south, east, west);
    }

    private static class EdgeAnchors{
        final List<Point2> north, south, east, west;
        EdgeAnchors(List<Point2> n, List<Point2> s, List<Point2> e, List<Point2> w){
            this.north = n; this.south = s; this.east = e; this.west = w;
        }
    }

    /** Helper that scans first valid target per ray. */
    private static final class LinkUtil {
        static arc.struct.IntSeq scanAllTargets(EchoesBeamNode block, int bx, int by, int size, int range, mindustry.game.Team team){
            arc.struct.IntSeq out = new arc.struct.IntSeq();
            EdgeAnchors A = block.computeEdgeAnchors(bx, by, size);
            for(Point2 p : A.north) scanOneRay(p.x, p.y, 0,  1, range, team, out);
            for(Point2 p : A.south) scanOneRay(p.x, p.y, 0, -1, range, team, out);
            for(Point2 p : A.east ) scanOneRay(p.x, p.y, 1,  0, range, team, out);
            for(Point2 p : A.west ) scanOneRay(p.x, p.y,-1,  0, range, team, out);
            return out;
        }

        private static void scanOneRay(int ax, int ay, int dx, int dy, int range, mindustry.game.Team team, arc.struct.IntSeq out){
            final int maxR = range + EXTRA_LOOKAHEAD;
            for(int r = 1; r <= maxR; r++){
                Tile t = world.tile(ax + dx * r, ay + dy * r);
                if(t == null) break;

                Building b = t.build;
                if(b == null) continue;

                if(b.isInsulated()) break;

                if(b.block.hasPower && b.team == team){
                    out.addUnique(b.pos());
                    break;
                }
            }
        }
    }

    // ========================================================================
    //                               BUILD
    // ========================================================================
    public class MultiBeamNodeBuild extends Building {

        /** Only store endpoints we linked power to; visuals are rebuilt from these. */
        private final arc.struct.IntSeq currentLinks = new arc.struct.IntSeq();
        private int lastChange = -2;

        // --- SAFE LINK/UNLINK ------------------------------------------------
        private void safeUnlink(Building other, int otherPos){
            // our side
            if(power != null){
                power.links.removeValue(otherPos);
            }

            // other side + reflow
            if(other != null && other.isAdded() && other.power != null){
                other.power.links.removeValue(this.pos());

                if(power != null){
                    var g1 = new mindustry.world.blocks.power.PowerGraph();
                    g1.reflow(this);
                }
                var g2 = new mindustry.world.blocks.power.PowerGraph();
                g2.reflow(other);
            }
        }

        private void safeLink(Building other, int otherPos){
            if(other == null || !other.isAdded() || other.power == null || power == null) return;

            power.links.addUnique(otherPos);
            other.power.links.addUnique(this.pos());
            power.graph.addGraph(other.power.graph);
        }

        // --------------------------------------------------------------------

        @Override
        public void updateTile(){
            if(lastChange != world.tileChanges){
                lastChange = world.tileChanges;
                relinkPower();
            }
        }

        /** Scan, then diff against currentLinks; safely add/remove graph edges. */
        private void relinkPower(){
            // desired now
            arc.struct.IntSeq desired = LinkUtil.scanAllTargets(EchoesBeamNode.this, tile.x, tile.y, size, range, team);

            // unlink any that disappeared
            int[] prev = currentLinks.toArray();
            for(int i = 0; i < prev.length; i++){
                int pos = prev[i];
                if(!desired.contains(pos)){
                    Building other = world.build(Point2.x(pos), Point2.y(pos));
                    safeUnlink(other, pos);
                    currentLinks.removeValue(pos);
                }
            }

            // link new endpoints
            for(int i = 0; i < desired.size; i++){
                int pos = desired.get(i);
                if(!currentLinks.contains(pos)){
                    Building other = world.build(Point2.x(pos), Point2.y(pos));
                    safeLink(other, pos);
                    if(other != null && other.isAdded() && other.power != null && power != null){
                        currentLinks.addUnique(pos);
                    }
                }
            }

            // rebuild render beams from *valid* links
            beams.clear();
            EdgeAnchors A = computeEdgeAnchors(tile.x, tile.y, size);

            for(int i = 0; i < currentLinks.size; i++){
                int pos = currentLinks.get(i);
                Building target = world.build(Point2.x(pos), Point2.y(pos));

                // scrub stale entries proactively
                if(target == null || !target.isAdded() || target.power == null){
                    currentLinks.removeValue(pos);
                    continue;
                }

                collectRaysToTarget(A.north, 0,  1, target, beams);
                collectRaysToTarget(A.south, 0, -1, target, beams);
                collectRaysToTarget(A.east , 1,  0, target, beams);
                collectRaysToTarget(A.west , -1, 0, target, beams);
            }
        }

        /** From a set of anchors in one direction, add every ray that reaches 'target'.
         * Skips adjacent hits (r == 1) to avoid sub-tile beams. */
        private void collectRaysToTarget(List<Point2> anchors, int dx, int dy, Building target, arc.struct.Seq<VBeam> out){
            final int maxR = range + EXTRA_LOOKAHEAD;
            for(Point2 p : anchors){
                for(int r = 1; r <= maxR; r++){
                    Tile t = world.tile(p.x + dx * r, p.y + dy * r);
                    if(t == null) break;

                    Building b = t.build;
                    if(b == null) continue;
                    if(b.isInsulated()) break;

                    if(b == target){
                        if(r > 1){ // not adjacent
                            VBeam vb = new VBeam();
                            vb.ax = p.x; vb.ay = p.y; vb.dx = dx; vb.dy = dy;
                            vb.hit = t; vb.r = r; vb.otherPos = target.pos();
                            out.add(vb);
                        }
                        break; // stop this anchor once we reached the target
                    }
                }
            }
        }

        /** Prefer unique drawer to avoid double beams between the same pair. */
        private boolean isPrimaryDrawer(Building other){
            if(!(other.block instanceof EchoesBeamNode)) return true;
            if(other.id != id) return id < other.id;
            int or = ((EchoesBeamNode)other.block).range;
            return range >= or;
        }

        @Override
        public void draw(){
            super.draw();
            if(Mathf.zero(mindustry.core.Renderer.laserOpacity) || team == mindustry.game.Team.derelict) return;

            arc.graphics.g2d.Draw.z(mindustry.graphics.Layer.power);
            arc.graphics.g2d.Draw.color(laserColor1, laserColor2,
                (1f - power.graph.getSatisfaction()) * 0.86f + Mathf.absin(3f, 0.1f));
            arc.graphics.g2d.Draw.alpha(mindustry.core.Renderer.laserOpacity);

            float w = laserWidth + Mathf.absin(pulseScl, pulseMag);
            float poff = tilesize / 2f;

            for(int i = 0; i < beams.size; i++){
                VBeam vb = beams.get(i);
                Building other = world.build(Point2.x(vb.otherPos), Point2.y(vb.otherPos));
                if(other == null || other.power == null) continue;
                if(!isPrimaryDrawer(other)) continue;

                float sx = vb.ax * tilesize + vb.dx * poff;
                float sy = vb.ay * tilesize + vb.dy * poff;
                float ex = vb.hit.worldx() - vb.dx * poff;
                float ey = vb.hit.worldy() - vb.dy * poff;

                // skip beams shorter than one tile (adjacent/touching)
                if(Math.max(Math.abs(ex - sx), Math.abs(ey - sy)) < tilesize) continue;

                Drawf.laser(laser, laserEnd, sx, sy, ex, ey, w);
            }

            arc.graphics.g2d.Draw.reset();
        }

        @Override
        public void pickedUp(){
            // safely unlink everything we know about, then clear
            int[] prev = currentLinks.toArray();
            for(int i = 0; i < prev.length; i++){
                int pos = prev[i];
                Building other = world.build(Point2.x(pos), Point2.y(pos));
                safeUnlink(other, pos);
            }
            currentLinks.clear();
        }

        // --- render-only beam record (persistent until relinkPower() refreshes) ---
        private final class VBeam{
            int ax, ay;     // anchor tile
            int dx, dy;     // direction: (0,±1) or (±1,0)
            Tile hit;       // first tile of the target we collided with
            int r;          // steps from anchor to hit
            int otherPos;   // target building pos()
        }
        private final arc.struct.Seq<VBeam> beams = new arc.struct.Seq<>();
    }
}