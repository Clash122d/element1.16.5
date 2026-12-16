// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import java.util.Iterator;
import org.bukkit.Chunk;
import java.util.Random;
import org.bukkit.TreeType;
import dev.lone.itemsadder.Main;
import org.bukkit.World;
import java.util.HashSet;

public class gG extends gx<gH>
{
    @Deprecated
    public static volatile HashSet<Integer> zJ;
    
    public gG(final World world) {
        super(world);
    }
    
    @Deprecated
    public static boolean h(final int n, final int n2) {
        return gG.zJ.contains(i(n, n2));
    }
    
    public void register() {
        this.zk.getPopulators().add(this);
        if (Main.Aw.cP("debug.trees-populators.log-loading")) {
            ru.dT("Registered " + this.zl.size() + " custom tree spawners in world: " + this.zk.getName());
        }
    }
    
    public static void t() {
        gH.zK.clear();
    }
    
    public gH a(final rd rd, final String s, final int n, final int n2, final int n3, final int n4, final double n5, final eJ ej, final eJ ej2, final boolean b, final TreeType treeType) {
        if (!this.zm) {
            return null;
        }
        if (n3 >= n2) {
            ru.dT("Error registering tree_populator: '" + s + "' min_height must be less than max_height. File: " + rd.oV());
            return null;
        }
        final gH gh = new gH(s, n, n2, n3, n4, n5, ej, ej2, treeType);
        this.zl.add((T)gh);
        if (Main.Aw.cP("debug.trees-populators.log-loading")) {
            ru.dT("Registered tree_populator: '" + s + "' in world: " + this.zk.getName());
        }
        return gh;
    }
    
    public void populate(final World world, final Random random, final Chunk chunk) {
        if (!this.zm) {
            return;
        }
        for (final gH gh : this.zl) {
            for (int i = 0; i < gh.zM; ++i) {
                this.a(chunk, random, gh);
            }
        }
    }
    
    private static int i(final int n, final int n2) {
        return n2 ^ n << 16;
    }
    
    private boolean a(final Chunk chunk, final Random random, final gH gh) {
        final double ps = rL.ps();
        if (gh.zz != -1.0 && ps * 100.0 > gh.zz) {
            return false;
        }
        final int nextInt = random.nextInt(15);
        int a = 1;
        if (gh.zy != 0 || gh.zx != 0) {
            a = rL.a(random, gh.zy, gh.zx);
        }
        final int z = this.z(a);
        final int nextInt2 = random.nextInt(15);
        gG.zJ.add(i(chunk.getX(), chunk.getZ()));
        final boolean b = false;
        for (int i = 0; i < gh.zw; ++i) {
            final int n = this.y(nextInt + random.nextInt(this.g(gh.zw / 2, 1)) - gh.zw / 4) & 0xF;
            final int z2 = this.z(z + random.nextInt(this.g(gh.zw / 4, 1)) - gh.zw / 8);
            final int n2 = this.y(nextInt2 + random.nextInt(this.g(gh.zw / 2, 1)) - gh.zw / 4) & 0xF;
            final Block block = chunk.getBlock(n, z2, n2);
            if (gh.aK(block) && gh.aO(block) && R.dt) {
                ru.dT("Generated " + gh.zL + " tree at coords: " + chunk.getBlock(n, z2, n2).getX() + ", " + chunk.getBlock(n, z2, n2).getY() + ", " + chunk.getBlock(n, z2, n2).getZ() + " in world " + chunk.getWorld().getName() + " ( /tppos " + chunk.getBlock(n, z2, n2).getX() + " " + chunk.getBlock(n, z2, n2).getY() + " " + chunk.getBlock(n, z2, n2).getZ());
            }
        }
        gG.zJ.remove(i(chunk.getX(), chunk.getZ()));
        return b;
    }
    
    int g(final int n, final int n2) {
        if (n <= 0) {
            return n2;
        }
        return n;
    }
    
    int y(final int a) {
        if (a < 0) {
            return 0;
        }
        return Math.min(a, 15);
    }
    
    int z(final int n) {
        if (n > this.zo) {
            return this.zo;
        }
        if (n < this.zn) {
            return this.zn;
        }
        return n;
    }
    
    static {
        gG.zJ = new HashSet<Integer>();
    }
}
