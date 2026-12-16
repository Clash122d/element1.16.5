// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.iterators;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Predicate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.UniquePredicate;
import java.util.Iterator;

public class UniqueFilterIterator<E> extends FilterIterator<E>
{
    public UniqueFilterIterator(final Iterator<? extends E> iterator) {
        super(iterator, UniquePredicate.uniquePredicate());
    }
}
