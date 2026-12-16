// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import com.janboerman.invsee.spigot.api.event.SpectatorInventoryOfflineCreatedEvent;
import org.bukkit.event.Event;
import com.janboerman.invsee.spigot.api.event.SpectatorInventorySaveEvent;
import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.Server;

public final class EventHelper
{
    private EventHelper() {
    }
    
    public static SpectatorInventorySaveEvent callSpectatorInventorySaveEvent(final Server server, final SpectatorInventory<?> spectatorInventory) {
        final SpectatorInventorySaveEvent event = new SpectatorInventorySaveEvent(spectatorInventory);
        server.getPluginManager().callEvent((Event)event);
        return event;
    }
    
    public static <SI extends SpectatorInventory<?>> SI callSpectatorInventoryOfflineCreatedEvent(final Server server, final SI spectatorInventory) {
        final SpectatorInventoryOfflineCreatedEvent event = new SpectatorInventoryOfflineCreatedEvent(spectatorInventory);
        server.getPluginManager().callEvent((Event)event);
        return spectatorInventory;
    }
}
