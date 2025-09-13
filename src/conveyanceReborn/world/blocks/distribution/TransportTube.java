package conveyanceReborn.world.blocks.distribution;

import arc.Core;
import arc.func.Boolf;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.math.geom.Point2;
import arc.struct.Seq;
import arc.util.Eachable;
import arc.util.Nullable;
import arc.util.Tmp;
import arc.util.io.Reads;
import arc.util.io.Writes;
import mindustry.content.Blocks;
import mindustry.entities.TargetPriority;
import mindustry.entities.units.BuildPlan;
import mindustry.gen.Building;
import mindustry.gen.Teamc;
import mindustry.graphics.Layer;
import mindustry.input.Placement;
import mindustry.logic.LAccess;
import mindustry.type.Item;
import mindustry.world.Block;
import mindustry.world.Edges;
import mindustry.world.Tile;
import mindustry.world.blocks.Autotiler;
import mindustry.world.blocks.distribution.*;
import mindustry.world.meta.BlockGroup;
import mindustry.world.meta.Env;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatUnit;

import static mindustry.Vars.itemSize;
import static mindustry.Vars.tilesize;

public class TransportTube extends Block implements Autotiler{
    public float speed = 5f;
    public boolean armored = false;
    public Color transparentColor = new Color(0.4f, 0.4f, 0.4f, 0.1f);

    public TextureRegion[] topRegions;
    public TextureRegion[] botRegions;

    @Override
    public void load(){
        super.load();

        // topRegions -> loads "superfluousduct-top-0" through "superfluousduct-top-4"
        topRegions = new TextureRegion[5];
        for(int i = 0; i < topRegions.length; i++){
            topRegions[i] = Core.atlas.find(name + "-top-" + i);
        }

        // botRegions -> loads "superfluousduct-bottom-0" through "superfluousduct-bottom-4"
        botRegions = new TextureRegion[5];
        for(int i = 0; i < botRegions.length; i++){
            // fallback to "duct-bottom-i" if your custom sprite doesn’t exist
            TextureRegion found = Core.atlas.find(name + "-bottom-" + i, "duct-bottom-" + i);
            botRegions[i] = found;
        }
    }
    @Override
    public void setStats(){
        super.setStats();
        stats.add(Stat.speed, (60f / speed) * itemCapacity, StatUnit.itemsSecond);
    }


    public @Nullable Block bridgeReplacement, junctionReplacement;

    public TransportTube(String name){
        super(name);

        group = BlockGroup.transportation;
        update = true;
        solid = false;
        hasItems = true;
        conveyorPlacement = true;
        unloadable = false;
        itemCapacity = 1;
        noUpdateDisabled = true;
        underBullets = true;
        rotate = true;
        noSideBlend = true;
        isDuct = true;
        priority = TargetPriority.transport;
        envEnabled = Env.space | Env.terrestrial | Env.underwater;
    }

    @Override
    public void init(){
        super.init();

        if(bridgeReplacement == null || !(bridgeReplacement instanceof DuctBridge || bridgeReplacement instanceof ItemBridge)) bridgeReplacement = Blocks.ductBridge;
        //if(junctionReplacement == null) junctionReplacement = Blocks.ductJunction;
    }

    @Override
    public void drawPlanRegion(BuildPlan plan, Eachable<BuildPlan> list){
        int[] bits = getTiling(plan, list);

        if(bits == null) return;

        Draw.scl(bits[1], bits[2]);
        Draw.alpha(0.5f);
        Draw.rect(botRegions[bits[0]], plan.drawx(), plan.drawy(), plan.rotation * 90);
        Draw.color();
        Draw.rect(topRegions[bits[0]], plan.drawx(), plan.drawy(), plan.rotation * 90);
        Draw.scl();
    }

    @Override
    public boolean blendsArmored(Tile tile, int rotation, int otherx, int othery, int otherrot, Block otherblock){
        return Point2.equals(tile.x + Geometry.d4(rotation).x, tile.y + Geometry.d4(rotation).y, otherx, othery)
                || ((!otherblock.rotatedOutput(otherx, othery, tile) && Edges.getFacingEdge(otherblock, otherx, othery, tile) != null &&
                Edges.getFacingEdge(otherblock, otherx, othery, tile).relativeTo(tile) == rotation) ||

                ((otherblock.rotatedOutput(otherx, othery, tile)) && (otherblock.isDuct) && Point2.equals(otherx + Geometry.d4(otherrot).x, othery + Geometry.d4(otherrot).y, tile.x, tile.y)));
    }

