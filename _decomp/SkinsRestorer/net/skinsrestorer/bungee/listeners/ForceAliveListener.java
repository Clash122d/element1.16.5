// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee.listeners;

import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.event.ProxyReloadEvent;
import net.md_5.bungee.api.plugin.Listener;

public class ForceAliveListener implements Listener
{
    private final Object object;
    
    @EventHandler(priority = 64)
    public void handle(final ProxyReloadEvent event) {
    }
    
    public ForceAliveListener(final Object object) {
        this.object = object;
    }
}
