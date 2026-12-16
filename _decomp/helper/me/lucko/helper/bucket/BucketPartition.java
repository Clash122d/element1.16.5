// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket;

import java.util.Collection;
import java.util.Set;

public interface BucketPartition<E> extends Set<E>
{
    int getPartitionIndex();
    
    @Deprecated
    default boolean add(final E e) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default boolean addAll(final Collection<? extends E> c) {
        throw new UnsupportedOperationException();
    }
}
