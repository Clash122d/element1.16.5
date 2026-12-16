// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event.platform;

import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.event.Cancellable;
import com.sk89q.worldedit.event.Event;

public class BlockInteractEvent extends Event implements Cancellable
{
    private final Actor cause;
    private final Location location;
    private final Interaction type;
    private final Direction face;
    private boolean cancelled;
    
    @Deprecated
    public BlockInteractEvent(final Actor cause, final Location location, final Interaction type) {
        this(cause, location, null, type);
    }
    
    public BlockInteractEvent(final Actor cause, final Location location, @Nullable final Direction face, final Interaction type) {
        Preconditions.checkNotNull((Object)cause);
        Preconditions.checkNotNull((Object)location);
        Preconditions.checkNotNull((Object)type);
        this.cause = cause;
        this.location = location;
        this.face = face;
        this.type = type;
    }
    
    public Actor getCause() {
        return this.cause;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    @Nullable
    public Direction getFace() {
        return this.face;
    }
    
    public Interaction getType() {
        return this.type;
    }
    
    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
