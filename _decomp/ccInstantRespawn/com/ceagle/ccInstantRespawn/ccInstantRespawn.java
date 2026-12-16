// 
// Decompiled by Procyon v0.6.0
// 

package com.ceagle.ccInstantRespawn;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Bukkit;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class ccInstantRespawn extends JavaPlugin implements Listener
{
    public void onEnable() {
        this.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this);
    }
    
    public void onDisable() {
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    final void onPlayerDeathEvent(final PlayerDeathEvent event) {
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this, (Runnable)new Runnable() {
            @Override
            public void run() {
                event.getEntity().spigot().respawn();
            }
        }, 4L);
    }
}
