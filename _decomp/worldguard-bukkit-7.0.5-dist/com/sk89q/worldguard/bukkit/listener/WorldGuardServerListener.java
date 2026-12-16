// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.BukkitConfigurationManager;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

public class WorldGuardServerListener implements Listener
{
    private final WorldGuardPlugin plugin;
    
    public WorldGuardServerListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        final PluginManager pm = this.plugin.getServer().getPluginManager();
        pm.registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler
    public void onPluginEnable(final PluginEnableEvent event) {
        if (event.getPlugin().getDescription().getName().equalsIgnoreCase("CommandBook")) {
            ((BukkitConfigurationManager)WorldGuard.getInstance().getPlatform().getGlobalStateManager()).updateCommandBookGodMode();
        }
    }
    
    @EventHandler
    public void onPluginDisable(final PluginDisableEvent event) {
        if (event.getPlugin().getDescription().getName().equalsIgnoreCase("CommandBook")) {
            ((BukkitConfigurationManager)WorldGuard.getInstance().getPlatform().getGlobalStateManager()).updateCommandBookGodMode();
        }
    }
}
