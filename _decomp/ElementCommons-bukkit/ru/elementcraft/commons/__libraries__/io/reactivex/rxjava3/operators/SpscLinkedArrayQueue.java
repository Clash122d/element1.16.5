// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicLong;

public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T>
{
    static final int MAX_LOOK_AHEAD_STEP;
    final AtomicLong producerIndex;
    int producerLookAheadStep;
    long producerLookAhead;
    final int producerMask;
    AtomicReferenceArray<Object> producerBuffer;
    final int consumerMask;
    AtomicReferenceArray<Object> consumerBuffer;
    final AtomicLong consumerIndex;
    private static final Object HAS_NEXT;
    
    public SpscLinkedArrayQueue(final int bufferSize) {
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        final int p2capacity = Pow2.roundToPowerOfTwo(Math.max(8, bufferSize));
        final int mask = p2capacity - 1;
        final AtomicReferenceArray<Object> buffer = new AtomicReferenceArray<Object>(p2capacity + 1);
        this.producerBuffer = buffer;
        this.producerMask = mask;
        this.adjustLookAheadStep(p2capacity);
        this.consumerBuffer = buffer;
        this.consumerMask = mask;
        this.producerLookAhead = mask - 1;
        this.soProducerIndex(0L);
    }
    
    @Override
    public boolean offer(final T e) {
        if (null == e) {
            throw new NullPointerException("Null is not a valid element");
        }
        final AtomicReferenceArray<Object> buffer = this.producerBuffer;
        final long index = this.lpProducerIndex();
        final int mask = this.producerMask;
        final int offset = calcWrappedOffset(index, mask);
        if (index < this.producerLookAhead) {
            return this.writeToQueue(buffer, e, index, offset);
        }
        final int lookAheadStep = this.producerLookAheadStep;
        final int lookAheadElementOffset = calcWrappedOffset(index + lookAheadStep, mask);
        if (null == lvElement(buffer, lookAheadElementOffset)) {
            this.producerLookAhead = index + lookAheadStep - 1L;
            return this.writeToQueue(buffer, e, index, offset);
        }
        if (null == lvElement(buffer, calcWrappedOffset(index + 1L, mask))) {
            return this.writeToQueue(buffer, e, index, offset);
        }
        this.resize(buffer, index, offset, e, mask);
        return true;
    }
    
    private boolean writeToQueue(final AtomicReferenceArray<Object> buffer, final T e, final long index, final int offset) {
        soElement(buffer, offset, e);
        this.soProducerIndex(index + 1L);
        return true;
    }
    
    private void resize(final AtomicReferenceArray<Object> oldBuffer, final long currIndex, final int offset, final T e, final long mask) {
        final int capacity = oldBuffer.length();
        final AtomicReferenceArray<Object> newBuffer = new AtomicReferenceArray<Object>(capacity);
        this.producerBuffer = newBuffer;
        this.producerLookAhead = currIndex + mask - 1L;
        soElement(newBuffer, offset, e);
        this.soNext(oldBuffer, newBuffer);
        soElement(oldBuffer, offset, SpscLinkedArrayQueue.HAS_NEXT);
        this.soProducerIndex(currIndex + 1L);
    }
    
    private void soNext(final AtomicReferenceArray<Object> curr, final AtomicReferenceArray<Object> next) {
        soElement(curr, calcDirectOffset(curr.length() - 1), next);
    }
    
    private AtomicReferenceArray<Object> lvNextBufferAndUnlink(final AtomicReferenceArray<Object> curr, final int nextIndex) {
        final int nextOffset = calcDirectOffset(nextIndex);
        final AtomicReferenceArray<Object> nextBuffer = (AtomicReferenceArray<Object>)lvElement(curr, nextOffset);
        soElement(curr, nextOffset, null);
        return nextBuffer;
    }
    
    @Nullable
    @Override
    public T poll() {
        final AtomicReferenceArray<Object> buffer = this.consumerBuffer;
        final long index = this.lpConsumerIndex();
        final int mask = this.consumerMask;
        final int offset = calcWrappedOffset(index, mask);
        final Object e = lvElement(buffer, offset);
        final boolean isNextBuffer = e == SpscLinkedArrayQueue.HAS_NEXT;
        if (null != e && !isNextBuffer) {
            soElement(buffer, offset, null);
            this.soConsumerIndex(index + 1L);
            return (T)e;
        }
        if (isNextBuffer) {
            return this.newBufferPoll(this.lvNextBufferAndUnlink(buffer, mask + 1), index, mask);
        }
        return null;
    }
    
    private T newBufferPoll(final AtomicReferenceArray<Object> nextBuffer, final long index, final int mask) {
        this.consumerBuffer = nextBuffer;
        final int offsetInNew = calcWrappedOffset(index, mask);
        final T n = (T)lvElement(nextBuffer, offsetInNew);
        if (null != n) {
            soElement(nextBuffer, offsetInNew, null);
            this.soConsumerIndex(index + 1L);
        }
        return n;
    }
    
    @Nullable
    public T peek() {
        final AtomicReferenceArray<Object> buffer = this.consumerBuffer;
        final long index = this.lpConsumerIndex();
        final int mask = this.consumerMask;
        final int offset = calcWrappedOffset(index, mask);
        final Object e = lvElement(buffer, offset);
        if (e == SpscLinkedArrayQueue.HAS_NEXT) {
            return this.newBufferPeek(this.lvNextBufferAndUnlink(buffer, mask + 1), index, mask);
        }
        return (T)e;
    }
    
    private T newBufferPeek(final AtomicReferenceArray<Object> nextBuffer, final long index, final int mask) {
        this.consumerBuffer = nextBuffer;
        final int offsetInNew = calcWrappedOffset(index, mask);
        return (T)lvElement(nextBuffer, offsetInNew);
    }
    
    @Override
    public void clear() {
        while (true) {
            if (this.poll() == null) {
                if (!this.isEmpty()) {
                    continue;
                }
                break;
            }
        }
    }
    
    public int size() {
        long after = this.lvConsumerIndex();
        long before;
        long currentProducerIndex;
        do {
            before = after;
            currentProducerIndex = this.lvProducerIndex();
            after = this.lvConsumerIndex();
        } while (before != after);
        return (int)(currentProducerIndex - after);
    }
    
    @Override
    public boolean isEmpty() {
        return this.lvProducerIndex() == this.lvConsumerIndex();
    }
    
    private void adjustLookAheadStep(final int capacity) {
        this.producerLookAheadStep = Math.min(capacity / 4, SpscLinkedArrayQueue.MAX_LOOK_AHEAD_STEP);
    }
    
    private long lvProducerIndex() {
        return this.producerIndex.get();
    }
    
    private long lvConsumerIndex() {
        return this.consumerIndex.get();
    }
    
    private long lpProducerIndex() {
        return this.producerIndex.get();
    }
    
    private long lpConsumerIndex() {
        return this.consumerIndex.get();
    }
    
    private void soProducerIndex(final long v) {
        this.producerIndex.lazySet(v);
    }
    
    private void soConsumerIndex(final long v) {
        this.consumerIndex.lazySet(v);
    }
    
    private static int calcWrappedOffset(final long index, final int mask) {
        return calcDirectOffset((int)index & mask);
    }
    
    private static int calcDirectOffset(final int index) {
        return index;
    }
    
    private static void soElement(final AtomicReferenceArray<Object> buffer, final int offset, final Object e) {
        buffer.lazySet(offset, e);
    }
    
    private static Object lvElement(final AtomicReferenceArray<Object> buffer, final int offset) {
        return buffer.get(offset);
    }
    
    @Override
    public boolean offer(final T first, final T second) {
        final AtomicReferenceArray<Object> buffer = this.producerBuffer;
        final long p = this.lvProducerIndex();
        final int m = this.producerMask;
        int pi = calcWrappedOffset(p + 2L, m);
        if (null == lvElement(buffer, pi)) {
            pi = calcWrappedOffset(p, m);
            soElement(buffer, pi + 1, second);
            soElement(buffer, pi, first);
            this.soProducerIndex(p + 2L);
        }
        else {
            final int capacity = buffer.length();
            final AtomicReferenceArray<Object> newBuffer = new AtomicReferenceArray<Object>(capacity);
            this.producerBuffer = newBuffer;
            pi = calcWrappedOffset(p, m);
            soElement(newBuffer, pi + 1, second);
            soElement(newBuffer, pi, first);
            this.soNext(buffer, newBuffer);
            soElement(buffer, pi, SpscLinkedArrayQueue.HAS_NEXT);
            this.soProducerIndex(p + 2L);
        }
        return true;
    }
    
    static {
        MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
        HAS_NEXT = new Object();
    }
}
