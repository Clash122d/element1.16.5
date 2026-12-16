// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

public class LongArrayType extends Type<long[]>
{
    public LongArrayType() {
        super(long[].class);
    }
    
    @Override
    public long[] read(final ByteBuf buffer) {
        final int length = Types.VAR_INT.readPrimitive(buffer);
        final long[] array = new long[length];
        for (int i = 0; i < array.length; ++i) {
            array[i] = buffer.readLong();
        }
        return array;
    }
    
    @Override
    public void write(final ByteBuf buffer, final long[] object) {
        Types.VAR_INT.writePrimitive(buffer, object.length);
        for (final long l : object) {
            buffer.writeLong(l);
        }
    }
}
