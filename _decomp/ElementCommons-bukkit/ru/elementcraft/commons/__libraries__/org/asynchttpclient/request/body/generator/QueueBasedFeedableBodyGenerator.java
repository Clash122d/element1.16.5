// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;
import java.util.Queue;

public abstract class QueueBasedFeedableBodyGenerator<T extends Queue<BodyChunk>> implements FeedableBodyGenerator
{
    protected final T queue;
    private FeedListener listener;
    
    public QueueBasedFeedableBodyGenerator(final T queue) {
        this.queue = queue;
    }
    
    @Override
    public Body createBody() {
        return new PushBody(this.queue);
    }
    
    protected abstract boolean offer(final BodyChunk p0) throws Exception;
    
    @Override
    public boolean feed(final ByteBuf buffer, final boolean isLast) throws Exception {
        final boolean offered = this.offer(new BodyChunk(buffer, isLast));
        if (offered && this.listener != null) {
            this.listener.onContentAdded();
        }
        return offered;
    }
    
    @Override
    public void setListener(final FeedListener listener) {
        this.listener = listener;
    }
}
