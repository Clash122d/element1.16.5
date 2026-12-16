// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.inventory;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;

public final class InventoryBuilder
{
    private final Inventory inventory;
    
    private InventoryBuilder(final String title, final int size) {
        this.inventory = Bukkit.createInventory((InventoryHolder)null, size, title);
    }
    
    public static InventoryBuilder of(final String title, final int size) {
        return new InventoryBuilder(title, size);
    }
    
    public InventoryBuilder set(final int slot, final ItemStack item) {
        this.inventory.setItem(slot, item);
        return this;
    }
    
    public InventoryBuilder fillRange(final int from, final int to, final ItemStack item) {
        Slots.run(from, to, slot -> this.inventory.setItem((int)slot, item));
        return this;
    }
    
    public Inventory build() {
        return this.inventory;
    }
}
