// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;

public interface InventoryViewProvider extends Provider
{
    Inventory getTopInventory(final InventoryView view);
    
    void close(final InventoryView view);
    
    Inventory getBottomInventory(final InventoryView view);
    
    void setItem(final InventoryView view, final int slot, final ItemStack item);
}
