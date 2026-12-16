// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.protection.events.flags;

import org.bukkit.event.HandlerList;
import com.sk89q.worldguard.protection.flags.FlagContext;
import org.bukkit.event.Event;

public class FlagContextCreateEvent extends Event
{
    private FlagContext.FlagContextBuilder builder;
    private static final HandlerList handlers;
    
    public FlagContextCreateEvent(final FlagContext.FlagContextBuilder builder) {
        this.builder = builder;
    }
    
    public boolean addObject(final String key, final Object value) {
        return this.builder.tryAddToMap(key, value);
    }
    
    public HandlerList getHandlers() {
        return FlagContextCreateEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return FlagContextCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
