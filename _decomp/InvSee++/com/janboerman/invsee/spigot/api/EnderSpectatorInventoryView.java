// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import org.bukkit.event.inventory.InventoryType;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;

public interface EnderSpectatorInventoryView extends SpectatorInventoryView<EnderChestSlot>
{
    EnderSpectatorInventory getTopInventory();
    
    default InventoryType getType() {
        return InventoryType.CHEST;
    }
}
