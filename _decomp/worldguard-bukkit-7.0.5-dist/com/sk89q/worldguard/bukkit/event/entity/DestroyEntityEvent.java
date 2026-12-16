// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.entity;

import org.bukkit.World;
import org.bukkit.Location;
import com.google.common.base.Predicate;
import javax.annotation.Nonnull;
import com.google.common.base.Preconditions;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.bukkit.cause.Cause;
import javax.annotation.Nullable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class DestroyEntityEvent extends AbstractEntityEvent
{
    private static final HandlerList handlers;
    
    public DestroyEntityEvent(@Nullable final Event originalEvent, final Cause cause, final Entity target) {
        super(originalEvent, cause, (Entity)Preconditions.checkNotNull((Object)target));
    }
    
    @Nonnull
    @Override
    public Entity getEntity() {
        return super.getEntity();
    }
    
    public HandlerList getHandlers() {
        return DestroyEntityEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return DestroyEntityEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
