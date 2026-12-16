// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil;

public interface BigListIterator<K> extends BidirectionalIterator<K>
{
    long nextIndex();
    
    long previousIndex();
    
    default void set(final K e) {
        throw new UnsupportedOperationException();
    }
    
    default void add(final K e) {
        throw new UnsupportedOperationException();
    }
}
