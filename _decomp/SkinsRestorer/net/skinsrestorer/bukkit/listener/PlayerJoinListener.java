// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.listener;

import net.skinsrestorer.shadow.javax.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerEvent;
import net.skinsrestorer.shared.config.ServerConfig;
import org.bukkit.event.player.PlayerJoinEvent;
import net.skinsrestorer.bukkit.utils.EventWrapper;
import net.skinsrestorer.shared.listeners.LoginProfileListenerAdapter;
import net.skinsrestorer.shadow.configme.SettingsManager;
import org.bukkit.event.Listener;

public class PlayerJoinListener implements Listener
{
    private static boolean resourcePack;
    private final SettingsManager settings;
    private final LoginProfileListenerAdapter<Void> adapter;
    private final EventWrapper eventWrapper;
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        if (PlayerJoinListener.resourcePack && this.settings.getProperty(ServerConfig.RESOURCE_PACK_FIX)) {
            return;
        }
        this.adapter.handleLogin(this.eventWrapper.wrap((PlayerEvent)event));
    }
    
    @Inject
    public PlayerJoinListener(final SettingsManager settings, final LoginProfileListenerAdapter<Void> adapter, final EventWrapper eventWrapper) {
        this.settings = settings;
        this.adapter = adapter;
        this.eventWrapper = eventWrapper;
    }
    
    public static void setResourcePack(final boolean resourcePack) {
        PlayerJoinListener.resourcePack = resourcePack;
    }
}
