// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.placeholder;

public enum PlaceholderGroup
{
    INACCESSIBLE, 
    ARMOUR, 
    OFFHAND, 
    CURSOR, 
    CRAFTING, 
    ANVIL, 
    MERCHANT, 
    CARTOGRAPHY, 
    ENCHANTING, 
    GRINDSTONE, 
    LOOM, 
    SMITHING, 
    STONECUTTER;
    
    public boolean isPersonal() {
        switch (this.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
}
