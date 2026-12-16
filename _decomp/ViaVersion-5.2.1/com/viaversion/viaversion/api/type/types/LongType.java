// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.TypeConverter;
import com.viaversion.viaversion.api.type.Type;

public class LongType extends Type<Long> implements TypeConverter<Long>
{
    public LongType() {
        super(Long.class);
    }
    
    @Deprecated
    @Override
    public Long read(final ByteBuf buffer) {
        return buffer.readLong();
    }
    
    @Deprecated
    @Override
    public void write(final ByteBuf buffer, final Long object) {
        buffer.writeLong((long)object);
    }
    
    @Override
    public Long from(final Object o) {
        if (o instanceof final Number number) {
            return number.longValue();
        }
        if (o instanceof final Boolean boo) {
            return (long)(((boolean)boo) ? 1 : 0);
        }
        throw new UnsupportedOperationException();
    }
    
    public long readPrimitive(final ByteBuf buffer) {
        return buffer.readLong();
    }
    
    public void writePrimitive(final ByteBuf buffer, final long object) {
        buffer.writeLong(object);
    }
}
