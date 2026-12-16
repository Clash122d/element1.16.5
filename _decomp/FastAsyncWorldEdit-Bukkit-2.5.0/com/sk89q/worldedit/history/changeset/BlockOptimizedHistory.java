// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history.changeset;

import com.google.common.collect.Iterators;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.history.change.BlockChange;
import com.sk89q.worldedit.history.change.Change;
import com.sk89q.worldedit.util.LocatedBlock;
import com.sk89q.worldedit.util.collection.LocatedBlockList;

public class BlockOptimizedHistory extends ArrayListHistory
{
    private final LocatedBlockList previous;
    private final LocatedBlockList current;
    
    public BlockOptimizedHistory() {
        this.previous = new LocatedBlockList();
        this.current = new LocatedBlockList();
    }
    
    private static Change createChange(final LocatedBlock block) {
        return new BlockChange(block.getLocation(), (BP)block.getBlock(), (BC)block.getBlock());
    }
    
    @Override
    public void add(final Change change) {
        Preconditions.checkNotNull((Object)change);
        if (change instanceof final BlockChange blockChange) {
            final BlockVector3 position = blockChange.getPosition();
            if (!this.previous.containsLocation(position)) {
                this.previous.add(position, blockChange.getPrevious());
            }
            this.current.add(position, blockChange.getCurrent());
        }
        else {
            super.add(change);
        }
    }
    
    @Override
    public Iterator<Change> forwardIterator() {
        return Iterators.concat((Iterator)super.forwardIterator(), Iterators.transform((Iterator)this.current.iterator(), BlockOptimizedHistory::createChange));
    }
    
    @Override
    public Iterator<Change> backwardIterator() {
        return Iterators.concat((Iterator)super.backwardIterator(), Iterators.transform((Iterator)this.previous.reverseIterator(), BlockOptimizedHistory::createChange));
    }
    
    @Override
    public int size() {
        return super.size() + this.previous.size();
    }
}
