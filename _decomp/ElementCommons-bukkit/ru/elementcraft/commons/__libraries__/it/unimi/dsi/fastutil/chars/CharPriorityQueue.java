// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.PriorityQueue;

public interface CharPriorityQueue extends PriorityQueue<Character>
{
    void enqueue(final char p0);
    
    char dequeueChar();
    
    char firstChar();
    
    default char lastChar() {
        throw new UnsupportedOperationException();
    }
    
    CharComparator comparator();
    
    @Deprecated
    default void enqueue(final Character x) {
        this.enqueue((char)x);
    }
    
    @Deprecated
    default Character dequeue() {
        return this.dequeueChar();
    }
    
    @Deprecated
    default Character first() {
        return this.firstChar();
    }
    
    @Deprecated
    default Character last() {
        return this.lastChar();
    }
}
