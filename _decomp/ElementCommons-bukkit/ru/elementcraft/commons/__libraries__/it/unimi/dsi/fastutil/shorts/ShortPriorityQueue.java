// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.PriorityQueue;

public interface ShortPriorityQueue extends PriorityQueue<Short>
{
    void enqueue(final short p0);
    
    short dequeueShort();
    
    short firstShort();
    
    default short lastShort() {
        throw new UnsupportedOperationException();
    }
    
    ShortComparator comparator();
    
    @Deprecated
    default void enqueue(final Short x) {
        this.enqueue((short)x);
    }
    
    @Deprecated
    default Short dequeue() {
        return this.dequeueShort();
    }
    
    @Deprecated
    default Short first() {
        return this.firstShort();
    }
    
    @Deprecated
    default Short last() {
        return this.lastShort();
    }
}
