// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;
import io.netty.buffer.ByteBuf;
import io.netty.handler.stream.ChunkedInput;

public class BodyChunkedInput implements ChunkedInput<ByteBuf>
{
    public static final int DEFAULT_CHUNK_SIZE = 8192;
    private final Body body;
    private final int chunkSize;
    private final long contentLength;
    private boolean endOfInput;
    private long progress;
    
    BodyChunkedInput(final Body body) {
        this.progress = 0L;
        this.body = Assertions.assertNotNull(body, "body");
        this.contentLength = body.getContentLength();
        if (this.contentLength <= 0L) {
            this.chunkSize = 8192;
        }
        else {
            this.chunkSize = (int)Math.min(this.contentLength, 8192L);
        }
    }
    
    @Deprecated
    public ByteBuf readChunk(final ChannelHandlerContext ctx) throws Exception {
        return this.readChunk(ctx.alloc());
    }
    
    public ByteBuf readChunk(final ByteBufAllocator alloc) throws Exception {
        if (this.endOfInput) {
            return null;
        }
        final ByteBuf buffer = alloc.buffer(this.chunkSize);
        final Body.BodyState state = this.body.transferTo(buffer);
        this.progress += buffer.writerIndex();
        switch (state) {
            case STOP: {
                this.endOfInput = true;
                return buffer;
            }
            case SUSPEND: {
                buffer.release();
                return null;
            }
            case CONTINUE: {
                return buffer;
            }
            default: {
                throw new IllegalStateException("Unknown state: " + state);
            }
        }
    }
    
    public boolean isEndOfInput() {
        return this.endOfInput;
    }
    
    public void close() throws Exception {
        this.body.close();
    }
    
    public long length() {
        return this.contentLength;
    }
    
    public long progress() {
        return this.progress;
    }
}
