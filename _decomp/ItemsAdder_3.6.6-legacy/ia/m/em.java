// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import org.bukkit.Material;

public class em
{
    public boolean tn;
    public Material sr;
    public eY to;
    
    public em(final Material sr) {
        this.tn = false;
        this.sr = sr;
    }
    
    public em(final eY to) {
        this.tn = true;
        this.to = to;
    }
    
    public static em aT(final String s) {
        if (!G.k().o(s)) {
            return new em(Material.valueOf(s.toUpperCase()));
        }
        return new em((eY)G.k().a(s, true));
    }
    
    public boolean au(final Block block) {
        if (!this.tn) {
            return block.getType().equals((Object)this.sr);
        }
        if (!eJ.aA(block)) {
            return false;
        }
        final di b = G.k().b(block);
        if (!b.isCustomBlock(block)) {
            return false;
        }
        final eY ey = (eY)G.k().n(b.W(block));
        return ey != null && ey.equals(this.to);
    }
    
    public String gt() {
        if (this.tn) {
            return this.to.uz;
        }
        return this.sr.toString();
    }
}
