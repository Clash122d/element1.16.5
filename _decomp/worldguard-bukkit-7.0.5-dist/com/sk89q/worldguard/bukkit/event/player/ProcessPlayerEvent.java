// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.player;

import com.google.common.base.Preconditions;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class ProcessPlayerEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    
    public ProcessPlayerEvent(final Player player) {
        Preconditions.checkNotNull((Object)player);
        this.player = player;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public HandlerList getHandlers() {
        return ProcessPlayerEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return ProcessPlayerEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
