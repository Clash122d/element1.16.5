// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class AsyncChatEvent implements ChatEvent
{
    private final AsyncPlayerChatEvent event;
    
    public AsyncChatEvent(final AsyncPlayerChatEvent event) {
        this.event = event;
    }
    
    @Override
    public boolean isCancelled() {
        return this.event.isCancelled();
    }
    
    @Override
    public String getFormat() {
        return this.event.getFormat();
    }
    
    @Override
    public void setFormat(final String s) {
        this.event.setFormat(s);
    }
    
    @Override
    public Player getPlayer() {
        return this.event.getPlayer();
    }
}
