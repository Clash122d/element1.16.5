// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.event;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class SpectatorInventorySaveEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancel;
    private final SpectatorInventory<?> spectatorInventory;
    
    public SpectatorInventorySaveEvent(final SpectatorInventory<?> spectatorInventory) {
        this.spectatorInventory = spectatorInventory;
    }
    
    public static HandlerList getHandlerList() {
        return SpectatorInventorySaveEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return SpectatorInventorySaveEvent.handlers;
    }
    
    public SpectatorInventory<?> getInventory() {
        return this.spectatorInventory;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }
    
    static {
        handlers = new HandlerList();
    }
}
