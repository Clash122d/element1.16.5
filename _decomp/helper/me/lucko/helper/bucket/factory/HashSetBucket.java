// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.factory;

import java.util.HashSet;
import java.util.Set;
import me.lucko.helper.bucket.partitioning.PartitioningStrategy;
import me.lucko.helper.bucket.AbstractBucket;

class HashSetBucket<E> extends AbstractBucket<E>
{
    HashSetBucket(final int size, final PartitioningStrategy<E> partitioningStrategy) {
        super(size, partitioningStrategy);
    }
    
    @Override
    protected Set<E> createSet() {
        return new HashSet<E>();
    }
}
