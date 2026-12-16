// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.PriorityQueue;

public interface FloatPriorityQueue extends PriorityQueue<Float>
{
    void enqueue(final float p0);
    
    float dequeueFloat();
    
    float firstFloat();
    
    default float lastFloat() {
        throw new UnsupportedOperationException();
    }
    
    FloatComparator comparator();
    
    @Deprecated
    default void enqueue(final Float x) {
        this.enqueue((float)x);
    }
    
    @Deprecated
    default Float dequeue() {
        return this.dequeueFloat();
    }
    
    @Deprecated
    default Float first() {
        return this.firstFloat();
    }
    
    @Deprecated
    default Float last() {
        return this.lastFloat();
    }
}
