// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.bauth;

import lombok.Generated;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class MessengersListener implements Listener
{
    private final MessengersService messengersService;
    
    @EventHandler
    void onJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.messengersService.handleJoin(player);
    }
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.messengersService.handleQuit(player);
    }
    
    @Generated
    public MessengersListener(final MessengersService messengersService) {
        this.messengersService = messengersService;
    }
}
