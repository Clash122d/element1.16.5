// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;

public class eS
{
    NItem un;
    final ItemStack vj;
    Boolean vk;
    Boolean vl;
    Boolean vm;
    
    public eS(final ItemStack vj) {
        this.vj = vj;
        if (this.hf()) {
            this.un = new NItem(vj);
        }
    }
    
    private String bh(final String s) {
        if (this.un.hasKey("itemsadder")) {
            return this.un.getCompound("itemsadder").getString(s);
        }
        return null;
    }
    
    public boolean hd() {
        if (this.un == null) {
            return false;
        }
        if (this.vl == null && this.hf()) {
            this.vl = this.un.hasKey("itemsadder");
        }
        return this.vl;
    }
    
    public boolean he() {
        if (this.un == null) {
            return false;
        }
        if (this.vl != null && !this.vl) {
            return false;
        }
        if (this.vm == null) {
            this.vm = (G.k().n(this.getNamespacedID()) instanceof eJ);
        }
        return this.vm;
    }
    
    public static boolean D(final ItemStack itemStack) {
        return itemStack != null && itemStack.getType() != Material.AIR && NItem.hasNBT(itemStack);
    }
    
    public boolean hf() {
        if (this.vk == null) {
            this.vk = D(this.vj);
        }
        return this.vk;
    }
    
    public boolean E(final ItemStack itemStack) {
        return this.hd() && eL.isCustomItem(itemStack) && eL.r(this.vj).equals(eL.r(itemStack));
    }
    
    public boolean bi(final String anObject) {
        return this.hd() && this.getNamespacedID().equals(anObject);
    }
    
    public String getNamespacedID() {
        return this.bh("namespace") + ":" + this.bh("id");
    }
    
    public String getNamespace() {
        return this.bh("namespace");
    }
    
    public String hg() {
        return this.bh("id");
    }
}
