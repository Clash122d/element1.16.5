// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.block.Biome;
import java.util.HashSet;

public abstract class gD
{
    public final eJ zv;
    public final int zw;
    public final int zx;
    public final int zy;
    public final double zz;
    public final HashSet<Biome> zA;
    public final HashSet<Material> zB;
    public boolean zC;
    
    protected gD(final eJ zv, final int zw, final int zx, final int zy, final double zz) {
        this.zv = zv;
        this.zw = zw;
        this.zx = zx;
        this.zy = zy;
        this.zz = zz;
        this.zA = new HashSet<Biome>();
        this.zB = new HashSet<Material>();
    }
    
    public void a(final Biome e) {
        this.zA.add(e);
    }
    
    public void t(final Material e) {
        this.zB.add(e);
        if (e == Material.WATER || e == Material.LAVA) {
            this.zC = true;
        }
    }
    
    public boolean s(final Material o) {
        return this.zB.size() == 0 || this.zB.contains(o);
    }
    
    public boolean aK(final Block block) {
        if (this.zA.size() == 0) {
            return true;
        }
        try {
            return this.zA.contains(block.getBiome());
        }
        catch (final NullPointerException ex) {
            return false;
        }
    }
    
    public void aN(final Block block) {
        this.zv.a(null, block, true, false, false, false);
    }
}
