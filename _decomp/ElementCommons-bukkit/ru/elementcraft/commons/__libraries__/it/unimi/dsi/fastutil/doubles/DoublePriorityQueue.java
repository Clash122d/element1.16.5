// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.PriorityQueue;

public interface DoublePriorityQueue extends PriorityQueue<Double>
{
    void enqueue(final double p0);
    
    double dequeueDouble();
    
    double firstDouble();
    
    default double lastDouble() {
        throw new UnsupportedOperationException();
    }
    
    DoubleComparator comparator();
    
    @Deprecated
    default void enqueue(final Double x) {
        this.enqueue((double)x);
    }
    
    @Deprecated
    default Double dequeue() {
        return this.dequeueDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double last() {
        return this.lastDouble();
    }
}
