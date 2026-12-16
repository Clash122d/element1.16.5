// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.iterator;

import java.util.NoSuchElementException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;

public class RegionIterator implements Iterator<BlockVector3>
{
    private final Region region;
    private final int maxX;
    private final int maxY;
    private final int maxZ;
    private final BlockVector3 min;
    private int nextX;
    private int nextY;
    private int nextZ;
    
    public RegionIterator(final Region region) {
        Preconditions.checkNotNull((Object)region);
        this.region = region;
        final BlockVector3 max = region.getMaximumPoint();
        this.maxX = max.getBlockX();
        this.maxY = max.getBlockY();
        this.maxZ = max.getBlockZ();
        this.min = region.getMinimumPoint();
        this.nextX = this.min.getBlockX();
        this.nextY = this.min.getBlockY();
        this.nextZ = this.min.getBlockZ();
        this.forward();
    }
    
    @Override
    public boolean hasNext() {
        return this.nextX != Integer.MIN_VALUE;
    }
    
    private void forward() {
        while (this.hasNext() && !this.region.contains(BlockVector3.at(this.nextX, this.nextY, this.nextZ))) {
            this.forwardOne();
        }
    }
    
    @Override
    public BlockVector3 next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        final BlockVector3 answer = BlockVector3.at(this.nextX, this.nextY, this.nextZ);
        this.forwardOne();
        this.forward();
        return answer;
    }
    
    private void forwardOne() {
        if (++this.nextX <= this.maxX) {
            return;
        }
        this.nextX = this.min.getBlockX();
        if (++this.nextY <= this.maxY) {
            return;
        }
        this.nextY = this.min.getBlockY();
        if (++this.nextZ <= this.maxZ) {
            return;
        }
        this.nextX = Integer.MIN_VALUE;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
