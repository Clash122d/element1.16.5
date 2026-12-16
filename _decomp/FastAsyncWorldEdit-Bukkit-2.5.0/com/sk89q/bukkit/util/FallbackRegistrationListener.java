// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.bukkit.util;

import org.bukkit.event.EventHandler;
import org.bukkit.command.CommandSender;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.command.CommandMap;
import org.bukkit.event.Listener;

public class FallbackRegistrationListener implements Listener
{
    private final CommandMap commandRegistration;
    
    public FallbackRegistrationListener(final CommandMap commandRegistration) {
        this.commandRegistration = commandRegistration;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        if (this.commandRegistration.dispatch((CommandSender)event.getPlayer(), event.getMessage().substring(1))) {
            event.setCancelled(true);
        }
    }
}
