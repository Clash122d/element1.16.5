// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class BendingPlayerCreationEvent extends Event
{
    private static final HandlerList handlers;
    private final BendingPlayer bPlayer;
    
    public BendingPlayerCreationEvent(final BendingPlayer bPlayer) {
        this.bPlayer = bPlayer;
    }
    
    public static HandlerList getHandlerList() {
        return BendingPlayerCreationEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return BendingPlayerCreationEvent.handlers;
    }
    
    public BendingPlayer getBendingPlayer() {
        return this.bPlayer;
    }
    
    static {
        handlers = new HandlerList();
    }
}
