// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.Set;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.DoNotMock;

@DoNotMock("Use ImmutableRangeSet or TreeRangeSet")
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public interface RangeSet<C extends Comparable>
{
    boolean contains(final C value);
    
    @CheckForNull
    Range<C> rangeContaining(final C value);
    
    boolean intersects(final Range<C> otherRange);
    
    boolean encloses(final Range<C> otherRange);
    
    boolean enclosesAll(final RangeSet<C> other);
    
    default boolean enclosesAll(final Iterable<Range<C>> other) {
        for (final Range<C> range : other) {
            if (!this.encloses(range)) {
                return false;
            }
        }
        return true;
    }
    
    boolean isEmpty();
    
    Range<C> span();
    
    Set<Range<C>> asRanges();
    
    Set<Range<C>> asDescendingSetOfRanges();
    
    RangeSet<C> complement();
    
    RangeSet<C> subRangeSet(final Range<C> view);
    
    void add(final Range<C> range);
    
    void remove(final Range<C> range);
    
    void clear();
    
    void addAll(final RangeSet<C> other);
    
    default void addAll(final Iterable<Range<C>> ranges) {
        for (final Range<C> range : ranges) {
            this.add(range);
        }
    }
    
    void removeAll(final RangeSet<C> other);
    
    default void removeAll(final Iterable<Range<C>> ranges) {
        for (final Range<C> range : ranges) {
            this.remove(range);
        }
    }
    
    boolean equals(@CheckForNull final Object obj);
    
    int hashCode();
    
    String toString();
}
