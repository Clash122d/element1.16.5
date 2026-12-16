// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.debug;

import org.bukkit.event.EventHandler;
import com.loohp.imageframe.ImageFrame;
import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class Debug implements Listener
{
    @EventHandler
    public void onJoinPluginActive(final PlayerJoinEvent event) {
        if (event.getPlayer().getName().equals("LOOHP") || event.getPlayer().getName().equals("AppLEshakE")) {
            event.getPlayer().sendMessage(ChatColor.DARK_AQUA + "ImageFrame " + ImageFrame.plugin.getDescription().getVersion() + " is running!");
        }
    }
}
