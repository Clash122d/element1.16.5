// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Location;
import org.bukkit.block.data.BlockData;
import org.bukkit.Bukkit;
import org.bukkit.block.data.type.Fire;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.Material;

public class eU extends eY
{
    public fj vr;
    
    public eU(final boolean b, final rd rd, final String s, final String s2, final Material material, final int n) {
        super(b, rd, s, s2, material, fk.FIRE);
        this.vr = new fj(n);
    }
    
    @Override
    public boolean g(final Block block, final boolean b) {
        if (!block.getRelative(BlockFace.DOWN).getType().isSolid()) {
            return false;
        }
        final Fire fire = (Fire)Bukkit.createBlockData(Material.FIRE);
        fire.setAge(this.vr.wB);
        final di b2 = G.k().b(block);
        b2.e(block, this.getNamespacedID());
        b2.b(block, 0);
        block.setBlockData((BlockData)fire, b);
        return true;
    }
    
    @Override
    public boolean ax(final Block block) {
        return this.g(block, false);
    }
    
    @Override
    public boolean x(final Location location) {
        return this.ax(location.getBlock());
    }
    
    @Override
    public boolean av(final Block block) {
        return this.ax(block);
    }
    
    @Override
    public boolean aw(final Block block) {
        return this.ax(block);
    }
    
    @Override
    public boolean f(final Block block, final boolean b) {
        return this.g(block, b);
    }
    
    public static int getAge(final Block block) {
        final di b = G.k().b(block);
        if (b.P(block)) {
            final Integer ac = b.ac(block);
            if (ac != null) {
                return ac;
            }
        }
        return 0;
    }
    
    public static void setAge(final Block block, final int n) {
        G.k().b(block).b(block, n);
    }
}
