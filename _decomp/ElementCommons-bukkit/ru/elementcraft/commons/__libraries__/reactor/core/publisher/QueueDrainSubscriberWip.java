// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicInteger;

class QueueDrainSubscriberWip extends QueueDrainSubscriberPad0
{
    final AtomicInteger wip;
    
    QueueDrainSubscriberWip() {
        this.wip = new AtomicInteger();
    }
}
