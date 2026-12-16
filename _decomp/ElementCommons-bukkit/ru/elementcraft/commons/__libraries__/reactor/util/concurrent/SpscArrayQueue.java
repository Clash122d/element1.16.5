// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.concurrent;

import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.Queue;

final class SpscArrayQueue<T> extends SpscArrayQueueP3<T> implements Queue<T>
{
    private static final long serialVersionUID = 494623116936946976L;
    
    SpscArrayQueue(final int capacity) {
        super(Queues.ceilingNextPowerOfTwo(capacity));
    }
    
    @Override
    public boolean offer(final T e) {
        Objects.requireNonNull(e, "e");
        final long pi = this.producerIndex;
        final int offset = (int)pi & this.mask;
        if (this.get(offset) != null) {
            return false;
        }
        this.lazySet(offset, e);
        SpscArrayQueue.PRODUCER_INDEX.lazySet(this, pi + 1L);
        return true;
    }
    
    @Nullable
    @Override
    public T poll() {
        final long ci = this.consumerIndex;
        final int offset = (int)ci & this.mask;
        final T v = this.get(offset);
        if (v != null) {
            this.lazySet(offset, null);
            SpscArrayQueue.CONSUMER_INDEX.lazySet(this, ci + 1L);
        }
        return v;
    }
    
    @Nullable
    @Override
    public T peek() {
        final int offset = (int)this.consumerIndex & this.mask;
        return this.get(offset);
    }
    
    @Override
    public boolean isEmpty() {
        return this.producerIndex == this.consumerIndex;
    }
    
    @Override
    public void clear() {
        while (this.poll() != null && !this.isEmpty()) {}
    }
    
    @Override
    public int size() {
        long ci = this.consumerIndex;
        long pi;
        while (true) {
            pi = this.producerIndex;
            final long ci2 = this.consumerIndex;
            if (ci == ci2) {
                break;
            }
            ci = ci2;
        }
        return (int)(pi - ci);
    }
    
    @Override
    public boolean contains(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <R> R[] toArray(final R[] a) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean addAll(final Collection<? extends T> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean add(final T e) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public T remove() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public T element() {
        throw new UnsupportedOperationException();
    }
}
