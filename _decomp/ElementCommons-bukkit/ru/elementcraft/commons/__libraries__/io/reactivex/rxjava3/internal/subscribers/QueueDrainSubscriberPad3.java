// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import java.util.concurrent.atomic.AtomicLong;

class QueueDrainSubscriberPad3 extends QueueDrainSubscriberPad2
{
    final AtomicLong requested;
    
    QueueDrainSubscriberPad3() {
        this.requested = new AtomicLong();
    }
}
