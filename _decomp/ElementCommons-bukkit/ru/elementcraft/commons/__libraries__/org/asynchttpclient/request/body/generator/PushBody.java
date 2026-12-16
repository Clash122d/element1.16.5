// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import io.netty.buffer.ByteBuf;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;

public final class PushBody implements Body
{
    private final Queue<BodyChunk> queue;
    private BodyState state;
    
    public PushBody(final Queue<BodyChunk> queue) {
        this.state = BodyState.CONTINUE;
        this.queue = queue;
    }
    
    @Override
    public long getContentLength() {
        return -1L;
    }
    
    @Override
    public BodyState transferTo(final ByteBuf target) {
        switch (this.state) {
            case CONTINUE: {
                return this.readNextChunk(target);
            }
            case STOP: {
                return BodyState.STOP;
            }
            default: {
                throw new IllegalStateException("Illegal process state.");
            }
        }
    }
    
    private BodyState readNextChunk(final ByteBuf target) {
        BodyState res = BodyState.SUSPEND;
        while (target.isWritable() && this.state != BodyState.STOP) {
            final BodyChunk nextChunk = this.queue.peek();
            if (nextChunk == null) {
                return res;
            }
            if (!nextChunk.buffer.isReadable() && !nextChunk.last) {
                this.queue.remove();
            }
            else {
                res = BodyState.CONTINUE;
                this.readChunk(target, nextChunk);
            }
        }
        return res;
    }
    
    private void readChunk(final ByteBuf target, final BodyChunk part) {
        target.writeBytes(part.buffer);
        if (!part.buffer.isReadable()) {
            if (part.last) {
                this.state = BodyState.STOP;
            }
            this.queue.remove();
        }
    }
    
    @Override
    public void close() {
    }
}
