// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

public class FixedByteArrayType extends Type<byte[]>
{
    private final int arrayLength;
    
    public FixedByteArrayType(final int arrayLength) {
        super(byte[].class);
        this.arrayLength = arrayLength;
    }
    
    @Override
    public byte[] read(final ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < this.arrayLength) {
            throw new RuntimeException("Readable bytes does not match expected!");
        }
        final byte[] byteArray = new byte[this.arrayLength];
        byteBuf.readBytes(byteArray);
        return byteArray;
    }
    
    @Override
    public void write(final ByteBuf byteBuf, final byte[] bytes) {
        byteBuf.writeBytes(bytes);
    }
}
