// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Material;
import org.bukkit.block.Block;

public class bJ extends bS
{
    public static final String nc = "liquid_bucket";
    fo nd;
    
    public bJ(final eL el, final fo nd) {
        super(el);
        this.nd = nd;
    }
    
    public fo er() {
        return this.nd;
    }
    
    public static boolean e(final Block block) {
        return a(block.getType());
    }
    
    public static boolean a(final Material material) {
        return material == Material.WATER;
    }
}
