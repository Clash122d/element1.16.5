// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Block;
import org.bukkit.Material;

public abstract class eY extends eL implements eX
{
    public final fk vw;
    String mO;
    String mP;
    
    public eY(final boolean b, final rd rd, final String s, final String s2, final Material material, final fk vw) {
        super(b, rd, s, s2, material);
        this.vw = vw;
    }
    
    public boolean hk() {
        return this.vw != fk.TILE;
    }
    
    @Override
    public boolean aw(final Block block) {
        return this.ax(block);
    }
    
    @Override
    public boolean f(final Block block, final boolean b) {
        return this.g(block, b);
    }
    
    public String en() {
        return this.mO;
    }
    
    public void ax(final String mo) {
        this.mO = mo;
    }
    
    public String eo() {
        return this.mP;
    }
    
    public void ay(final String mp) {
        this.mP = mp;
    }
}
