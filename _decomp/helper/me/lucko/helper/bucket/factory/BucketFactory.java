// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.factory;

import me.lucko.helper.bucket.Bucket;
import java.util.Set;
import java.util.function.Supplier;
import me.lucko.helper.bucket.partitioning.PartitioningStrategy;

public final class BucketFactory
{
    public static <E> Bucket<E> newBucket(final int size, final PartitioningStrategy<E> strategy, final Supplier<Set<E>> setSupplier) {
        return new SetSuppliedBucket<E>(size, strategy, setSupplier);
    }
    
    public static <E> Bucket<E> newHashSetBucket(final int size, final PartitioningStrategy<E> strategy) {
        return new HashSetBucket<E>(size, strategy);
    }
    
    public static <E> Bucket<E> newSynchronizedHashSetBucket(final int size, final PartitioningStrategy<E> strategy) {
        return new SynchronizedHashSetBucket<E>(size, strategy);
    }
    
    public static <E> Bucket<E> newConcurrentBucket(final int size, final PartitioningStrategy<E> strategy) {
        return new ConcurrentBucket<E>(size, strategy);
    }
    
    private BucketFactory() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
