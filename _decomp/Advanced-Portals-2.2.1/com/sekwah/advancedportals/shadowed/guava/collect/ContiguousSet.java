// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.NavigableSet;
import java.util.SortedSet;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.DoNotCall;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import java.util.Comparator;
import java.util.Objects;
import java.util.NoSuchElementException;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C>
{
    final DiscreteDomain<C> domain;
    
    public static <C extends Comparable> ContiguousSet<C> create(final Range<C> range, final DiscreteDomain<C> domain) {
        Preconditions.checkNotNull(range);
        Preconditions.checkNotNull(domain);
        Range<C> effectiveRange = range;
        try {
            if (!range.hasLowerBound()) {
                effectiveRange = effectiveRange.intersection(Range.atLeast(domain.minValue()));
            }
            if (!range.hasUpperBound()) {
                effectiveRange = effectiveRange.intersection(Range.atMost(domain.maxValue()));
            }
        }
        catch (final NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
        boolean empty;
        if (effectiveRange.isEmpty()) {
            empty = true;
        }
        else {
            final C afterLower = Objects.requireNonNull(range.lowerBound.leastValueAbove(domain));
            final C beforeUpper = Objects.requireNonNull(range.upperBound.greatestValueBelow(domain));
            empty = (Range.compareOrThrow(afterLower, beforeUpper) > 0);
        }
        return (ContiguousSet<C>)(empty ? new EmptyContiguousSet<Object>(domain) : new RegularContiguousSet<Object>(effectiveRange, domain));
    }
    
    public static ContiguousSet<Integer> closed(final int lower, final int upper) {
        return create((Range<Integer>)Range.closed(lower, (C)upper), DiscreteDomain.integers());
    }
    
    public static ContiguousSet<Long> closed(final long lower, final long upper) {
        return create((Range<Long>)Range.closed(lower, (C)upper), DiscreteDomain.longs());
    }
    
    public static ContiguousSet<Integer> closedOpen(final int lower, final int upper) {
        return create((Range<Integer>)Range.closedOpen(lower, (C)upper), DiscreteDomain.integers());
    }
    
    public static ContiguousSet<Long> closedOpen(final long lower, final long upper) {
        return create((Range<Long>)Range.closedOpen(lower, (C)upper), DiscreteDomain.longs());
    }
    
    ContiguousSet(final DiscreteDomain<C> domain) {
        super(Ordering.natural());
        this.domain = domain;
    }
    
    @Override
    public ContiguousSet<C> headSet(final C toElement) {
        return this.headSetImpl(Preconditions.checkNotNull(toElement), false);
    }
    
    @GwtIncompatible
    @Override
    public ContiguousSet<C> headSet(final C toElement, final boolean inclusive) {
        return this.headSetImpl(Preconditions.checkNotNull(toElement), inclusive);
    }
    
    @Override
    public ContiguousSet<C> subSet(final C fromElement, final C toElement) {
        Preconditions.checkNotNull(fromElement);
        Preconditions.checkNotNull(toElement);
        Preconditions.checkArgument(this.comparator().compare((Object)fromElement, (Object)toElement) <= 0);
        return this.subSetImpl(fromElement, true, toElement, false);
    }
    
    @GwtIncompatible
    @Override
    public ContiguousSet<C> subSet(final C fromElement, final boolean fromInclusive, final C toElement, final boolean toInclusive) {
        Preconditions.checkNotNull(fromElement);
        Preconditions.checkNotNull(toElement);
        Preconditions.checkArgument(this.comparator().compare((Object)fromElement, (Object)toElement) <= 0);
        return this.subSetImpl(fromElement, fromInclusive, toElement, toInclusive);
    }
    
    @Override
    public ContiguousSet<C> tailSet(final C fromElement) {
        return this.tailSetImpl(Preconditions.checkNotNull(fromElement), true);
    }
    
    @GwtIncompatible
    @Override
    public ContiguousSet<C> tailSet(final C fromElement, final boolean inclusive) {
        return this.tailSetImpl(Preconditions.checkNotNull(fromElement), inclusive);
    }
    
    @Override
    abstract ContiguousSet<C> headSetImpl(final C toElement, final boolean inclusive);
    
    @Override
    abstract ContiguousSet<C> subSetImpl(final C fromElement, final boolean fromInclusive, final C toElement, final boolean toInclusive);
    
    @Override
    abstract ContiguousSet<C> tailSetImpl(final C fromElement, final boolean inclusive);
    
    public abstract ContiguousSet<C> intersection(final ContiguousSet<C> other);
    
    public abstract Range<C> range();
    
    public abstract Range<C> range(final BoundType lowerBoundType, final BoundType upperBoundType);
    
    @GwtIncompatible
    @Override
    ImmutableSortedSet<C> createDescendingSet() {
        return new DescendingImmutableSortedSet<C>(this);
    }
    
    @Override
    public String toString() {
        return this.range().toString();
    }
    
    @Deprecated
    @DoNotCall("Always throws UnsupportedOperationException")
    public static <E> Builder<E> builder() {
        throw new UnsupportedOperationException();
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    @Override
    Object writeReplace() {
        return super.writeReplace();
    }
}
