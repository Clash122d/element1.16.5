// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat;

import me.realized.duels.util.compat.nbt.NBT;
import org.bukkit.inventory.ItemStack;

public final class Identifiers
{
    private static final transient String DUELS_ITEM_IDENTIFIER = "DuelsKitContent";
    
    private Identifiers() {
    }
    
    public static ItemStack addIdentifier(final ItemStack item) {
        return NBT.setItemString(item, "DuelsKitContent", true);
    }
    
    public static boolean hasIdentifier(final ItemStack item) {
        return NBT.hasItemKey(item, "DuelsKitContent");
    }
    
    public static ItemStack removeIdentifier(final ItemStack item) {
        return NBT.removeItemTag(item, "DuelsKitContent");
    }
}
