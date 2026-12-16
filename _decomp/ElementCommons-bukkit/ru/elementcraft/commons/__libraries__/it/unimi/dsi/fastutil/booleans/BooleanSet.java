// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Size64;
import java.util.Set;

public interface BooleanSet extends BooleanCollection, Set<Boolean>
{
    BooleanIterator iterator();
    
    default BooleanSpliterator spliterator() {
        return BooleanSpliterators.asSpliterator(this.iterator(), Size64.sizeOf(this), 321);
    }
    
    boolean remove(final boolean p0);
    
    @Deprecated
    default boolean remove(final Object o) {
        return super.remove(o);
    }
    
    @Deprecated
    default boolean add(final Boolean o) {
        return super.add(o);
    }
    
    @Deprecated
    default boolean contains(final Object o) {
        return super.contains(o);
    }
    
    @Deprecated
    default boolean rem(final boolean k) {
        return this.remove(k);
    }
    
    default BooleanSet of() {
        return BooleanSets.UNMODIFIABLE_EMPTY_SET;
    }
    
    default BooleanSet of(final boolean e) {
        return BooleanSets.singleton(e);
    }
    
    default BooleanSet of(final boolean e0, final boolean e1) {
        final BooleanArraySet innerSet = new BooleanArraySet(2);
        innerSet.add(e0);
        if (!innerSet.add(e1)) {
            throw new IllegalArgumentException("Duplicate element: " + e1);
        }
        return BooleanSets.unmodifiable(innerSet);
    }
    
    default BooleanSet of(final boolean e0, final boolean e1, final boolean e2) {
        final BooleanArraySet innerSet = new BooleanArraySet(3);
        innerSet.add(e0);
        if (!innerSet.add(e1)) {
            throw new IllegalArgumentException("Duplicate element: " + e1);
        }
        if (!innerSet.add(e2)) {
            throw new IllegalArgumentException("Duplicate element: " + e2);
        }
        return BooleanSets.unmodifiable(innerSet);
    }
    
    default BooleanSet of(final boolean... a) {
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
                final BooleanSet innerSet = (BooleanSet)((a.length <= 4) ? new BooleanArraySet(a.length) : new BooleanOpenHashSet(a.length));
                for (final boolean element : a) {
                    if (!innerSet.add(element)) {
                        throw new IllegalArgumentException("Duplicate element: " + element);
                    }
                }
                return BooleanSets.unmodifiable(innerSet);
            }
        }
    }
}
