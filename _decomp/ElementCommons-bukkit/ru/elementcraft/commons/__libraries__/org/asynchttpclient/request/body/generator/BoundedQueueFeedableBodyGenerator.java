// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public final class BoundedQueueFeedableBodyGenerator extends QueueBasedFeedableBodyGenerator<BlockingQueue<BodyChunk>>
{
    public BoundedQueueFeedableBodyGenerator(final int capacity) {
        super(new ArrayBlockingQueue(capacity, true));
    }
    
    @Override
    protected boolean offer(final BodyChunk chunk) throws InterruptedException {
        return ((BlockingQueue)this.queue).offer(chunk);
    }
}
