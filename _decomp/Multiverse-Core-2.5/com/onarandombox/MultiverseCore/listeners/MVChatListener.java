// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.api.MVWorldManager;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public abstract class MVChatListener implements Listener
{
    private final MultiverseCore plugin;
    private final MVWorldManager worldManager;
    private final MVPlayerListener playerListener;
    
    public MVChatListener(final MultiverseCore plugin, final MVPlayerListener playerListener) {
        this.plugin = plugin;
        this.worldManager = plugin.getMVWorldManager();
        this.playerListener = playerListener;
    }
    
    public void playerChat(final ChatEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (this.plugin.getMVConfig().getPrefixChat()) {
            String world = this.playerListener.getPlayerWorld().get(event.getPlayer().getName());
            if (world == null) {
                world = event.getPlayer().getWorld().getName();
                this.playerListener.getPlayerWorld().put(event.getPlayer().getName(), world);
            }
            String prefix = "";
            if (!this.worldManager.isMVWorld(world)) {
                return;
            }
            final MultiverseWorld mvworld = this.worldManager.getMVWorld(world);
            if (mvworld.isHidden()) {
                return;
            }
            prefix = mvworld.getColoredWorldString();
            final String chat = event.getFormat();
            String prefixChatFormat = this.plugin.getMVConfig().getPrefixChatFormat();
            prefixChatFormat = prefixChatFormat.replace("%world%", prefix).replace("%chat%", chat);
            prefixChatFormat = ChatColor.translateAlternateColorCodes('&', prefixChatFormat);
            event.setFormat(prefixChatFormat);
        }
    }
}
