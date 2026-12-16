// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket;

import java.util.List;
import javax.annotation.Nonnull;
import java.util.Set;

public interface Bucket<E> extends Set<E>
{
    int getPartitionCount();
    
    @Nonnull
    BucketPartition<E> getPartition(final int p0);
    
    @Nonnull
    List<BucketPartition<E>> getPartitions();
    
    @Nonnull
    Cycle<BucketPartition<E>> asCycle();
}
