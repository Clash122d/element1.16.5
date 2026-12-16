// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.request.body;

import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;

public class NettyByteArrayBody extends NettyDirectBody
{
    private final byte[] bytes;
    
    public NettyByteArrayBody(final byte[] bytes) {
        this.bytes = bytes;
    }
    
    @Override
    public long getContentLength() {
        return this.bytes.length;
    }
    
    @Override
    public ByteBuf byteBuf() {
        return Unpooled.wrappedBuffer(this.bytes);
    }
}
