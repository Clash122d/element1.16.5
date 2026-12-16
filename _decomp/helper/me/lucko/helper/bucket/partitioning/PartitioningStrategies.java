// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.partitioning;

import java.util.Iterator;
import me.lucko.helper.bucket.BucketPartition;
import java.util.concurrent.ThreadLocalRandom;
import me.lucko.helper.bucket.Bucket;

public final class PartitioningStrategies
{
    public static <T> PartitioningStrategy<T> random() {
        return Strategies.RANDOM.cast();
    }
    
    public static <T> PartitioningStrategy<T> lowestSize() {
        return Strategies.LOWEST_SIZE.cast();
    }
    
    public static <T> PartitioningStrategy<T> nextInCycle() {
        return Strategies.NEXT_IN_CYCLE.cast();
    }
    
    public static <T> PartitioningStrategy<T> previousInCycle() {
        return Strategies.PREVIOUS_IN_CYCLE.cast();
    }
    
    private PartitioningStrategies() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    private enum Strategies implements GenericPartitioningStrategy
    {
        RANDOM {
            @Override
            public int allocate(final Bucket<?> bucket) {
                return ThreadLocalRandom.current().nextInt(bucket.getPartitionCount());
            }
        }, 
        LOWEST_SIZE {
            @Override
            public int allocate(final Bucket<?> bucket) {
                int index = -1;
                int lowestSize = Integer.MAX_VALUE;
                for (final BucketPartition<?> partition : bucket.getPartitions()) {
                    final int size = partition.size();
                    final int i = partition.getPartitionIndex();
                    if (size == 0) {
                        return i;
                    }
                    if (size >= lowestSize) {
                        continue;
                    }
                    lowestSize = size;
                    index = i;
                }
                if (index == -1) {
                    throw new AssertionError();
                }
                return index;
            }
        }, 
        NEXT_IN_CYCLE {
            @Override
            public int allocate(final Bucket<?> bucket) {
                return bucket.asCycle().next().getPartitionIndex();
            }
        }, 
        PREVIOUS_IN_CYCLE {
            @Override
            public int allocate(final Bucket<?> bucket) {
                return bucket.asCycle().previous().getPartitionIndex();
            }
        };
    }
}
