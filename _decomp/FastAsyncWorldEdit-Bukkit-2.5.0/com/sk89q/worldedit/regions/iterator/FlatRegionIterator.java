// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.iterator;

import java.util.NoSuchElementException;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Iterator;

public class FlatRegionIterator implements Iterator<BlockVector2>
{
    private final Region region;
    private final int y;
    private final int minX;
    private final int maxX;
    private final int maxZ;
    private int nextX;
    private int nextZ;
    
    public FlatRegionIterator(final Region region) {
        Preconditions.checkNotNull((Object)region);
        this.region = region;
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 max = region.getMaximumPoint();
        this.y = min.getBlockY();
        this.minX = min.getBlockX();
        this.nextX = this.minX;
        this.nextZ = min.getBlockZ();
        this.maxX = max.getBlockX();
        this.maxZ = max.getBlockZ();
        this.forward();
    }
    
    @Override
    public boolean hasNext() {
        return this.nextX != Integer.MIN_VALUE;
    }
    
    private void forward() {
        while (this.hasNext() && !this.region.contains(BlockVector3.at(this.nextX, this.y, this.nextZ))) {
            this.forwardOne();
        }
    }
    
    @Override
    public BlockVector2 next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        final BlockVector2 answer = BlockVector2.at(this.nextX, this.nextZ);
        this.forwardOne();
        this.forward();
        return answer;
    }
    
    private void forwardOne() {
        if (++this.nextX <= this.maxX) {
            return;
        }
        this.nextX = this.minX;
        if (++this.nextZ <= this.maxZ) {
            return;
        }
        this.nextX = Integer.MIN_VALUE;
    }
}
