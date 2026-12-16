// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility.inventory;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class ZInventoryHolder implements InventoryHolder
{
    private final ZInventory zInventory;
    
    public ZInventoryHolder(final ZInventory zInventory) {
        this.zInventory = zInventory;
    }
    
    public ZInventory getzInventory() {
        return this.zInventory;
    }
    
    public Inventory getInventory() {
        return this.zInventory.getInventory();
    }
}
