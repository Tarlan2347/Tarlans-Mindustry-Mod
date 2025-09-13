package conveyanceReborn.world.blocks.distribution;

import static mindustry.Vars.content;
import static mindustry.Vars.itemSize;
import static mindustry.Vars.tilesize;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.math.geom.Geometry;
import arc.struct.Seq;
import arc.util.Tmp;
import arc.util.io.Reads;
import arc.util.io.Writes;
import mindustry.gen.Building;
import mindustry.graphics.Layer;
import mindustry.logic.LAccess;
import mindustry.type.Item;
import mindustry.world.Edges;
import mindustry.world.blocks.Autotiler.SliceMode;
import mindustry.world.blocks.distribution.Duct;
import mindustry.world.blocks.distribution.Duct.DuctBuild;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatUnit;

/**
 * A Duct variant with arbitrary per-tile item capacity.
 * - Each item is tracked separately.
 * - Items move every frame; per-item step is scaled so aggregate
 *   never exceeds (60 / speed * capacity) items/sec.
 * - Items stop if they hit the front or another stopped item.
 * - Minimum spacing is tileSize / capacity (implemented as normalized 1/capacity).
 * - Otherwise behaves like vanilla Duct (tiling, bridges, acceptance rules).
 *
 * Mindustry 1.50 API.
 */
public class MultiDuct extends Duct{

    /** Maximum items this duct can hold at once (and spacing is based on this). */
    public int capacity = 8;

    public MultiDuct(String name){
        super(name);
        itemCapacity = capacity;
    }

    @Override
    public void init(){
        super.init();
        // keep engine-visible capacity in sync
        itemCapacity = capacity;
    }

    @Override
    public void setStats(){
        super.setStats();
        // Replace vanilla throughput with capacity-scaled throughput
        stats.remove(Stat.itemsMoved);
        stats.add(Stat.itemsMoved, 60f / speed * capacity, StatUnit.itemsSecond);
        stats.add(Stat.itemCapacity, capacity, StatUnit.items);
    }

    @Override
    public TextureRegion[] icons(){
        return new TextureRegion[]{Core.atlas.find("duct-bottom"), topRegions[0]};
    }

    public class MultiDuctBuild extends DuctBuild{
        /** Separate moving items in this tile. */
        public Seq<Moving> moving = new Seq<>();

        // cached next block refs from onProximityUpdate (still use parent’s fields)
        // public @Nullable Building next;
        // public @Nullable DuctBuild nextc;

        @Override
        public void draw(){
            float rotation = rotdeg();
            int r = this.rotation;

            // draw extra ducts facing this one for tiling purposes (same as vanilla)
            for(int i = 0; i < 4; i++){
                if((blending & (1 << i)) != 0){
                    int dir = r - i;
                    float rot = i == 0 ? rotation : (dir) * 90f;
                    drawAt(x + Geometry.d4x(dir) * tilesize * 0.75f, y + Geometry.d4y(dir) * tilesize * 0.75f, 0, rot, i != 0 ? SliceMode.bottom : SliceMode.top);
                }
            }

            // draw all items
            float unitLen = 2f - 1f / speed; // same mapping vanilla uses in Duct
            if(moving.any()){
                Draw.z(Layer.blockUnder + 0.1f);
                for(Moving m : moving){
                    Tmp.v1.set(Geometry.d4x(m.recDir) * tilesize / 2f, Geometry.d4y(m.recDir) * tilesize / 2f)
                    .lerp(Geometry.d4x(r) * tilesize / 2f, Geometry.d4y(r) * tilesize / 2f,
                        Mathf.clamp((m.progress + 1f) / unitLen)
                    );
                    Draw.rect(m.item.fullIcon, x + Tmp.v1.x, y + Tmp.v1.y, itemSize, itemSize);
                }
            }

            Draw.scl(xscl, yscl);
            drawAt(x, y, blendbits, rotation, SliceMode.none);
            Draw.reset();
        }

