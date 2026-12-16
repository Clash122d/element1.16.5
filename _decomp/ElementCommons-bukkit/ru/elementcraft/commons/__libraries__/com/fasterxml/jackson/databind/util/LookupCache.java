// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util;

import java.util.function.BiConsumer;

public interface LookupCache<K, V>
{
    default void contents(final BiConsumer<K, V> consumer) {
        throw new UnsupportedOperationException();
    }
    
    default LookupCache<K, V> emptyCopy() {
        throw new UnsupportedOperationException("LookupCache implementation " + this.getClass().getName() + " does not implement `emptyCopy()`");
    }
    
    int size();
    
    V get(final Object p0);
    
    V put(final K p0, final V p1);
    
    V putIfAbsent(final K p0, final V p1);
    
    void clear();
}
