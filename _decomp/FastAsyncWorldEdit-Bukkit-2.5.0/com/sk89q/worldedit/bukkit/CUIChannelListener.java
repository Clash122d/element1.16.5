// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import java.nio.charset.StandardCharsets;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class CUIChannelListener implements PluginMessageListener
{
    private final WorldEditPlugin plugin;
    
    public CUIChannelListener(final WorldEditPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void onPluginMessageReceived(final String channel, final Player player, final byte[] message) {
        final LocalSession session = this.plugin.getSession(player);
        final String text = new String(message, StandardCharsets.UTF_8);
        final BukkitPlayer actor = this.plugin.wrapPlayer(player);
        session.handleCUIInitializationMessage(text, actor);
    }
}
