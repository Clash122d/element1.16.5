// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.utils;

import lombok.Generated;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import java.util.function.Predicate;
import org.bukkit.entity.Player;

public final class ItemUtils
{
    public static void removeInventoryItems(final Player player, final Predicate<ItemStack> predicate, int amount) {
        int iter = 0;
        final Inventory inventory = (Inventory)player.getInventory();
        for (final ItemStack is : inventory.getContents()) {
            if (is != null && predicate.test(is)) {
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
    
    public static int findFreeSpace(final Player player) {
        int freeSpace = 0;
        for (final ItemStack itemStack : player.getInventory().getStorageContents()) {
            if (itemStack == null) {
                ++freeSpace;
            }
        }
        return freeSpace;
    }
    
    @Generated
    private ItemUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