    @Override
    public boolean blends(Tile tile, int rotation, int otherx, int othery, int otherrot, Block otherblock){
        if(!armored){
            return (otherblock.outputsItems() || (lookingAt(tile, rotation, otherx, othery, otherblock) && otherblock.hasItems))
                    && lookingAtEither(tile, rotation, otherx, othery, otherrot, otherblock);
        }else{
            return (otherblock.outputsItems() && blendsArmored(tile, rotation, otherx, othery, otherrot, otherblock)) || (lookingAt(tile, rotation, otherx, othery, otherblock) && otherblock.hasItems);
        }
    }

    @Override
    public TextureRegion[] icons(){
        return new TextureRegion[]{Core.atlas.find("duct-bottom"), topRegions[0]};
    }

    @Override
    public Block getReplacement(BuildPlan req, Seq<BuildPlan> plans){
        if(junctionReplacement == null || !junctionReplacement.unlockedNow() || junctionReplacement.isHidden()) return this;

        Boolf<Point2> cont = p -> plans.contains(o -> o.x == req.x + p.x && o.y == req.y + p.y && (req.block instanceof Duct || req.block instanceof DuctJunction));
        return cont.get(Geometry.d4(req.rotation)) &&
                cont.get(Geometry.d4(req.rotation - 2)) &&
                req.tile() != null &&
                req.tile().block() instanceof Duct &&
                Mathf.mod(req.tile().build.rotation - req.rotation, 2) == 1 ? junctionReplacement : this;
    }

    @Override
    public void handlePlacementLine(Seq<BuildPlan> plans){
        if(bridgeReplacement == null) return;
        boolean hasJunction = junctionReplacement != null && junctionReplacement.unlockedNow() && !junctionReplacement.isHidden();
        if(bridgeReplacement instanceof ItemBridge bridge) Placement.calculateBridges(plans, bridge, hasJunction, b -> b instanceof Duct || b instanceof StackConveyor || b instanceof Conveyor);
        if(bridgeReplacement instanceof DuctBridge bridge) Placement.calculateBridges(plans, bridge, hasJunction, b -> b instanceof Duct || b instanceof StackConveyor || b instanceof Conveyor);
    }

    public class SuperfluousDuctBuild extends Building{
        // --- visual & tiling state (unchanged) ---
        public int recDir = 0; // kept for backward compat, used when reconstructing
        public int blendbits, xscl, yscl, blending;
        public @Nullable Building next;
        public @Nullable SuperfluousDuctBuild nextc;

        // --- multi-item transit state ---
        /** One moving item inside this duct. */
        public class TransitItem{
            public Item item;
            public float progress;
            public int recDir;
        }

        /** Items currently sliding through this duct. Size must never exceed block.itemCapacity. */
        public Seq<TransitItem> inTransit = new Seq<>();

        /** Minimal visual spacing between items (in "progress" units). Tweak to your taste. */
        private static final float minGap = 0.20f;

        @Override
        public void draw(){
            float rotation = rotdeg();
            int r = this.rotation;

            // draw extra ducts facing this one for tiling purposes (unchanged)
            for(int i = 0; i < 4; i++){
                if((blending & (1 << i)) != 0){
                    int dir = r - i;
                    float rot = i == 0 ? rotation : (dir) * 90f;
                    drawAt(x + Geometry.d4x(dir) * tilesize * 0.75f, y + Geometry.d4y(dir) * tilesize * 0.75f, 0, rot, i != 0 ? SliceMode.bottom : SliceMode.top);
                }
            }

            // draw all moving items, conveyor-style
            if(inTransit.any()){
                Draw.z(Layer.blockUnder + 0.1f);
                for(int i = 0; i < inTransit.size; i++){
                    TransitItem t = inTransit.get(i);

                    // same interpolation you used for single item
                    Tmp.v1.set(Geometry.d4x(t.recDir) * tilesize / 2f, Geometry.d4y(t.recDir) * tilesize / 2f)
                            .lerp(Geometry.d4x(r) * tilesize / 2f, Geometry.d4y(r) * tilesize / 2f,
                                    Mathf.clamp((t.progress + 1f) / (2f - 1f / speed)));

                    Draw.rect(t.item.fullIcon, x + Tmp.v1.x, y + Tmp.v1.y, itemSize, itemSize);
                }
            }

            Draw.scl(xscl, yscl);
            drawAt(x, y, blendbits, rotation, SliceMode.none);
            Draw.reset();
        }

