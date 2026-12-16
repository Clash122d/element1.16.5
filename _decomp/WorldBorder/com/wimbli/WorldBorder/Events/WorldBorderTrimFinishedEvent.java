// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder.Events;

import org.bukkit.World;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class WorldBorderTrimFinishedEvent extends Event
{
    private static final HandlerList handlers;
    private final World world;
    private final long totalChunks;
    
    public WorldBorderTrimFinishedEvent(final World world, final long totalChunks) {
        this.world = world;
        this.totalChunks = totalChunks;
    }
    
    public HandlerList getHandlers() {
        return WorldBorderTrimFinishedEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return WorldBorderTrimFinishedEvent.handlers;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public long getTotalChunks() {
        return this.totalChunks;
    }
    
    static {
        handlers = new HandlerList();
    }
}
