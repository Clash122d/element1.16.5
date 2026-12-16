// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.TypeConverter;
import com.viaversion.viaversion.api.type.Type;

public class IntType extends Type<Integer> implements TypeConverter<Integer>
{
    public IntType() {
        super(Integer.class);
    }
    
    @Override
    public Integer read(final ByteBuf buffer) {
        return buffer.readInt();
    }
    
    public int readPrimitive(final ByteBuf buffer) {
        return buffer.readInt();
    }
    
    @Override
    public void write(final ByteBuf buffer, final Integer object) {
        buffer.writeInt((int)object);
    }
    
    public void writePrimitive(final ByteBuf buffer, final int object) {
        buffer.writeInt(object);
    }
    
    @Override
    public Integer from(final Object o) {
        if (o instanceof final Number number) {
            return number.intValue();
        }
        if (o instanceof final Boolean boo) {
            return ((boolean)boo) ? 1 : 0;
        }
        throw new UnsupportedOperationException();
    }
}
