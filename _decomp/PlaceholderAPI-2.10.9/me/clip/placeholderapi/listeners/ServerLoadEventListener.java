// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import org.bukkit.event.Listener;

public final class ServerLoadEventListener implements Listener
{
    @NotNull
    private final PlaceholderAPIPlugin plugin;
    
    public ServerLoadEventListener(@NotNull final PlaceholderAPIPlugin plugin) {
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @EventHandler
    public void onServerLoad(@NotNull final ServerLoadEvent event) {
        HandlerList.unregisterAll((Listener)this);
        this.plugin.getLocalExpansionManager().load((CommandSender)Bukkit.getConsoleSender());
    }
}
