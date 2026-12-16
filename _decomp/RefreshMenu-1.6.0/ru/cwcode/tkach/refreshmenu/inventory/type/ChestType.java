// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.type;

import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.event.inventory.InventoryType;

public class ChestType implements InventoryTypeHolder
{
    int size;
    
    public ChestType(final int size) {
        this.size = 27;
        this.setSize(size);
    }
    
    public ChestType() {
        this.size = 27;
    }
    
    public static int getNearest(final int size) {
        if (size <= 0) {
            return 0;
        }
        return Math.min(54, ((size - 1) / 9 + 1) * 9);
    }
    
    @Override
    public int getSize() {
        return this.size;
    }
    
    @Override
    public InventoryType getType() {
        return InventoryType.CHEST;
    }
    
    @Override
    public Inventory createInventory(final View view, final Component name) {
        return Bukkit.createInventory((InventoryHolder)view, this.getSize(), name);
    }
    
    public int setSize(final int size) {
        this.size = getNearest(size);
        return size;
    }
}
