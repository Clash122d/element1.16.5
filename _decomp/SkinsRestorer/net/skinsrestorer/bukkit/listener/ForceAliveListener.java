// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.listener;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.event.Listener;

public class ForceAliveListener implements Listener
{
    private final Object object;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void handle(final ServerLoadEvent event) {
    }
    
    public ForceAliveListener(final Object object) {
        this.object = object;
    }
}
