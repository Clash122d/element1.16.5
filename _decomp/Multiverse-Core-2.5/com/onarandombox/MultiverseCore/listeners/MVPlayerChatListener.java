// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerChatEvent;
import java.util.logging.Level;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class MVPlayerChatListener extends MVChatListener
{
    public MVPlayerChatListener(final MultiverseCore plugin, final MVPlayerListener playerListener) {
        super(plugin, playerListener);
        plugin.log(Level.FINE, "Registered PlayerChatEvent listener.");
    }
    
    @EventHandler
    public void playerChat(final PlayerChatEvent event) {
        this.playerChat(new NormalChatEvent(event));
    }
}
