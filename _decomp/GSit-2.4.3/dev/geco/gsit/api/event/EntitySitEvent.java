// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.api.event;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import dev.geco.gsit.object.GSeat;
import org.bukkit.event.entity.EntityEvent;

public class EntitySitEvent extends EntityEvent
{
    private final GSeat seat;
    private static final HandlerList handlers;
    
    public EntitySitEvent(@NotNull final GSeat seat) {
        super((Entity)seat.getEntity());
        this.seat = seat;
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
    public HandlerList getHandlers() {
        return EntitySitEvent.handlers;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return EntitySitEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
