// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

public class RemainingBytesType extends Type<byte[]>
{
    private final int maxLength;
    
    public RemainingBytesType() {
        this(-1);
    }
    
    public RemainingBytesType(final int maxLength) {
        super(byte[].class);
        this.maxLength = maxLength;
    }
    
    @Override
    public byte[] read(final ByteBuf buffer) {
        final int bytes = buffer.readableBytes();
        if (this.maxLength != -1 && bytes > this.maxLength) {
            throw new RuntimeException("Remaining bytes cannot be longer than " + this.maxLength + " (got " + bytes);
        }
        final byte[] array = new byte[bytes];
        buffer.readBytes(array);
        return array;
    }
    
    @Override
    public void write(final ByteBuf buffer, final byte[] object) {
        if (this.maxLength != -1 && object.length > this.maxLength) {
            throw new RuntimeException("Remaining bytes cannot be longer than " + this.maxLength + " (got " + object.length);
        }
        buffer.writeBytes(object);
    }
}
