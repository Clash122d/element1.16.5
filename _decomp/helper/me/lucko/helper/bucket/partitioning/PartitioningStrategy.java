// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.partitioning;

import me.lucko.helper.bucket.Bucket;

@FunctionalInterface
public interface PartitioningStrategy<T>
{
    int allocate(final T p0, final Bucket<T> p1);
}