        @Override
        public void updateTile(){
            // progress space mirrors vanilla duct:
            //   unitLen = (2 - 1/speed)
            //   visual t = (progress + 1) / unitLen
            // handoff when progress >= exitThresh = (1 - 1/speed)
            float unitLen = 2f - 1f / speed;
            float exitThresh = 1f - 1f / speed;
            float exitEps = 1e-4f;

            // base per-frame step vanilla uses
            float baseStep = edelta() / speed * 2f;

            int count = moving.size;
            if(count == 0) return;

            // scale so aggregate never exceeds capacity * baseStep
            float perItemStep = baseStep * Math.min(1f, (float)capacity / (float)count);
            float minGapProgress = unitLen / (float)capacity;

            // process front-to-back so we can enforce spacing behind the leader
            moving.sort((a, b) -> Float.compare(b.progress, a.progress));

            for(int i = 0; i < moving.size; i++){
                Moving m = moving.get(i);

                // proposed new position
                float target = m.progress + perItemStep;

                // keep gap behind the item ahead
                if(i > 0){
                    Moving ahead = moving.get(i - 1);
                    target = Math.min(target, ahead.progress - minGapProgress);
                }

                // if we can reach/past the exit, try to hand off
                if(target >= exitThresh){
                    // snap to the exit threshold for a clean transfer attempt
                    m.progress = exitThresh;

                    if(moveForward(m.item)){
                        // successful transfer to next duct
                        items.remove(m.item, 1);
                        moving.remove(i);
                        i--; // adjust index after removal
                        continue;
                    }else{
                        // blocked: back off a hair so we don't spam transfer attempts
                        float blockedClamp = exitThresh - exitEps;
                        if(i > 0){
                            // still must respect spacing behind the leader
                            Moving ahead = moving.get(Math.max(0, i - 1));
                            blockedClamp = Math.min(blockedClamp, ahead.progress - minGapProgress);
                        }
                        m.progress = Math.min(m.progress, blockedClamp);
                    }
                }else{
                    // normal advance
                    if(target > m.progress) m.progress = target;
                }
            }
        }

        @Override
        public boolean acceptItem(Building source, Item item){
            // no front intake (unless armored logic says so), and obey capacity
            if(moving.size >= capacity) return false;

            if(armored){
                // armored acceptance
                return ((source.block.rotate && source.front() == this && source.block.hasItems && source.block.isDuct) ||
                        Edges.getFacingEdge(source.tile, tile).relativeTo(tile) == rotation);
            }else{
                // standard acceptance - do not accept from front
                return !(source.block.rotate && next == source)
                    && Edges.getFacingEdge(source.tile, tile) != null
                    && Math.abs(Edges.getFacingEdge(source.tile, tile).relativeTo(tile.x, tile.y) - rotation) != 2;
            }
        }

        @Override
        public void handleItem(Building source, Item item){
            super.handleItem(source, item); // keep Items inventory in sync

            // add a separate moving entity for this item
            byte dir = (byte)relativeToEdge(source.tile);

            float unitLen = 2f - 1f / speed;
            float minGapProgress = unitLen / (float)capacity;

            // start new items at or before -1, spaced behind the back-most one
            float start = -1f;
            if(moving.any()){
                Moving back = moving.min(m -> m.progress); // smallest progress
                start = Math.min(-1f, back.progress - minGapProgress);
            }

            moving.add(new Moving(item, start, dir));
            noSleep();
        }

        @Override
        public int removeStack(Item item, int amount){
            // Remove from front-most matching items first so visuals line up with counts.
            int want = Math.min(items.get(item), amount);
            for(int r = 0; r < want; r++){
                // front-most = greatest progress
                int idx = -1;
                float best = -9999f;
                for(int i = 0; i < moving.size; i++){
                    Moving m = moving.get(i);
                    if(m.item == item && m.progress > best){
                        best = m.progress;
                        idx = i;
                    }
                }
                if(idx != -1){
                    moving.remove(idx);
                }else{
                    break; // nothing to remove
                }
            }
            return super.removeStack(item, amount);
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
            nextc = next instanceof DuctBuild d ? d : null;
        }

        @Override
        public double sense(LAccess sensor){
            if(sensor == LAccess.progress){
                if(moving.isEmpty()) return 0;
                // report the leader’s progress for logic blocks
                Moving lead = moving.max(m -> m.progress);
                return lead != null ? lead.progress : 0;
            }
            return super.sense(sensor);
        }

        @Override
        public byte version(){
            return 2;
        }

        @Override
        public void write(Writes write){
            super.write(write);
            write.i(moving.size);
            for(Moving m : moving){
                write.s(m.item == null ? -1 : m.item.id);
                write.b(m.recDir);
                write.f(m.progress);
            }
        }

        @Override
        public void read(Reads read, byte revision){
            super.read(read, revision);
            moving.clear();
            int n = read.i();
            for(int i = 0; i < n; i++){
                short id = read.s();
                byte dir = read.b();
                float prog = read.f();
                Item it = id < 0 ? null : content.item(id);
                if(it != null){
                    moving.add(new Moving(it, prog, dir));
                }
            }
        }

        /** Per-item state within a single duct tile. */
        public class Moving{
            public Item item;
            public float progress;
            public byte recDir;

            public Moving(Item item, float progress, byte recDir){
                this.item = item;
                this.progress = progress;
                this.recDir = recDir;
            }
        }
    }
}
