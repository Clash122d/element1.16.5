// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.function.Function;
import java.util.Arrays;

public abstract class LazyIndexedMap<K, V>
{
    private volatile Object[] values;
    private static final Object NOT_INITIALIZED;
    
    protected LazyIndexedMap(final int size) {
        final Object[] vs = new Object[size];
        Arrays.fill(vs, LazyIndexedMap.NOT_INITIALIZED);
        this.values = vs;
    }
    
    protected <K1 extends K> V computeIfAbsent(final int index, final K1 originalKey, final Function<K1, V> valueGenerator) {
        final Object value = this.values[index];
        if (value != LazyIndexedMap.NOT_INITIALIZED) {
            return (V)value;
        }
        return this.lockedComputeIfAbsent(index, originalKey, (Function<Object, V>)valueGenerator);
    }
    
    private synchronized <K1 extends K> V lockedComputeIfAbsent(final int index, final K1 originalKey, final Function<K1, V> valueGenerator) {
        final Object[] values = this.values;
        final Object value = values[index];
        if (value != LazyIndexedMap.NOT_INITIALIZED) {
            return (V)value;
        }
        final V generated = valueGenerator.apply(originalKey);
        values[index] = generated;
        this.values = values;
        return generated;
    }
    
    static {
        NOT_INITIALIZED = new Object();
    }
}
