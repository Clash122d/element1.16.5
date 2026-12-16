// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import org.bukkit.event.inventory.InventoryOpenEvent;

public interface NotOpenedReason
{
    default InventoryNotCreated notCreated(final NotCreatedReason notCreatedReason) {
        return new InventoryNotCreated(notCreatedReason);
    }
    
    @Deprecated
    default InventoryOpenEventCancelled inventoryOpenEventCancelled() {
        return InventoryOpenEventCancelled.INSTANCE;
    }
    
    default InventoryOpenEventCancelled inventoryOpenEventCancelled(final InventoryOpenEvent event) {
        return new InventoryOpenEventCancelled(event);
    }
    
    default UnknownReason generic() {
        return UnknownReason.INSTANCE;
    }
}
