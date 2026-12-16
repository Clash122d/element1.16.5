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
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.function.operation.RunContext;
import com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.queue.implementation.SingleThreadQueueExtent;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.operation.Operation;

@Deprecated
public class RegionVisitor implements Operation
{
    public final Iterable<? extends BlockVector3> iterable;
    private final SingleThreadQueueExtent singleQueue;
    private final Region region;
    private final RegionFunction function;
    private int affected;
    
    @Deprecated
    public RegionVisitor(final Region region, final RegionFunction function) {
        this(region, function, null);
    }
    
    public RegionVisitor(final Iterable<BlockVector3> iterable, final RegionFunction function, final Extent extent) {
        this.affected = 0;
        this.region = ((iterable instanceof Region) ? ((Region)iterable) : null);
        this.iterable = iterable;
        this.function = function;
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
        if (this.singleQueue != null && Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT > 1) {
            final Iterator<? extends BlockVector3> trailIter = this.iterable.iterator();
            final Iterator<? extends BlockVector3> leadIter = this.iterable.iterator();
            int lastTrailChunkX = Integer.MIN_VALUE;
            int lastTrailChunkZ = Integer.MIN_VALUE;
            int lastLeadChunkX = Integer.MIN_VALUE;
            int lastLeadChunkZ = Integer.MIN_VALUE;
            final int loadingTarget = Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT;
            while (trailIter.hasNext()) {
                final BlockVector3 pt = (BlockVector3)trailIter.next();
                this.apply(pt);
                final int cx = pt.getBlockX() >> 4;
                final int cz = pt.getBlockZ() >> 4;
                if (cx != lastTrailChunkX || cz != lastTrailChunkZ) {
                    lastTrailChunkX = cx;
                    lastTrailChunkZ = cz;
                    int amount;
                    if (lastLeadChunkX == Integer.MIN_VALUE) {
                        lastLeadChunkX = cx;
                        lastLeadChunkZ = cz;
                        amount = loadingTarget;
                    }
                    else {
                        amount = 1;
                    }
                    try {
                        int count = 0;
                    Label_0271:
                        while (count < amount) {
                            final BlockVector3 v = (BlockVector3)leadIter.next();
                            final int vcx = v.getBlockX() >> 4;
                            final int vcz = v.getBlockZ() >> 4;
                            if (vcx != lastLeadChunkX || vcz != lastLeadChunkZ) {
                                lastLeadChunkX = vcx;
                                lastLeadChunkZ = vcz;
                                this.singleQueue.addChunkLoad(vcx, vcz);
                                ++count;
                            }
                            for (int i = 0; i < 16; ++i) {
                                if (!leadIter.hasNext()) {
                                    break Label_0271;
                                }
                                leadIter.next();
                            }
                        }
                    }
                    catch (final FaweException e) {
                        throw new RuntimeException(e);
                    }
                    catch (final Throwable t) {}
                }
                for (int j = 0; j < 16; ++j) {
                    if (!trailIter.hasNext()) {
                        return null;
                    }
                    this.apply((BlockVector3)trailIter.next());
                }
            }
        }
        else {
            for (final BlockVector3 pt2 : this.region) {
                this.apply(pt2);
            }
        }
        return null;
    }
    
    private void apply(final BlockVector3 pt) throws WorldEditException {
        if (this.function.apply(pt)) {
            ++this.affected;
        }
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return (Iterable<Component>)ImmutableList.of((Object)Caption.of("worldedit.operation.affected.block", TextComponent.of(this.getAffected())));
    }
}