        @Override
        public void payloadDraw(){
            Draw.rect(fullIcon, x, y);
        }

        protected void drawAt(float x, float y, int bits, float rotation, SliceMode slice){
            Draw.z(Layer.blockUnder);
            Draw.rect(sliced(botRegions[bits], slice), x, y, rotation);

            Draw.z(Layer.blockUnder + 0.2f);
            Draw.color(transparentColor);
            Draw.rect(sliced(botRegions[bits], slice), x, y, rotation);
            Draw.color();
            Draw.rect(sliced(topRegions[bits], slice), x, y, rotation);
        }

        @Override
        public void handleItem(Building source, Item item){
            // buffer numerically
            items.add(item, 1);

            // spawn a transit entry immediately if room
            if(inTransit.size < ((TransportTube)block).itemCapacity){
                TransitItem t = new TransitItem();
                t.item = item;

                // spawn offset: stagger new entries so they don't all start at -1f
                float minGap = 1.2f / ((TransportTube)block).itemCapacity;
                if(!inTransit.isEmpty()){
                    TransitItem last = inTransit.peek();
                    t.progress = Math.min(-1f, last.progress - minGap);
                }else{
                    t.progress = -1f;
                }

                t.recDir = relativeToEdge(source.tile);
                inTransit.add(t);
            }

            noSleep();
        }

        @Override
        public void updateTile(){
            if(inTransit.isEmpty()){
                tryFillTransitFromBuffer();
                return;
            }

            // 1) advance everyone
            for(int i = 0; i < inTransit.size; i++){
                TransitItem t = inTransit.get(i);
                t.progress += edelta() / speed * 2f;
            }

            // 2) flush items that reached the exit
            float threshold = 1f - 1f / speed;
            inTransit.sort((a, b) -> Float.compare(b.progress, a.progress));

            for(int i = 0; i < inTransit.size; i++){
                TransitItem t = inTransit.get(i);
                if(t.progress >= threshold && moveForward(t.item)){
                    items.remove(t.item, 1);
                    inTransit.remove(i--);
                }else if(t.progress > threshold){
                    t.progress = threshold;
                }
            }

            // 3) spacing pass (soft repulsion)
            if(inTransit.size >= 2){
                float minGap = 1.2f / ((TransportTube)block).itemCapacity;
                for(int i = 1; i < inTransit.size; i++){
                    TransitItem prev = inTransit.get(i - 1);
                    TransitItem cur = inTransit.get(i);

                    float allowed = prev.progress - minGap;
                    if(cur.progress > allowed){
                        // gently push back rather than hard snap
                        cur.progress = Mathf.lerp(cur.progress, allowed, 0.5f);
                    }
                }
            }

            // 4) backfill from buffer
            tryFillTransitFromBuffer();
        }



        /** Fill inTransit from buffered items if we haven't reached capacity. */
        private void tryFillTransitFromBuffer(){
            int cap = block.itemCapacity;
            // keep the numeric buffer (items) and the moving list (inTransit) aligned
            int desired = Math.min(items.total(), cap);
            while(inTransit.size < desired){
                Item nextItem = items.first(); // simple policy: take the first available kind
                if(nextItem == null) break;

                TransitItem t = new TransitItem();
                t.item = nextItem;
                t.progress = -1f; // spawn at the entry
                // if we don't know the source, assume from back (same as block rotation)
                t.recDir = rotation;
                inTransit.add(t);
            }

            if(inTransit.any()) noSleep();
        }

