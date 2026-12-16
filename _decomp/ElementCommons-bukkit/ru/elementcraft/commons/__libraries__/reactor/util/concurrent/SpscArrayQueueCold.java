// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceArray;

class SpscArrayQueueCold<T> extends AtomicReferenceArray<T>
{
    private static final long serialVersionUID = 8491797459632447132L;
    final int mask;
    
    public SpscArrayQueueCold(final int length) {
        super(length);
        this.mask = length - 1;
    }
}
