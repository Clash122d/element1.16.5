// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import java.nio.ByteBuffer;

public class NettyByteBufferBody extends NettyDirectBody
{
    private final ByteBuffer bb;
    private final CharSequence contentTypeOverride;
    private final long length;
    
    public NettyByteBufferBody(final ByteBuffer bb) {
        this(bb, null);
    }
    
    public NettyByteBufferBody(final ByteBuffer bb, final CharSequence contentTypeOverride) {
        this.bb = bb;
        this.length = bb.remaining();
        bb.mark();
        this.contentTypeOverride = contentTypeOverride;
    }
    
    @Override
    public long getContentLength() {
        return this.length;
    }
    
    @Override
    public CharSequence getContentTypeOverride() {
        return this.contentTypeOverride;
    }
    
    @Override
    public ByteBuf byteBuf() {
        this.bb.reset();
        return Unpooled.wrappedBuffer(this.bb);
    }
}
