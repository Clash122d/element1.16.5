// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class MenuInventoryHolder implements InventoryHolder
{
    private final InventoryPageImpl page;
    
    public MenuInventoryHolder(final InventoryPageImpl page) {
        this.page = page;
    }
    
    public Inventory getInventory() {
        return this.page.getInventory();
    }
    
    public InventoryPageImpl getPage() {
        return this.page;
    }
}
