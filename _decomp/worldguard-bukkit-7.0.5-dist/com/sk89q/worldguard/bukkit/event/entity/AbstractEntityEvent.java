// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.entity;

import com.google.common.base.Predicate;
import org.bukkit.World;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.bukkit.cause.Cause;
import org.bukkit.event.Event;
import javax.annotation.Nullable;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import com.sk89q.worldguard.bukkit.event.DelegateEvent;

abstract class AbstractEntityEvent extends DelegateEvent
{
    private final Location target;
    @Nullable
    private final Entity entity;
    
    protected AbstractEntityEvent(@Nullable final Event originalEvent, final Cause cause, final Entity entity) {
        super(originalEvent, cause);
        Preconditions.checkNotNull((Object)entity);
        this.target = entity.getLocation();
        this.entity = entity;
    }
    
    protected AbstractEntityEvent(@Nullable final Event originalEvent, final Cause cause, final Location target) {
        super(originalEvent, cause);
        Preconditions.checkNotNull((Object)target);
        this.target = target;
        this.entity = null;
    }
    
    public World getWorld() {
        return this.target.getWorld();
    }
    
    public Location getTarget() {
        return this.target;
    }
    
    @Nullable
    public Entity getEntity() {
        return this.entity;
    }
    
    public boolean filter(final Predicate<Location> predicate, final boolean cancelEventOnFalse) {
        if (!this.isCancelled() && !predicate.apply((Object)this.getTarget())) {
            this.setCancelled(true);
        }
        return this.isCancelled();
    }
}
