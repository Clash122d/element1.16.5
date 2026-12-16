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

public class InventoryTypeHolderImpl implements InventoryTypeHolder
{
    InventoryType type;
    
    public InventoryTypeHolderImpl(final InventoryType type) {
        this.type = InventoryType.CHEST;
        this.type = type;
    }
    
    public InventoryTypeHolderImpl() {
        this.type = InventoryType.CHEST;
    }
    
    @Override
    public int getSize() {
        return this.type.getDefaultSize();
    }
    
    @Override
    public InventoryType getType() {
        return this.type;
    }
    
    @Override
    public Inventory createInventory(final View view, final Component name) {
        return Bukkit.createInventory((InventoryHolder)view, this.getType(), name);
    }
}
