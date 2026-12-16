// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.CraftingInventory;
import org.bukkit.inventory.ItemStack;

class nI
{
    public int ML;
    public int MM;
    public ItemStack[] MN;
    public boolean MO;
    public boolean MP;
    
    public nI(final ItemStack[] array) {
        System.arraycopy(array, 0, this.MN = new ItemStack[array.length], 0, array.length);
    }
    
    private nI() {
    }
    
    public static nI le() {
        final nI ni = new nI();
        ni.MO = true;
        return ni;
    }
    
    public void c(final CraftingInventory craftingInventory) {
        craftingInventory.setMatrix(this.MN);
    }
    
    public boolean j(final int n, final int n2) {
        return n < this.MN.length && (this.MN[n] == null || this.MN[n].getAmount() + 1 <= n2);
    }
    
    public boolean lf() {
        return this.MN != null;
    }
}
