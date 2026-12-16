// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;

@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class Atomics
{
    private Atomics() {
    }
    
    public static <V> AtomicReference<V> newReference() {
        return new AtomicReference<V>();
    }
    
    public static <V> AtomicReference<V> newReference(@ParametricNullness final V initialValue) {
        return new AtomicReference<V>(initialValue);
    }
    
    public static <E> AtomicReferenceArray<E> newReferenceArray(final int length) {
        return new AtomicReferenceArray<E>(length);
    }
    
    public static <E> AtomicReferenceArray<E> newReferenceArray(final E[] array) {
        return new AtomicReferenceArray<E>(array);
    }
}
