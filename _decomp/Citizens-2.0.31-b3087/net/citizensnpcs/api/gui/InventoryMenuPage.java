// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public abstract class InventoryMenuPage implements Runnable
{
    public Inventory createInventory(final String title) {
        return null;
    }
    
    public abstract void initialise(final MenuContext p0);
    
    public void onClick(final InventoryMenuSlot slot, final InventoryClickEvent event) {
    }
    
    public void onClose(final HumanEntity player) {
    }
    
    @Override
    public void run() {
    }
}
