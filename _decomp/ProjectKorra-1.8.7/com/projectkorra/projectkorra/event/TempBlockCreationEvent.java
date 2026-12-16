// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.event;

import lombok.Generated;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class TempBlockCreationEvent extends Event implements Cancellable
{
    private static final HandlerList HANDLERS;
    private final Block block;
    private final Material newType;
    private boolean cancelled;
    
    public HandlerList getHandlers() {
        return TempBlockCreationEvent.HANDLERS;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public static HandlerList getHandlerList() {
        return TempBlockCreationEvent.HANDLERS;
    }
    
    @Generated
    public TempBlockCreationEvent(final Block block, final Material newType) {
        this.block = block;
        this.newType = newType;
    }
    
    @Generated
    public Block getBlock() {
        return this.block;
    }
    
    @Generated
    public Material getNewType() {
        return this.newType;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
