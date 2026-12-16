// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.Listener;
import dev.lone.itemsadder.Main;
import org.bukkit.block.BlockFace;
import java.util.Random;
import org.bukkit.Chunk;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.event.world.ChunkPopulateEvent;
import org.bukkit.World;

public class gy extends gB<gz> implements U
{
    int zp;
    int zq;
    
    public gy(final World world) {
        super(world);
        this.zp = 0;
        this.zq = 255;
    }
    
    @EventHandler
    private void a(final ChunkPopulateEvent chunkPopulateEvent) {
        if (!chunkPopulateEvent.getWorld().equals(this.zt.get())) {
            return;
        }
        final List<Block> a = pp.lt().Oo.a(chunkPopulateEvent.getChunk(), this.zp, this.zq);
        final Iterator<T> iterator = this.zu.iterator();
        while (iterator.hasNext()) {
            this.a(a, chunkPopulateEvent.getChunk(), rL.ql, (gz)iterator.next());
        }
    }
    
    private boolean a(final List<Block> list, final Chunk chunk, final Random random, final gz gz) {
        final double ps = rL.ps();
        if (gz.zz != -1.0 && ps * 100.0 > gz.zz) {
            return false;
        }
        final int nextInt = random.nextInt(gz.zw);
        int n = 0;
        final Integer a = a(list, gz, nextInt, random);
        if (a == null) {
            return false;
        }
        boolean b = false;
        for (int intValue = a; intValue < list.size() && n < nextInt; ++intValue) {
            final Block block = list.get(intValue);
            final Block relative = block.getRelative(BlockFace.DOWN);
            if (gz.zC || !jr.aU(relative)) {
                if (gz.zr == gA.SURFACE) {
                    if (!relative.getType().isSolid()) {
                        continue;
                    }
                }
                else if (gz.zr == gA.CEILING && !block.getRelative(BlockFace.UP).getType().isSolid()) {
                    continue;
                }
                if (this.aM(block) && gz.aK(block) && gz.s(relative.getType())) {
                    gz.aN(block);
                    b = true;
                    ++n;
                }
                if (b && R.dq) {
                    ru.dT("Generated " + gz.zv.getNamespacedID() + " cave decoration at coords: " + block.getX() + ", " + block.getY() + ", " + block.getZ() + " in world " + chunk.getWorld().getName() + " ( /tppos " + block.getX() + " " + block.getY() + " " + block.getZ() + ") - scanned " + list.size() + " air blocks.");
                }
            }
        }
        return b;
    }
    
    private boolean aM(final Block block) {
        return block.getType().isAir() || jr.jR().x(block.getType());
    }
    
    private static Integer a(final List<Block> list, final gz gz, final int n, final Random random) {
        int size = list.size() - n;
        if (size <= 0) {
            size = list.size();
        }
        if (size <= 0) {
            return null;
        }
        final int nextInt = random.nextInt(size);
        final Block block = list.get(nextInt);
        if (block.getY() <= gz.zx && block.getY() >= gz.zy) {
            return nextInt;
        }
        Integer value = null;
        Integer value2 = null;
        for (int i = 0; i < list.size(); ++i) {
            final Block block2 = list.get(i);
            if (block2.getY() >= gz.zy) {
                if (block2.getY() > gz.zx) {
                    break;
                }
                if (block2.getY() >= gz.zy) {
                    if (value == null) {
                        value = i;
                    }
                    if (block2.getY() <= gz.zx) {
                        value2 = i;
                    }
                }
            }
        }
        if (value == null || value2 == null) {
            return null;
        }
        final int bound = value2 - value;
        if (bound <= 0) {
            return null;
        }
        final int j = value + random.nextInt(bound);
        if (j < gz.zy || j > gz.zx) {
            return null;
        }
        return j;
    }
    
    public void iR() {
        sf.a((Listener)this, Main.iV());
    }
    
    @Override
    public void unregister() {
        this.P(false);
        super.unregister();
    }
    
    public gz a(final rd rd, final String s, final eJ ej, final int n, final int n2, final int n3, final double n4, final gA ga) {
        if (!this.zm) {
            return null;
        }
        if (n3 >= n2) {
            ru.dT("Error registering cave_decorator: '" + s + "' min_height must be less than max_height. File: " + rd.oV());
            return null;
        }
        final gz gz = new gz(ej, n, n2, n3, n4, ga);
        this.zu.add((T)gz);
        if (gz.zy < this.zp) {
            this.zp = gz.zy;
        }
        if (gz.zx > this.zq) {
            this.zq = gz.zx;
        }
        if (Main.Aw.cP("debug.cave-decorators.log-loading")) {
            final World world = this.zt.get();
            if (world != null) {
                ru.dT("Registered cave_decorator '" + s + "' in world '" + world.getName() + "'. File: " + rd.oV());
            }
        }
        return gz;
    }
}
