// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty;

import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.util.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;

public class EagerResponseBodyPart extends HttpResponseBodyPart
{
    private final byte[] bytes;
    
    public EagerResponseBodyPart(final ByteBuf buf, final boolean last) {
        super(last);
        this.bytes = ByteBufUtils.byteBuf2Bytes(buf);
    }
    
    @Override
    public byte[] getBodyPartBytes() {
        return this.bytes;
    }
    
    @Override
    public int length() {
        return this.bytes.length;
    }
    
    @Override
    public ByteBuffer getBodyByteBuffer() {
        return ByteBuffer.wrap(this.bytes);
    }
}
