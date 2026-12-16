// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import java.util.logging.Level;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class MVAsyncPlayerChatListener extends MVChatListener
{
    public MVAsyncPlayerChatListener(final MultiverseCore plugin, final MVPlayerListener playerListener) {
        super(plugin, playerListener);
        plugin.log(Level.FINE, "Created AsyncPlayerChatEvent listener.");
    }
    
    @EventHandler
    public void playerChat(final AsyncPlayerChatEvent event) {
        this.playerChat(new AsyncChatEvent(event));
    }
}
