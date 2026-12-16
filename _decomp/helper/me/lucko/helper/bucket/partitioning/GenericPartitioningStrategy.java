// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.partitioning;

import me.lucko.helper.bucket.Bucket;

@FunctionalInterface
public interface GenericPartitioningStrategy extends PartitioningStrategy<Object>
{
    int allocate(final Bucket<?> p0);
    
    default <T> PartitioningStrategy<T> cast() {
        return (PartitioningStrategy<T>)this;
    }
    
    @Deprecated
    default int allocate(final Object object, final Bucket<Object> bucket) {
        return this.allocate(bucket);
    }
}
