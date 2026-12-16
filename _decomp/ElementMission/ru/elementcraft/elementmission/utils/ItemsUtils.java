// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.utils;

import lombok.Generated;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public final class ItemsUtils
{
    public static void removeInventoryItems(final Player player, final ItemStack second, int amount, final boolean ignoreMeta) {
        int iter = 0;
        for (final ItemStack is : player.getInventory().getStorageContents()) {
            if (isSimilar(is, second, ignoreMeta)) {
                final int newAmount = is.getAmount() - amount;
                if (newAmount > 0) {
                    is.setAmount(newAmount);
                    break;
                }
                player.getInventory().setItem(iter, (ItemStack)null);
                amount = -newAmount;
                if (amount == 0) {
                    break;
                }
            }
            ++iter;
        }
    }
    
    public static int getItemsAmount(final Player player, final ItemStack second, final boolean ignoreMeta) {
        final Inventory inv = (Inventory)player.getInventory();
        int tmp = 0;
        for (final ItemStack i : inv.getStorageContents()) {
            if (i != null && isSimilar(i, second, ignoreMeta)) {
                tmp += i.getAmount();
            }
        }
        return tmp;
    }
    
    public static boolean isSimilar(final ItemStack first, final ItemStack second, final boolean ignoreMeta) {
        if (first == null || second == null) {
            return false;
        }
        if (first == second) {
            return true;
        }
        if (ignoreMeta) {
            return first.getType().getId() == second.getType().getId() && first.getDurability() == second.getDurability();
        }
        return first.getType().getId() == second.getType().getId() && first.getDurability() == second.getDurability() && first.hasItemMeta() == second.hasItemMeta() && (!first.hasItemMeta() || Bukkit.getItemFactory().equals(first.getItemMeta(), second.getItemMeta()));
    }
    
    @Generated
    private ItemsUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
