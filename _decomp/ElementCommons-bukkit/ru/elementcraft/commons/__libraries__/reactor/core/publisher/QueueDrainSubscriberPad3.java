// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

class QueueDrainSubscriberPad3 extends QueueDrainSubscriberPad2
{
    static final AtomicLongFieldUpdater<QueueDrainSubscriberPad3> REQUESTED;
    volatile long requested;
    
    static {
        REQUESTED = AtomicLongFieldUpdater.newUpdater(QueueDrainSubscriberPad3.class, "requested");
    }
}
