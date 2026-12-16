// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import java.util.List;

public class NettyCompositeByteArrayBody extends NettyDirectBody
{
    private final byte[][] bytes;
    private final long contentLength;
    
    public NettyCompositeByteArrayBody(final List<byte[]> bytes) {
        bytes.toArray(this.bytes = new byte[bytes.size()][]);
        long l = 0L;
        for (final byte[] b : bytes) {
            l += b.length;
        }
        this.contentLength = l;
    }
    
    @Override
    public long getContentLength() {
        return this.contentLength;
    }
    
    @Override
    public ByteBuf byteBuf() {
        return Unpooled.wrappedBuffer(this.bytes);
    }
}
