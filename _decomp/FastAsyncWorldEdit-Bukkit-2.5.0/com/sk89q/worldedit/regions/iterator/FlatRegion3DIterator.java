// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.iterator;

import java.util.NoSuchElementException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.FlatRegion;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;

public class FlatRegion3DIterator implements Iterator<BlockVector3>
{
    private final Iterator<BlockVector2> flatIterator;
    private final int minY;
    private final int maxY;
    private BlockVector2 next2D;
    private int nextY;
    
    public FlatRegion3DIterator(final FlatRegion region, final Iterator<BlockVector2> flatIterator) {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)flatIterator);
        this.flatIterator = flatIterator;
        this.minY = region.getMinimumY();
        this.maxY = region.getMaximumY();
        if (flatIterator.hasNext()) {
            this.next2D = flatIterator.next();
        }
        else {
            this.next2D = null;
        }
        this.nextY = this.minY;
    }
    
    public FlatRegion3DIterator(final FlatRegion region) {
        this(region, region.asFlatRegion().iterator());
    }
    
    @Override
    public boolean hasNext() {
        return this.next2D != null;
    }
    
    @Override
    public BlockVector3 next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        final BlockVector3 current = BlockVector3.at(this.next2D.getBlockX(), this.nextY, this.next2D.getBlockZ());
        if (this.nextY < this.maxY) {
            ++this.nextY;
        }
        else if (this.flatIterator.hasNext()) {
            this.next2D = this.flatIterator.next();
            this.nextY = this.minY;
        }
        else {
            this.next2D = null;
        }
        return current;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
