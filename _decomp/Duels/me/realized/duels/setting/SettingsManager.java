// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.setting;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;
import me.realized.duels.DuelsPlugin;
import org.bukkit.event.Listener;
import me.realized.duels.util.Loadable;

public class SettingsManager implements Loadable, Listener
{
    private final DuelsPlugin plugin;
    private final Map<UUID, Settings> cache;
    
    public SettingsManager(final DuelsPlugin plugin) {
        this.cache = new HashMap<UUID, Settings>();
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @Override
    public void handleLoad() {
    }
    
    @Override
    public void handleUnload() {
        this.cache.clear();
    }
    
    public Settings getSafely(final Player player) {
        return this.cache.computeIfAbsent(player.getUniqueId(), result -> new Settings(this.plugin, player));
    }
    
    @EventHandler
    public void on(final PlayerQuitEvent event) {
        this.cache.remove(event.getPlayer().getUniqueId());
    }
}
