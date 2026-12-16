// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.listener;

import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.listeners.event.SRServerConnectedEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import net.skinsrestorer.shared.listeners.AdminInfoListenerAdapter;
import net.skinsrestorer.bukkit.wrapper.WrapperBukkit;
import org.bukkit.event.Listener;

public class AdminInfoListener implements Listener
{
    private final WrapperBukkit wrapper;
    private final AdminInfoListenerAdapter adapter;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoin(final PlayerJoinEvent event) {
        this.adapter.handleConnect(this.wrap(event));
    }
    
    private SRServerConnectedEvent wrap(final PlayerJoinEvent event) {
        return () -> this.wrapper.player(event.getPlayer());
    }
    
    @Inject
    public AdminInfoListener(final WrapperBukkit wrapper, final AdminInfoListenerAdapter adapter) {
        this.wrapper = wrapper;
        this.adapter = adapter;
    }
}
