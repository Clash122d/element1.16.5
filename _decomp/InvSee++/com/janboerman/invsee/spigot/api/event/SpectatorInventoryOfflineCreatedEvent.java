// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.event;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class SpectatorInventoryOfflineCreatedEvent extends Event
{
    private static final HandlerList handlers;
    private final SpectatorInventory<?> spectatorInventory;
    
    public SpectatorInventoryOfflineCreatedEvent(final SpectatorInventory<?> spectatorInventory) {
        this.spectatorInventory = spectatorInventory;
    }
    
    public static HandlerList getHandlerList() {
        return SpectatorInventoryOfflineCreatedEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return SpectatorInventoryOfflineCreatedEvent.handlers;
    }
    
    public SpectatorInventory<?> getInventory() {
        return this.spectatorInventory;
    }
    
    static {
        handlers = new HandlerList();
    }
}
