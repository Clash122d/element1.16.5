// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GStopReason;
import dev.geco.gsit.object.GSeat;
import org.bukkit.event.Cancellable;
import org.bukkit.event.entity.EntityEvent;

public class PreEntityStopSitEvent extends EntityEvent implements Cancellable
{
    private final GSeat seat;
    private final GStopReason reason;
    private boolean cancel;
    private static final HandlerList handlers;
    
    public PreEntityStopSitEvent(@NotNull final GSeat seat, @NotNull final GStopReason reason) {
        super((Entity)seat.getEntity());
        this.cancel = false;
        this.seat = seat;
        this.reason = reason;
    }
    
    public boolean isCancelled() {
        return this.cancel;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancel = cancelled;
    }
    
    @NotNull
    public LivingEntity getEntity() {
        return (LivingEntity)super.getEntity();
    }
    
    @NotNull
    public GSeat getSeat() {
        return this.seat;
    }
    
    @NotNull
    public GStopReason getReason() {
        return this.reason;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return PreEntityStopSitEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return PreEntityStopSitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
