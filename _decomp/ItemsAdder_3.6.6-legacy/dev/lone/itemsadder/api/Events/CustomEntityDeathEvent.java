// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Events;

import org.bukkit.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.bukkit.event.HandlerList;
import ia.m.ag;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.Nullable;
import ia.m.dc;
import org.bukkit.event.Event;

public class CustomEntityDeathEvent extends Event
{
    @Deprecated
    @Nullable
    protected dc internal;
    protected final Entity entity;
    @Nullable
    private ag renderer;
    private static final HandlerList HANDLERS_LIST;
    
    @Deprecated
    public CustomEntityDeathEvent(final Entity entity, @Nullable final dc internal) {
        this.internal = internal;
        this.entity = entity;
    }
    
    public CustomEntityDeathEvent(final Entity entity, @Nullable final ag renderer) {
        this.entity = entity;
        this.renderer = renderer;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return CustomEntityDeathEvent.HANDLERS_LIST;
    }
    
    @NotNull
    public static HandlerList getHandlerList() {
        return CustomEntityDeathEvent.HANDLERS_LIST;
    }
    
    public String getNamespacedID() {
        if (this.internal != null) {
            return this.internal.qS.nY.getNamespacedID();
        }
        if (this.renderer != null) {
            return this.renderer.aP();
        }
        return null;
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    @Nullable
    public Entity getKiller() {
        if (this.entity instanceof LivingEntity) {
            return (Entity)((LivingEntity)this.entity).getKiller();
        }
        return null;
    }
    
    static {
        HANDLERS_LIST = new HandlerList();
    }
}
