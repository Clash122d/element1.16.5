// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event.extent;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.TracingExtent;
import java.util.List;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.event.Cancellable;
import com.sk89q.worldedit.event.Event;

public class EditSessionEvent extends Event implements Cancellable
{
    private final World world;
    private final Actor actor;
    private final int maxBlocks;
    private final EditSession.Stage stage;
    private final List<TracingExtent> tracingExtents;
    private Extent extent;
    private boolean tracing;
    private boolean cancelled;
    
    public EditSessionEvent(@Nullable final World world, final Actor actor, final int maxBlocks, final EditSession.Stage stage) {
        this.tracingExtents = new ArrayList<TracingExtent>();
        this.world = world;
        this.actor = actor;
        this.maxBlocks = maxBlocks;
        this.stage = stage;
    }
    
    @Nullable
    public Actor getActor() {
        return this.actor;
    }
    
    @Nullable
    public World getWorld() {
        return this.world;
    }
    
    public int getMaxBlocks() {
        return this.maxBlocks;
    }
    
    public Extent getExtent() {
        return this.extent;
    }
    
    public EditSession.Stage getStage() {
        return this.stage;
    }
    
    public void setExtent(Extent extent) {
        Preconditions.checkNotNull((Object)extent);
        if (this.tracing && extent != this.extent) {
            final TracingExtent tracingExtent = (TracingExtent)(extent = new TracingExtent(extent));
            this.tracingExtents.add(tracingExtent);
        }
        this.extent = extent;
    }
    
    public void setTracing(final boolean tracing) {
        this.tracing = tracing;
    }
    
    public List<TracingExtent> getTracingExtents() {
        return this.tracingExtents;
    }
    
    public EditSessionEvent clone(final EditSession.Stage stage) {
        return new EditSessionEvent(this.world, this.actor, this.maxBlocks, stage);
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
