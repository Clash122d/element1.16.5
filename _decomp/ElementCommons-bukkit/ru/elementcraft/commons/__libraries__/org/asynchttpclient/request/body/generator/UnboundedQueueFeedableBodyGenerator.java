// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import java.util.concurrent.ConcurrentLinkedQueue;

public final class UnboundedQueueFeedableBodyGenerator extends QueueBasedFeedableBodyGenerator<ConcurrentLinkedQueue<BodyChunk>>
{
    public UnboundedQueueFeedableBodyGenerator() {
        super(new ConcurrentLinkedQueue());
    }
    
    @Override
    protected boolean offer(final BodyChunk chunk) {
        return ((ConcurrentLinkedQueue)this.queue).offer(chunk);
    }
}
