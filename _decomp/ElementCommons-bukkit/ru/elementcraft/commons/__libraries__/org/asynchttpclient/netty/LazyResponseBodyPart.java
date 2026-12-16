// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.util.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;

public class LazyResponseBodyPart extends HttpResponseBodyPart
{
    private final ByteBuf buf;
    
    public LazyResponseBodyPart(final ByteBuf buf, final boolean last) {
        super(last);
        this.buf = buf;
    }
    
    public ByteBuf getBuf() {
        return this.buf;
    }
    
    @Override
    public int length() {
        return this.buf.readableBytes();
    }
    
    @Override
    public byte[] getBodyPartBytes() {
        return ByteBufUtils.byteBuf2Bytes(this.buf.duplicate());
    }
    
    @Override
    public ByteBuffer getBodyByteBuffer() {
        return this.buf.nioBuffer();
    }
}
