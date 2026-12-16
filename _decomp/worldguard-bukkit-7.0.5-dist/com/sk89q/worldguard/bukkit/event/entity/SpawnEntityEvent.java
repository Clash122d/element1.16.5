// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.entity;

import org.bukkit.World;
import com.google.common.base.Predicate;
import org.bukkit.Location;
import com.google.common.base.Preconditions;
import org.bukkit.entity.Entity;
import com.sk89q.worldguard.bukkit.cause.Cause;
import javax.annotation.Nullable;
import org.bukkit.event.Event;
import org.bukkit.entity.EntityType;
import org.bukkit.event.HandlerList;

public class SpawnEntityEvent extends AbstractEntityEvent
{
    private static final HandlerList handlers;
    private final EntityType effectiveType;
    
    public SpawnEntityEvent(@Nullable final Event originalEvent, final Cause cause, final Entity target) {
        super(originalEvent, cause, (Entity)Preconditions.checkNotNull((Object)target));
        this.effectiveType = target.getType();
    }
    
    public SpawnEntityEvent(@Nullable final Event originalEvent, final Cause cause, final Location location, final EntityType type) {
        super(originalEvent, cause, location);
        Preconditions.checkNotNull((Object)type);
        this.effectiveType = type;
    }
    
    public EntityType getEffectiveType() {
        return this.effectiveType;
    }
    
    public HandlerList getHandlers() {
        return SpawnEntityEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return SpawnEntityEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
