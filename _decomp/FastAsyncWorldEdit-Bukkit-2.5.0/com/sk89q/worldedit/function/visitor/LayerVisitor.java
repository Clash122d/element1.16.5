// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.visitor;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.operation.RunContext;
import com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.Mask2D;
import com.fastasyncworldedit.core.queue.implementation.SingleThreadQueueExtent;
import com.sk89q.worldedit.function.LayerFunction;
import com.sk89q.worldedit.regions.FlatRegion;
import com.sk89q.worldedit.function.operation.Operation;

public class LayerVisitor implements Operation
{
    private final FlatRegion flatRegion;
    private final LayerFunction function;
    private final SingleThreadQueueExtent singleQueue;
    private Mask2D mask;
    private final int minY;
    private final int maxY;
    
    public LayerVisitor(final FlatRegion flatRegion, final int minY, final int maxY, final LayerFunction function) {
        this(flatRegion, minY, maxY, function, null);
    }
    
    public LayerVisitor(final FlatRegion flatRegion, final int minY, final int maxY, final LayerFunction function, final Extent extent) {
        this.mask = Masks.alwaysTrue2D();
        Preconditions.checkNotNull((Object)flatRegion);
        Preconditions.checkArgument(minY <= maxY, (Object)"minY <= maxY required");
        Preconditions.checkNotNull((Object)function);
        this.flatRegion = flatRegion;
        this.minY = minY;
        this.maxY = maxY;
        this.function = function;
        if (extent != null) {
            final ExtentTraverser<ParallelQueueExtent> queueTraverser = new ExtentTraverser(extent).find(ParallelQueueExtent.class);
            this.singleQueue = ((queueTraverser != null) ? ((SingleThreadQueueExtent)queueTraverser.get().getExtent()) : null);
        }
        else {
            this.singleQueue = null;
        }
    }
    
    public Mask2D getMask() {
        return this.mask;
    }
    
    public void setMask(final Mask2D mask) {
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        if (this.singleQueue != null) {
            this.singleQueue.preload(this.flatRegion);
        }
        for (final BlockVector2 column : this.flatRegion.asFlatRegion()) {
            if (!this.mask.test(column)) {
                continue;
            }
            if (this.function.isGround(column.toBlockVector3(this.maxY + 1))) {
                continue;
            }
            boolean found = false;
            int groundY = 0;
            for (int y = this.maxY; y >= this.minY; --y) {
                final BlockVector3 test = column.toBlockVector3(y);
                if (!found && this.function.isGround(test)) {
                    found = true;
                    groundY = y;
                }
                if (found && !this.function.apply(test, groundY - y)) {
                    break;
                }
            }
        }
        return null;
    }
    
    @Override
    public void cancel() {
    }
}
