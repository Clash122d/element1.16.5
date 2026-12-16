// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket;

import java.util.Collection;
import java.util.function.Consumer;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import javax.annotation.Nonnull;
import java.util.List;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import me.lucko.helper.bucket.partitioning.PartitioningStrategy;
import java.util.AbstractSet;

public abstract class AbstractBucket<E> extends AbstractSet<E> implements Bucket<E>
{
    protected final PartitioningStrategy<E> strategy;
    protected final int size;
    protected final Set<E> content;
    protected final ImmutableList<Set<E>> partitions;
    protected final ImmutableList<BucketPartition<E>> partitionView;
    private final Cycle<BucketPartition<E>> partitionCycle;
    
    protected AbstractBucket(final int size, final PartitioningStrategy<E> strategy) {
        this.strategy = strategy;
        this.size = size;
        this.content = this.createSet();
        final ImmutableList.Builder<Set<E>> sets = (ImmutableList.Builder<Set<E>>)ImmutableList.builder();
        final ImmutableList.Builder<BucketPartition<E>> views = (ImmutableList.Builder<BucketPartition<E>>)ImmutableList.builder();
        for (int i = 0; i < size; ++i) {
            final Set<E> set = this.createSet();
            sets.add((Object)set);
            final SetView view = new SetView((Set)set, i);
            views.add((Object)view);
        }
        this.partitions = (ImmutableList<Set<E>>)sets.build();
        this.partitionView = (ImmutableList<BucketPartition<E>>)views.build();
        this.partitionCycle = Cycle.of((List<BucketPartition<E>>)this.partitionView);
    }
    
    protected abstract Set<E> createSet();
    
    @Override
    public int getPartitionCount() {
        return this.size;
    }
    
    @Nonnull
    @Override
    public BucketPartition<E> getPartition(final int index) {
        return (BucketPartition)this.partitionView.get(index);
    }
    
    @Nonnull
    @Override
    public List<BucketPartition<E>> getPartitions() {
        return (List<BucketPartition<E>>)this.partitionView;
    }
    
    @Nonnull
    @Override
    public Cycle<BucketPartition<E>> asCycle() {
        return this.partitionCycle;
    }
    
    @Override
    public boolean add(final E e) {
        if (e == null) {
            throw new NullPointerException("Buckets do not accept null elements.");
        }
        if (!this.content.add(e)) {
            return false;
        }
        ((Set)this.partitions.get(this.strategy.allocate(e, this))).add(e);
        return true;
    }
    
    @Override
    public boolean remove(final Object o) {
        if (!this.content.remove(o)) {
            return false;
        }
        for (final Set<E> partition : this.partitions) {
            partition.remove(o);
        }
        return true;
    }
    
    @Override
    public void clear() {
        for (final Set<E> partition : this.partitions) {
            partition.clear();
        }
        this.content.clear();
    }
    
    @Nonnull
    @Override
    public Iterator<E> iterator() {
        return new BucketIterator();
    }
    
    @Override
    public int size() {
        return this.content.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.content.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.content.contains(o);
    }
    
    private final class BucketIterator implements Iterator<E>
    {
        private final Iterator<E> delegate;
        private E current;
        
        private BucketIterator() {
            this.delegate = AbstractBucket.this.content.iterator();
        }
        
        @Override
        public boolean hasNext() {
            return this.delegate.hasNext();
        }
        
        @Override
        public E next() {
            return this.current = this.delegate.next();
        }
        
        @Override
        public void remove() {
            if (this.current == null) {
                throw new IllegalStateException();
            }
            this.delegate.remove();
            for (final Set<E> partition : AbstractBucket.this.partitions) {
                partition.remove(this.current);
            }
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super E> action) {
            this.delegate.forEachRemaining(action);
        }
    }
    
    private final class SetView extends AbstractSet<E> implements BucketPartition<E>
    {
        private final Set<E> backing;
        private final int index;
        
        private SetView(final Set<E> backing, final int index) {
            this.backing = backing;
            this.index = index;
        }
        
        @Override
        public int getPartitionIndex() {
            return this.index;
        }
        
        @Override
        public Iterator<E> iterator() {
            return new SetViewIterator((Iterator)this.backing.iterator());
        }
        
        @Override
        public boolean remove(final Object o) {
            if (!this.backing.remove(o)) {
                return false;
            }
            AbstractBucket.this.content.remove(o);
            return true;
        }
        
        @Override
        public void clear() {
            AbstractBucket.this.content.removeAll(this.backing);
            this.backing.clear();
        }
        
        @Override
        public int size() {
            return this.backing.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.backing.isEmpty();
        }
        
        @Override
        public boolean contains(final Object o) {
            return this.backing.contains(o);
        }
        
        @Override
        public Object[] toArray() {
            return this.backing.toArray();
        }
        
        @Override
        public <T> T[] toArray(@Nonnull final T[] a) {
            return this.backing.toArray(a);
        }
        
        @Override
        public boolean containsAll(@Nonnull final Collection<?> c) {
            return this.backing.containsAll(c);
        }
        
        @Override
        public int hashCode() {
            return this.backing.hashCode();
        }
    }
    
    private final class SetViewIterator implements Iterator<E>
    {
        private final Iterator<E> delegate;
        private E current;
        
        private SetViewIterator(final Iterator<E> delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public boolean hasNext() {
            return this.delegate.hasNext();
        }
        
        @Override
        public E next() {
            return this.current = this.delegate.next();
        }
        
        @Override
        public void remove() {
            if (this.current == null) {
                throw new IllegalStateException();
            }
            this.delegate.remove();
            AbstractBucket.this.content.remove(this.current);
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super E> action) {
            this.delegate.forEachRemaining(action);
        }
    }
}
