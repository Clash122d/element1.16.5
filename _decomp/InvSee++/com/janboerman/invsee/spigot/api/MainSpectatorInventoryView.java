// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import org.bukkit.event.inventory.InventoryType;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;

public interface MainSpectatorInventoryView extends SpectatorInventoryView<PlayerInventorySlot>
{
    MainSpectatorInventory getTopInventory();
    
    default InventoryType getType() {
        return InventoryType.CHEST;
    }
}
