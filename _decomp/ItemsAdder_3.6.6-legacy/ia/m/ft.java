// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;

public class fT extends fN
{
    public ItemStack ya;
    public ItemStack yb;
    
    public fT(final rd rd, final String s, final String s2, final ItemStack ya, final ItemStack yb) {
        super(rd, s, s2, ya);
        this.ya = ya;
        this.yb = yb;
        this.xK = 2;
    }
    
    public ItemStack it() {
        return this.ya;
    }
    
    public ItemStack iu() {
        return this.yb;
    }
    
    public boolean W(final ItemStack itemStack) {
        return this.yb.isSimilar(itemStack);
    }
    
    @Override
    public boolean io() {
        return this.ya != null && this.yb != null;
    }
}
