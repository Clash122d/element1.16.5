// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.concurrent;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

class SpscArrayQueueProducer<T> extends SpscArrayQueueP1<T>
{
    private static final long serialVersionUID = 1657408315616277653L;
    volatile long producerIndex;
    static final AtomicLongFieldUpdater<SpscArrayQueueProducer> PRODUCER_INDEX;
    
    SpscArrayQueueProducer(final int length) {
        super(length);
    }
    
    static {
        PRODUCER_INDEX = AtomicLongFieldUpdater.newUpdater(SpscArrayQueueProducer.class, "producerIndex");
    }
}
