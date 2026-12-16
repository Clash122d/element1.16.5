// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.event.Listener;

public final class PlayerConnectionCache implements Listener
{
    private final Map<Player, Object> cache;
    
    public PlayerConnectionCache() {
        this.cache = new HashMap<Player, Object>();
        if (ReflectionUtils.getPlugin() != null) {
            this.registerListener();
        }
    }
    
    public void registerListener() {
        Bukkit.getServer().getPluginManager().registerEvents((Listener)this, ReflectionUtils.getPlugin());
    }
    
    public Object getConnection(final Player player) {
        Object connection = this.cache.get(player);
        if (connection == null) {
            connection = ReflectionUtils.getPlayerConnection(player);
            if (player.isOnline()) {
                this.cache.put(player, connection);
            }
        }
        return connection;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void handlePlayerQuit(final PlayerQuitEvent event) {
        this.cache.remove(event.getPlayer());
    }
}
