// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.concurrent;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BiPredicate;
import java.util.AbstractQueue;

final class SpscLinkedArrayQueue<T> extends AbstractQueue<T> implements BiPredicate<T, T>
{
    final int mask;
    volatile long producerIndex;
    static final AtomicLongFieldUpdater<SpscLinkedArrayQueue> PRODUCER_INDEX;
    AtomicReferenceArray<Object> producerArray;
    volatile long consumerIndex;
    static final AtomicLongFieldUpdater<SpscLinkedArrayQueue> CONSUMER_INDEX;
    AtomicReferenceArray<Object> consumerArray;
    static final Object NEXT;
    
    SpscLinkedArrayQueue(final int linkSize) {
        final int c = Queues.ceilingNextPowerOfTwo(Math.max(8, linkSize));
        final AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<Object>(c + 1);
        this.consumerArray = atomicReferenceArray;
        this.producerArray = atomicReferenceArray;
        this.mask = c - 1;
    }
    
    @Override
    public boolean offer(final T e) {
        Objects.requireNonNull(e);
        final long pi = this.producerIndex;
        final AtomicReferenceArray<Object> a = this.producerArray;
        final int m = this.mask;
        int offset = (int)(pi + 1L) & m;
        if (a.get(offset) != null) {
            offset = ((int)pi & m);
            final AtomicReferenceArray<Object> b = new AtomicReferenceArray<Object>(m + 2);
            (this.producerArray = b).lazySet(offset, e);
            a.lazySet(m + 1, b);
            a.lazySet(offset, SpscLinkedArrayQueue.NEXT);
            SpscLinkedArrayQueue.PRODUCER_INDEX.lazySet(this, pi + 1L);
        }
        else {
            offset = ((int)pi & m);
            a.lazySet(offset, e);
            SpscLinkedArrayQueue.PRODUCER_INDEX.lazySet(this, pi + 1L);
        }
        return true;
    }
    
    @Override
    public boolean test(final T first, final T second) {
        final AtomicReferenceArray<Object> buffer = this.producerArray;
        final long p = this.producerIndex;
        final int m = this.mask;
        int pi = (int)(p + 2L) & m;
        if (null != buffer.get(pi)) {
            final AtomicReferenceArray<Object> newBuffer = new AtomicReferenceArray<Object>(m + 2);
            this.producerArray = newBuffer;
            pi = ((int)p & m);
            newBuffer.lazySet(pi + 1, second);
            newBuffer.lazySet(pi, first);
            buffer.lazySet(buffer.length() - 1, newBuffer);
            buffer.lazySet(pi, SpscLinkedArrayQueue.NEXT);
            SpscLinkedArrayQueue.PRODUCER_INDEX.lazySet(this, p + 2L);
        }
        else {
            pi = ((int)p & m);
            buffer.lazySet(pi + 1, second);
            buffer.lazySet(pi, first);
            SpscLinkedArrayQueue.PRODUCER_INDEX.lazySet(this, p + 2L);
        }
        return true;
    }
    
    @Nullable
    @Override
    public T poll() {
        final long ci = this.consumerIndex;
        AtomicReferenceArray<Object> a = this.consumerArray;
        final int m = this.mask;
        final int offset = (int)ci & m;
        Object o = a.get(offset);
        if (o == null) {
            return null;
        }
        if (o == SpscLinkedArrayQueue.NEXT) {
            final AtomicReferenceArray<Object> b = a.get(m + 1);
            a.lazySet(m + 1, null);
            o = b.get(offset);
            a = b;
            this.consumerArray = b;
        }
        a.lazySet(offset, null);
        SpscLinkedArrayQueue.CONSUMER_INDEX.lazySet(this, ci + 1L);
        return (T)o;
    }
    
    @Nullable
    @Override
    public T peek() {
        final long ci = this.consumerIndex;
        AtomicReferenceArray<Object> a = this.consumerArray;
        final int m = this.mask;
        final int offset = (int)ci & m;
        Object o = a.get(offset);
        if (o == null) {
            return null;
        }
        if (o == SpscLinkedArrayQueue.NEXT) {
            a = a.get(m + 1);
            o = a.get(offset);
        }
        return (T)o;
    }
    
    @Override
    public boolean isEmpty() {
        return this.producerIndex == this.consumerIndex;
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
    public void clear() {
        while (this.poll() != null && !this.isEmpty()) {}
    }
    
    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }
    
    static {
        PRODUCER_INDEX = AtomicLongFieldUpdater.newUpdater(SpscLinkedArrayQueue.class, "producerIndex");
        CONSUMER_INDEX = AtomicLongFieldUpdater.newUpdater(SpscLinkedArrayQueue.class, "consumerIndex");
        NEXT = new Object();
    }
}
