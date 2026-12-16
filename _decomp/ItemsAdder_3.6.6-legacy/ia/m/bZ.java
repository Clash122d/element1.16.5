// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import org.bukkit.Material;
import java.util.HashSet;

public class bz extends bS
{
    public static final String mE = "fuel";
    public short mF;
    public HashSet<Material> mG;
    
    public bz(final eL el, final short mf) {
        super(el);
        this.mF = mf;
        this.mG = new HashSet<Material>();
    }
    
    public boolean d(final Block block) {
        return this.mG.isEmpty() || this.mG.contains(block.getType());
    }
}
