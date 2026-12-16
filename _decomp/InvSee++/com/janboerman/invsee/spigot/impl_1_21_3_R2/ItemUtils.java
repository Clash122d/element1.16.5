// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_3_R2;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;

final class ItemUtils
{
    private ItemUtils() {
    }
    
    static int getMaxStackSize(final ItemStack stack) {
        final ItemMeta meta;
        if (stack.hasItemMeta() && (meta = stack.getItemMeta()) != null && meta.hasMaxStackSize()) {
            return meta.getMaxStackSize();
        }
        return stack.getMaxStackSize();
    }
    
    static boolean isEmpty(final ItemStack stack) {
        return stack == null || stack.getType().isAir() || stack.getAmount() <= 0;
    }
}
