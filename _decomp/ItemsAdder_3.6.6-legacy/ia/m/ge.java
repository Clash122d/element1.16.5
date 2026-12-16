// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.HeightMap;
import org.bukkit.Chunk;
import java.util.Random;
import java.util.Iterator;
import dev.lone.itemsadder.Main;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import org.bukkit.World;
import org.bukkit.generator.BlockPopulator;

public class gE extends BlockPopulator implements gC
{
    private final boolean zD;
    public final World zE;
    public final List<gF> zF;
    public Map<Integer, List<gF>> zG;
    boolean zm;
    private final int zH;
    private final int zI;
    
    public gE(final World ze) {
        this.zF = new ArrayList<gF>();
        this.zG = new HashMap<Integer, List<gF>>();
        this.zm = true;
        this.zE = ze;
        this.zD = Main.Aw.cP("debug.surface-decorators.log-generation");
        this.zI = ze.getMaxHeight() - 1;
        this.zH = jQ.f(ze);
    }
    
    public void register() {
        this.zE.getPopulators().add(this);
        if (Main.Aw.cP("debug.surface-decorators.log-loading")) {
            ru.dT("Registered " + this.zF.size() + " custom surface_decorator in world: " + this.zE.getName());
        }
    }
    
    public void unregister() {
        this.P(false);
        this.zE.getPopulators().remove(this);
    }
    
    public boolean iQ() {
        return this.zm;
    }
    
    public void P(final boolean zm) {
        this.zm = zm;
    }
    
    public static boolean a(final List<gE> list, final World world) {
        final Iterator<gE> iterator = list.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().zE == world) {
                return true;
            }
        }
        return false;
    }
    
    public gF a(final String s, final eJ ej, final int n, final int n2, final int n3, final double n4) {
        if (!this.zm) {
            return null;
        }
        if (n3 >= n2) {
            ru.dT("Error registering surface_decorator: '" + s + "' min_height must be less than max_height. File: " + ej.gQ().oV());
            return null;
        }
        final gF gf = new gF(ej, n, n2, n3, n4);
        this.zF.add(gf);
        this.zG.computeIfAbsent(ej.uA, p0 -> new ArrayList()).add(gf);
        if (Main.Aw.cP("debug.surface-decorators.log-loading")) {
            ru.dT("Registered surface_decorator: '" + ej.getNamespacedID() + "' in world: " + this.zE.getName());
        }
        return gf;
    }
    
    public void populate(final World world, final Random random, final Chunk chunk) {
        if (!this.zm) {
            return;
        }
        final Iterator<gF> iterator = this.zF.iterator();
        while (iterator.hasNext()) {
            this.a(chunk, random, iterator.next());
        }
    }
    
    private boolean a(final Chunk chunk, final Random random, final gF gf) {
        final double ps = rL.ps();
        if (gf.zz != -1.0 && ps * 100.0 > gf.zz) {
            return false;
        }
        final int nextInt = random.nextInt(15);
        final int nextInt2 = random.nextInt(15);
        final boolean b = false;
        int n = 0;
        int n2 = 0;
        Block block = null;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (int i = 0; i < gf.zw; ++i) {
            while (n == 0 && n2 < 8) {
                ++n2;
                n3 = (y(nextInt + random.nextInt(g(gf.zw / 2, 1)) - gf.zw / 4) & 0xF);
                n5 = (y(nextInt2 + random.nextInt(g(gf.zw / 2, 1)) - gf.zw / 4) & 0xF);
                n4 = jr.a(chunk, n3, n5, HeightMap.MOTION_BLOCKING_NO_LEAVES) + 1;
                if (n4 > gf.zx || n4 < gf.zy) {
                    n = 0;
                }
                else {
                    block = chunk.getBlock(n3, n4, n5);
                    final Block relative = block.getRelative(BlockFace.DOWN);
                    n = (((gf.zC || !jr.aU(relative)) && this.aM(block) && gf.aK(block) && gf.s(relative.getType())) ? 1 : 0);
                }
            }
            if (n != 0) {
                gf.aN(block);
                if (this.zD) {
                    ru.dT("Generated " + gf.zv.getNamespacedID() + " surface decoration at coords: " + chunk.getBlock(n3, n4, n5).getX() + ", " + chunk.getBlock(n3, n4, n5).getY() + ", " + chunk.getBlock(n3, n4, n5).getZ() + " in world " + chunk.getWorld().getName() + " ( /tppos " + chunk.getBlock(n3, n4, n5).getX() + " " + chunk.getBlock(n3, n4, n5).getY() + " " + chunk.getBlock(n3, n4, n5).getZ());
                }
            }
            n2 = 0;
            n = 0;
        }
        return b;
    }
    
    private boolean aM(final Block block) {
        return block.getType().isAir() || jr.jR().x(block.getType());
    }
    
    public static int g(final int n, final int n2) {
        if (n <= 0) {
            return n2;
        }
        return n;
    }
    
    public static int y(final int a) {
        if (a < 0) {
            return 0;
        }
        return Math.min(a, 15);
    }
    
    int z(final int n) {
        if (n > this.zI) {
            return this.zI;
        }
        if (n < this.zH) {
            return this.zH;
        }
        return n;
    }
}
