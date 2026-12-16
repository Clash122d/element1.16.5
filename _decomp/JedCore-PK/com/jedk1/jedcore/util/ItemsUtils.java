// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import lombok.Generated;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public final class ItemsUtils
{
    public static void removeInventoryItems(final Player player, final ItemStack itemRemove, int amount) {
        int iter = 0;
        final Inventory inventory = (Inventory)player.getInventory();
        for (final ItemStack is : inventory.getContents()) {
            if (is != null && is.isSimilar(itemRemove)) {
                final int newAmount = is.getAmount() - amount;
                if (newAmount > 0) {
                    is.setAmount(newAmount);
                    break;
                }
                inventory.setItem(iter, (ItemStack)null);
                amount = -newAmount;
                if (amount == 0) {
                    break;
                }
            }
            ++iter;
        }
    }
    
    @Generated
    private ItemsUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
