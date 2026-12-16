// 
// Decompiled by Procyon v0.6.0
// 

package com.mac.lht;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

class Toggle implements Listener
{
    public Toggle(final Main plugin) {
        plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    @EventHandler
    public void HandSwap(final PlayerSwapHandItemsEvent handSwap) {
        final Player player = handSwap.getPlayer();
        if (player.isSneaking()) {
            player.performCommand("bending toggle");
        }
    }
}
