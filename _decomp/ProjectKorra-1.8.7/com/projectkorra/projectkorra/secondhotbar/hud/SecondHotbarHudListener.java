// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.secondhotbar.hud;

import dev.lone.itemsadder.api.Events.ItemsAdderLoadDataEvent;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class SecondHotbarHudListener implements Listener
{
    private final SecondHotbarHudService secondHotbarHudService;
    
    public SecondHotbarHudListener(final SecondHotbarHudService secondHotbarHudService) {
        this.secondHotbarHudService = secondHotbarHudService;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void onPlayerJoin(final PlayerJoinEvent event) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        final Player player = event.getPlayer();
        this.secondHotbarHudService.onJoin(player);
    }
    
    @EventHandler
    void onPlayerQuit(final PlayerQuitEvent event) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        final Player player = event.getPlayer();
        this.secondHotbarHudService.onQuit(player);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void onResourcePackStatus(final PlayerResourcePackStatusEvent event) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        final Player player = event.getPlayer();
        final PlayerResourcePackStatusEvent.Status status = event.getStatus();
        this.secondHotbarHudService.onResourcePackStatus(player, status);
    }
    
    @EventHandler
    void onItemsAdderLoaded(final ItemsAdderLoadDataEvent event) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        this.secondHotbarHudService.onItemsAdderLoaded();
    }
}
