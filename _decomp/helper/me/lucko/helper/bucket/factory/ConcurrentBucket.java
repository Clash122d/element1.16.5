// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.factory;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import me.lucko.helper.bucket.partitioning.PartitioningStrategy;
import me.lucko.helper.bucket.AbstractBucket;

class ConcurrentBucket<E> extends AbstractBucket<E>
{
    ConcurrentBucket(final int size, final PartitioningStrategy<E> strategy) {
        super(size, strategy);
    }
    
    @Override
    protected Set<E> createSet() {
        return (Set<E>)ConcurrentHashMap.newKeySet();
    }
}
