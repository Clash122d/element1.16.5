// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.factory;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import me.lucko.helper.bucket.partitioning.PartitioningStrategy;
import me.lucko.helper.bucket.AbstractBucket;

class SynchronizedHashSetBucket<E> extends AbstractBucket<E>
{
    SynchronizedHashSetBucket(final int size, final PartitioningStrategy<E> partitioningStrategy) {
        super(size, partitioningStrategy);
    }
    
    @Override
    protected Set<E> createSet() {
        return Collections.synchronizedSet(new HashSet<E>());
    }
}
