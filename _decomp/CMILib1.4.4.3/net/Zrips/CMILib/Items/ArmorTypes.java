// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import org.bukkit.inventory.ItemStack;

public enum ArmorTypes
{
    HELMET(5), 
    CHESTPLATE(6), 
    LEGGINGS(7), 
    BOOTS(8), 
    ELYTRA(6), 
    SHIELD(9);
    
    private final int slot;
    
    private ArmorTypes(final int slot) {
        this.slot = slot;
    }
    
    public static final ArmorTypes matchType(final ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        final CMIMaterial cmat = CMIMaterial.get(itemStack);
        if (cmat.isHelmet() || cmat.isSkull()) {
            return ArmorTypes.HELMET;
        }
        if (cmat.isChestplate()) {
            return ArmorTypes.CHESTPLATE;
        }
        if (cmat.isLeggings()) {
            return ArmorTypes.LEGGINGS;
        }
        if (cmat.isBoots()) {
            return ArmorTypes.BOOTS;
        }
        if (cmat.isShield()) {
            return ArmorTypes.SHIELD;
        }
        switch (cmat) {
            case ELYTRA: {
                return ArmorTypes.ELYTRA;
            }
            default: {
                return null;
            }
        }
    }
    
    public int getSlot() {
        return this.slot;
    }
}
