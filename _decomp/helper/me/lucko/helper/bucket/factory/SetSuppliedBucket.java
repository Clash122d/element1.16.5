// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket.factory;

import me.lucko.helper.bucket.partitioning.PartitioningStrategy;
import java.util.Set;
import java.util.function.Supplier;
import me.lucko.helper.bucket.AbstractBucket;

class SetSuppliedBucket<E> extends AbstractBucket<E>
{
    private final Supplier<Set<E>> setSupplier;
    
    SetSuppliedBucket(final int size, final PartitioningStrategy<E> strategy, final Supplier<Set<E>> setSupplier) {
        super(size, strategy);
        this.setSupplier = setSupplier;
    }
    
    @Override
    protected Set<E> createSet() {
        return this.setSupplier.get();
    }
}