        @Override
        public boolean acceptItem(Building source, Item item){
            // Respect armored/front rules exactly like before, but allow up to capacity.
            boolean geomOk = armored ?
                    // armored acceptance
                    ((source.block.rotate && source.front() == this && source.block.hasItems && source.block.isDuct) ||
                            Edges.getFacingEdge(source.tile, tile).relativeTo(tile) == rotation)
                    :
                    // standard acceptance - do not accept from front
                    !(source.block.rotate && next == source) &&
                            Edges.getFacingEdge(source.tile, tile) != null &&
                            Math.abs(Edges.getFacingEdge(source.tile, tile).relativeTo(tile.x, tile.y) - rotation) != 2;

            return geomOk && inTransit.size < block.itemCapacity && items.total() < block.itemCapacity;
        }

        

        @Override
        public void handleStack(Item item, int amount, Teamc source){
            // Accept stacks (e.g., bridges). We'll queue as many visuals as capacity allows now,
            // the rest will get spawned by tryFillTransitFromBuffer().
            super.handleStack(item, amount, source);

            int canVisualize = Math.min(amount, Math.max(0, block.itemCapacity - inTransit.size));
            int dir = (source instanceof Building b) ? relativeToEdge(b.tile) : rotation;

            for(int i = 0; i < canVisualize; i++){
                TransitItem t = new TransitItem();
                t.item = item;
                t.progress = -1f;
                t.recDir = dir;
                inTransit.add(t);
            }

            if(inTransit.any()) noSleep();
        }

        @Override
        public int removeStack(Item item, int amount){
            // Keep visuals consistent if external logic pulls from our buffer.
            int toRemove = Math.min(amount, items.get(item));
            int removed = super.removeStack(item, toRemove);

            // Remove that many instances from inTransit (oldest first).
            for(int k = 0; k < removed; k++){
                int idx = -1;
                // find the *least* progressed matching item
                float best = Float.POSITIVE_INFINITY;
                for(int i = 0; i < inTransit.size; i++){
                    TransitItem t = inTransit.get(i);
                    if(t.item == item && t.progress < best){
                        best = t.progress;
                        idx = i;
                    }
                }
                if(idx != -1) inTransit.remove(idx);
            }
            return removed;
        }

        @Override
        public void onProximityUpdate(){
            super.onProximityUpdate();

            int[] bits = buildBlending(tile, rotation, null, true);
            blendbits = bits[0];
            xscl = bits[1];
            yscl = bits[2];
            blending = bits[4];
            next = front();
            nextc = next instanceof SuperfluousDuctBuild d ? d : null;
        }

        @Override
        public byte version(){
            return 2; // bumped for multi-item state
        }

        @Override
        public void write(Writes write){
            super.write(write);
            // Persist in-transit items: count, then each (item id, progress, recDir).
            write.i(inTransit.size);
            for(int i = 0; i < inTransit.size; i++){
                TransitItem t = inTransit.get(i);
                write.s((short)t.item.id);
                write.f(t.progress);
                write.b((byte)t.recDir);
            }
        }

        @Override
        public void read(Reads read, byte revision){
            super.read(read, revision);
            inTransit.clear();

            if(revision >= 2){
                int n = read.i();
                for(int i = 0; i < n; i++){
                    int itemId = read.s();
                    float prog = read.f();
                    int dir = read.b();
                    Item it = mindustry.Vars.content.item(itemId);
                    if(it != null){
                        TransitItem t = new TransitItem();
                        t.item = it;
                        t.progress = prog;
                        t.recDir = dir;
                        inTransit.add(t);
                    }
                }
            }else{
                // Legacy: reconstruct visuals from buffered items
                // spawn entries with default dir; real dirs will be correct for newly accepted items
                int desired = Math.min(items.total(), block.itemCapacity);
                for(int i = 0; i < desired; i++){
                    Item it = items.first();
                    if(it == null) break;
                    TransitItem t = new TransitItem();
                    t.item = it;
                    t.progress = -1f;
                    t.recDir = rotation;
                    inTransit.add(t);
                }
            }
        }

        @Override
        public double sense(LAccess sensor){
            if(sensor == LAccess.progress){
                if(inTransit.isEmpty()) return 0;
                float sum = 0f;
                for(int i = 0; i < inTransit.size; i++) sum += inTransit.get(i).progress;
                // normalize to 0..1-ish like before
                float denom = (2f - 1f / speed);
                return Mathf.clamp(((sum / inTransit.size) + 1f) / denom);
            }
            return super.sense(sensor);
        }
    }
}
