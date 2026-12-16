// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import java.util.Collection;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.Listener;

final class CloudBukkitListener<C> implements Listener
{
    private final BukkitCommandManager<C> bukkitCommandManager;
    
    CloudBukkitListener(final BukkitCommandManager<C> bukkitCommandManager) {
        this.bukkitCommandManager = bukkitCommandManager;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void onPlayerLogin(final PlayerLoginEvent event) {
        this.bukkitCommandManager.lockIfBrigadierCapable();
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    void onPluginDisable(final PluginDisableEvent event) {
        if (event.getPlugin().equals((Object)this.bukkitCommandManager.owningPlugin())) {
            final Collection<String> rootCommands = this.bukkitCommandManager.rootCommands();
            final BukkitCommandManager<C> bukkitCommandManager = this.bukkitCommandManager;
            Objects.requireNonNull(bukkitCommandManager);
            rootCommands.forEach(bukkitCommandManager::deleteRootCommand);
        }
    }
}
