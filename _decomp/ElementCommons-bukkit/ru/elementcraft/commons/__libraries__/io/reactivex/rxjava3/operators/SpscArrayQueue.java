// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements SimplePlainQueue<E>
{
    private static final long serialVersionUID = -1296597691183856449L;
    private static final Integer MAX_LOOK_AHEAD_STEP;
    final int mask;
    final AtomicLong producerIndex;
    long producerLookAhead;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    
    public SpscArrayQueue(final int capacity) {
        super(Pow2.roundToPowerOfTwo(capacity));
        this.mask = this.length() - 1;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        this.lookAheadStep = Math.min(capacity / 4, SpscArrayQueue.MAX_LOOK_AHEAD_STEP);
    }
    
    @Override
    public boolean offer(final E e) {
        if (null == e) {
            throw new NullPointerException("Null is not a valid element");
        }
        final int mask = this.mask;
        final long index = this.producerIndex.get();
        final int offset = this.calcElementOffset(index, mask);
        if (index >= this.producerLookAhead) {
            final int step = this.lookAheadStep;
            if (null == this.lvElement(this.calcElementOffset(index + step, mask))) {
                this.producerLookAhead = index + step;
            }
            else if (null != this.lvElement(offset)) {
                return false;
            }
        }
        this.soElement(offset, e);
        this.soProducerIndex(index + 1L);
        return true;
    }
    
    @Override
    public boolean offer(final E v1, final E v2) {
        return this.offer(v1) && this.offer(v2);
    }
    
    @Nullable
    @Override
    public E poll() {
        final long index = this.consumerIndex.get();
        final int offset = this.calcElementOffset(index);
        final E e = this.lvElement(offset);
        if (null == e) {
            return null;
        }
        this.soConsumerIndex(index + 1L);
        this.soElement(offset, null);
        return e;
    }
    
    @Override
    public boolean isEmpty() {
        return this.producerIndex.get() == this.consumerIndex.get();
    }
    
    void soProducerIndex(final long newIndex) {
        this.producerIndex.lazySet(newIndex);
    }
    
    void soConsumerIndex(final long newIndex) {
        this.consumerIndex.lazySet(newIndex);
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
    
    int calcElementOffset(final long index, final int mask) {
        return (int)index & mask;
    }
    
    int calcElementOffset(final long index) {
        return (int)index & this.mask;
    }
    
    void soElement(final int offset, final E value) {
        this.lazySet(offset, value);
    }
    
    E lvElement(final int offset) {
        return this.get(offset);
    }
    
    static {
        MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    }
}
