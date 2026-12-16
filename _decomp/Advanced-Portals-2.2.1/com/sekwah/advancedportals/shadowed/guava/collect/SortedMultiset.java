// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.SortedSet;
import java.util.Iterator;
import java.util.Set;
import java.util.NavigableSet;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.Comparator;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public interface SortedMultiset<E> extends SortedMultisetBridge<E>, SortedIterable<E>
{
    Comparator<? super E> comparator();
    
    @CheckForNull
    Multiset.Entry<E> firstEntry();
    
    @CheckForNull
    Multiset.Entry<E> lastEntry();
    
    @CheckForNull
    Multiset.Entry<E> pollFirstEntry();
    
    @CheckForNull
    Multiset.Entry<E> pollLastEntry();
    
    NavigableSet<E> elementSet();
    
    Set<Multiset.Entry<E>> entrySet();
    
    Iterator<E> iterator();
    
    SortedMultiset<E> descendingMultiset();
    
    SortedMultiset<E> headMultiset(@ParametricNullness final E upperBound, final BoundType boundType);
    
    SortedMultiset<E> subMultiset(@ParametricNullness final E lowerBound, final BoundType lowerBoundType, @ParametricNullness final E upperBound, final BoundType upperBoundType);
    
    SortedMultiset<E> tailMultiset(@ParametricNullness final E lowerBound, final BoundType boundType);
}
