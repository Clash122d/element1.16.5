// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.collection;

import java.util.function.ToLongFunction;
import java.util.function.Predicate;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongListIterator;
import com.google.common.collect.AbstractIterator;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongBidirectionalIterator;
import com.sk89q.worldedit.bukkit.fastutil.BidirectionalIterator;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongIterator;
import java.util.ListIterator;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongArrayList;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongList;

class LongPositionList implements PositionList
{
    private final LongList delegate;
    
    LongPositionList() {
        this.delegate = new LongArrayList();
    }
    
    @Override
    public BlockVector3 get(final int index) {
        return BlockVector3.fromLongPackedForm(this.delegate.getLong(index));
    }
    
    @Override
    public void add(final BlockVector3 vector) {
        this.delegate.add(vector.toLongPackedForm());
    }
    
    @Override
    public int size() {
        return this.delegate.size();
    }
    
    @Override
    public void clear() {
        this.delegate.clear();
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        return (Iterator<BlockVector3>)new PositionIterator(this.delegate.iterator(), ListIterator::hasNext, LongIterator::nextLong);
    }
    
    @Override
    public Iterator<BlockVector3> reverseIterator() {
        return (Iterator<BlockVector3>)new PositionIterator(this.delegate.listIterator(this.size()), BidirectionalIterator::hasPrevious, LongBidirectionalIterator::previousLong);
    }
    
    private static final class PositionIterator extends AbstractIterator<BlockVector3>
    {
        private final LongListIterator iterator;
        private final Predicate<LongListIterator> hasNext;
        private final ToLongFunction<LongListIterator> next;
        
        private PositionIterator(final LongListIterator iterator, final Predicate<LongListIterator> hasNext, final ToLongFunction<LongListIterator> next) {
            this.iterator = iterator;
            this.hasNext = hasNext;
            this.next = next;
        }
        
        protected BlockVector3 computeNext() {
            return (BlockVector3)(this.hasNext.test(this.iterator) ? BlockVector3.fromLongPackedForm(this.next.applyAsLong(this.iterator)) : this.endOfData());
        }
    }
}
