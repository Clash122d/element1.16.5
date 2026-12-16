// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.entity.EntityEvent;

public class PreEntitySitEvent extends EntityEvent implements Cancellable
{
    private final Block block;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PreEntitySitEvent(@NotNull final LivingEntity entity, @NotNull final Block block) {
        super((Entity)entity);
        this.cancel = false;
        this.block = block;
    }
    
    @NotNull
    public LivingEntity getEntity() {
        return (LivingEntity)super.getEntity();
    }
    
    @NotNull
    public Block getBlock() {
        return this.block;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PreEntitySitEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PreEntitySitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
