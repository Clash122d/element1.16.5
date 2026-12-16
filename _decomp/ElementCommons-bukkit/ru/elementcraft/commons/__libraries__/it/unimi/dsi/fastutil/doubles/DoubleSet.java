// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Size64;
import java.util.Set;

public interface DoubleSet extends DoubleCollection, Set<Double>
{
    DoubleIterator iterator();
    
    default DoubleSpliterator spliterator() {
        return DoubleSpliterators.asSpliterator(this.iterator(), Size64.sizeOf(this), 321);
    }
    
    boolean remove(final double p0);
    
    @Deprecated
    default boolean remove(final Object o) {
        return super.remove(o);
    }
    
    @Deprecated
    default boolean add(final Double o) {
        return super.add(o);
    }
    
    @Deprecated
    default boolean contains(final Object o) {
        return super.contains(o);
    }
    
    @Deprecated
    default boolean rem(final double k) {
        return this.remove(k);
    }
    
    default DoubleSet of() {
        return DoubleSets.UNMODIFIABLE_EMPTY_SET;
    }
    
    default DoubleSet of(final double e) {
        return DoubleSets.singleton(e);
    }
    
    default DoubleSet of(final double e0, final double e1) {
        final DoubleArraySet innerSet = new DoubleArraySet(2);
        innerSet.add(e0);
        if (!innerSet.add(e1)) {
            throw new IllegalArgumentException("Duplicate element: " + e1);
        }
        return DoubleSets.unmodifiable(innerSet);
    }
    
    default DoubleSet of(final double e0, final double e1, final double e2) {
        final DoubleArraySet innerSet = new DoubleArraySet(3);
        innerSet.add(e0);
        if (!innerSet.add(e1)) {
            throw new IllegalArgumentException("Duplicate element: " + e1);
        }
        if (!innerSet.add(e2)) {
            throw new IllegalArgumentException("Duplicate element: " + e2);
        }
        return DoubleSets.unmodifiable(innerSet);
    }
    
    default DoubleSet of(final double... a) {
        switch (a.length) {
            case 0: {
                return of();
            }
            case 1: {
                return of(a[0]);
            }
            case 2: {
                return of(a[0], a[1]);
            }
            case 3: {
                return of(a[0], a[1], a[2]);
            }
            default: {
                final DoubleSet innerSet = (DoubleSet)((a.length <= 4) ? new DoubleArraySet(a.length) : new DoubleOpenHashSet(a.length));
                for (final double element : a) {
                    if (!innerSet.add(element)) {
                        throw new IllegalArgumentException("Duplicate element: " + element);
                    }
                }
                return DoubleSets.unmodifiable(innerSet);
            }
        }
    }
}
