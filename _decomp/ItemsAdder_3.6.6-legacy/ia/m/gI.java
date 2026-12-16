// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import java.util.Iterator;
import org.bukkit.Chunk;
import java.util.Random;
import java.util.ArrayList;
import dev.lone.itemsadder.Main;
import java.util.HashMap;
import org.bukkit.World;
import java.util.List;
import java.util.Map;

public class gI extends gx<gJ> implements gC
{
    public final Map<Integer, List<gJ>> zR;
    
    public gI(final World world) {
        super(world);
        this.zR = new HashMap<Integer, List<gJ>>();
    }
    
    public void register() {
        this.zk.getPopulators().add(this);
        if (Main.Aw.cP("debug.worlds-populators.log-loading")) {
            ru.dT("Registered " + this.zl.size() + " custom block spawners in world: " + this.zk.getName());
        }
    }
    
    public gJ a(final String s, final eJ ej, final int n, final int n2, final int n3, final int n4, final double n5) {
        if (!this.zm) {
            return null;
        }
        if (n3 >= n2) {
            ru.dT("Error registering world_populator: '" + s + "' min_height must be less than max_height. File: " + ej.gQ().oV());
            return null;
        }
        final gJ gj = new gJ(ej, n, n2, n3, n4, n5);
        this.zl.add((T)gj);
        this.zR.computeIfAbsent(gj.zv.uA, p0 -> new ArrayList()).add(gj);
        if (Main.Aw.cP("debug.worlds-populators.log-loading")) {
            ru.dT("Registered world_populator: '" + ej.getNamespacedID() + "' in world: " + this.zk.getName());
        }
        return gj;
    }
    
    public void populate(final World world, final Random random, final Chunk chunk) {
        if (!this.zm) {
            return;
        }
        for (final gJ gj : this.zl) {
            if (gj.zz != -1.0 && random.nextDouble() * 100.0 > gj.zz) {
                continue;
            }
            this.a(random, gj, chunk);
        }
    }
    
    private void a(final Random random, final gJ gj, final Chunk chunk) {
        for (int i = 0; i < gj.zS; ++i) {
            this.a(chunk, random, gj);
        }
    }
    
    private void a(final Chunk chunk, final Random random, final gJ gj) {
        final int nextInt = random.nextInt(16);
        final int a = this.A(rL.a(random, gj.zy, gj.zx));
        final int nextInt2 = random.nextInt(16);
        for (int i = 0; i < gj.zw; ++i) {
            this.a(chunk.getBlock(nextInt + random.nextInt(Math.max(gj.zw / 2, 2)) - gj.zw / 4 & 0xF, this.A(a + random.nextInt(Math.max(gj.zw / 4, 2)) - gj.zw / 8), nextInt2 + random.nextInt(Math.max(gj.zw / 2, 2)) - gj.zw / 4 & 0xF), chunk, gj);
        }
    }
    
    private void a(final Block block, final Chunk chunk, final gJ gj) {
        if (gj.aP(block) && gj.aK(block)) {
            gj.aN(block);
            if (R.ds) {
                ru.dT("Generated " + gj.zv.getNamespacedID() + " customBlock at coords: " + block.getX() + ", " + block.getY() + ", " + block.getZ() + " in world " + chunk.getWorld().getName() + " ( /tppos " + block.getX() + " " + block.getY() + " " + block.getZ());
            }
        }
    }
    
    int A(final int n) {
        if (n > this.zo) {
            return this.zo;
        }
        if (n < this.zn) {
            return this.zn;
        }
        return n;
    }
}
