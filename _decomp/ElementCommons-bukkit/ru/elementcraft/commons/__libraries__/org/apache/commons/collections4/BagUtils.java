// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.TreeBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.HashBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.TransformedSortedBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.PredicatedSortedBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.UnmodifiableSortedBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.SynchronizedSortedBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.CollectionBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.TransformedBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.PredicatedBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.UnmodifiableBag;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.bag.SynchronizedBag;

public class BagUtils
{
    public static final Bag EMPTY_BAG;
    public static final Bag EMPTY_SORTED_BAG;
    
    private BagUtils() {
    }
    
    public static <E> Bag<E> synchronizedBag(final Bag<E> bag) {
        return SynchronizedBag.synchronizedBag(bag);
    }
    
    public static <E> Bag<E> unmodifiableBag(final Bag<? extends E> bag) {
        return UnmodifiableBag.unmodifiableBag(bag);
    }
    
    public static <E> Bag<E> predicatedBag(final Bag<E> bag, final Predicate<? super E> predicate) {
        return PredicatedBag.predicatedBag(bag, predicate);
    }
    
    public static <E> Bag<E> transformingBag(final Bag<E> bag, final Transformer<? super E, ? extends E> transformer) {
        return TransformedBag.transformingBag(bag, transformer);
    }
    
    public static <E> Bag<E> collectionBag(final Bag<E> bag) {
        return CollectionBag.collectionBag(bag);
    }
    
    public static <E> SortedBag<E> synchronizedSortedBag(final SortedBag<E> bag) {
        return SynchronizedSortedBag.synchronizedSortedBag(bag);
    }
    
    public static <E> SortedBag<E> unmodifiableSortedBag(final SortedBag<E> bag) {
        return UnmodifiableSortedBag.unmodifiableSortedBag(bag);
    }
    
    public static <E> SortedBag<E> predicatedSortedBag(final SortedBag<E> bag, final Predicate<? super E> predicate) {
        return PredicatedSortedBag.predicatedSortedBag(bag, predicate);
    }
    
    public static <E> SortedBag<E> transformingSortedBag(final SortedBag<E> bag, final Transformer<? super E, ? extends E> transformer) {
        return TransformedSortedBag.transformingSortedBag(bag, transformer);
    }
    
    public static <E> Bag<E> emptyBag() {
        return BagUtils.EMPTY_BAG;
    }
    
    public static <E> SortedBag<E> emptySortedBag() {
        return (SortedBag)BagUtils.EMPTY_SORTED_BAG;
    }
    
    static {
        EMPTY_BAG = UnmodifiableBag.unmodifiableBag((Bag<?>)new HashBag<Object>());
        EMPTY_SORTED_BAG = UnmodifiableSortedBag.unmodifiableSortedBag(new TreeBag<Object>());
    }
}
