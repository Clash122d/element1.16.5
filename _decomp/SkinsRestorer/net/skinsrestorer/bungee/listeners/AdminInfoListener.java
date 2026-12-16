// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee.listeners;

import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.listeners.event.SRServerConnectedEvent;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.event.ServerConnectedEvent;
import net.skinsrestorer.shared.listeners.AdminInfoListenerAdapter;
import net.skinsrestorer.bungee.wrapper.WrapperBungee;
import net.md_5.bungee.api.plugin.Listener;

public class AdminInfoListener implements Listener
{
    private final WrapperBungee wrapper;
    private final AdminInfoListenerAdapter adapter;
    
    @EventHandler(priority = 32)
    public void onServerConnected(final ServerConnectedEvent event) {
        this.adapter.handleConnect(this.wrap(event));
    }
    
    private SRServerConnectedEvent wrap(final ServerConnectedEvent event) {
        return () -> this.wrapper.player(event.getPlayer());
    }
    
    @Inject
    public AdminInfoListener(final WrapperBungee wrapper, final AdminInfoListenerAdapter adapter) {
        this.wrapper = wrapper;
        this.adapter = adapter;
    }
}
