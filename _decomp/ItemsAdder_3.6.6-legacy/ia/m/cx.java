// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantRecipe;

public class cX extends MerchantRecipe
{
    public String qD;
    private boolean qE;
    
    public cX(final ItemStack itemStack, final int n) {
        super(itemStack, n);
    }
    
    public cX(final ItemStack itemStack, final int n, final int n2, final boolean b) {
        super(itemStack, n, n2, b);
    }
    
    public cX(final ItemStack itemStack, final int n, final int n2, final boolean b, final int n3, final float n4) {
        super(itemStack, n, n2, b, n3, n4);
    }
    
    public cX(final ItemStack itemStack, final int n, final int n2, final boolean b, final int n3, final float n4, final boolean b2) {
        super(itemStack, n, n2, b, n3, n4, b2);
    }
    
    public boolean fw() {
        return this.qE;
    }
    
    public void B(final boolean qe) {
        this.qE = qe;
    }
}
