// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.visitor;

import com.google.common.collect.ImmutableList;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.operation.RunContext;
import com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.FlatRegionFunction;
import com.sk89q.worldedit.regions.FlatRegion;
import com.fastasyncworldedit.core.queue.implementation.SingleThreadQueueExtent;
import com.sk89q.worldedit.function.operation.Operation;

public class FlatRegionVisitor implements Operation
{
    private final SingleThreadQueueExtent singleQueue;
    private final FlatRegion flatRegion;
    private final FlatRegionFunction function;
    private int affected;
    
    public FlatRegionVisitor(final FlatRegion flatRegion, final FlatRegionFunction function) {
        this(flatRegion, function, null);
    }
    
    public FlatRegionVisitor(final FlatRegion flatRegion, final FlatRegionFunction function, final Extent extent) {
        this.affected = 0;
        Preconditions.checkNotNull((Object)flatRegion);
        Preconditions.checkNotNull((Object)function);
        this.function = function;
        this.flatRegion = flatRegion;
        if (extent != null) {
            final ExtentTraverser<ParallelQueueExtent> queueTraverser = new ExtentTraverser(extent).find(ParallelQueueExtent.class);
            this.singleQueue = ((queueTraverser != null) ? ((SingleThreadQueueExtent)queueTraverser.get().getExtent()) : null);
        }
        else {
            this.singleQueue = null;
        }
    }
    
    public int getAffected() {
        return this.affected;
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        if (this.singleQueue != null) {
            this.singleQueue.preload(this.flatRegion);
        }
        for (final BlockVector2 pt : this.flatRegion.asFlatRegion()) {
            if (this.function.apply(pt)) {
                ++this.affected;
            }
        }
        return null;
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return (Iterable<Component>)ImmutableList.of((Object)Caption.of("worldedit.operation.affected.column", TextComponent.of(this.getAffected())));
    }
}
