// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.TypeConverter;
import com.viaversion.viaversion.api.type.Type;

public class ShortType extends Type<Short> implements TypeConverter<Short>
{
    public ShortType() {
        super(Short.class);
    }
    
    public short readPrimitive(final ByteBuf buffer) {
        return buffer.readShort();
    }
    
    public void writePrimitive(final ByteBuf buffer, final short object) {
        buffer.writeShort((int)object);
    }
    
    @Deprecated
    @Override
    public Short read(final ByteBuf buffer) {
        return buffer.readShort();
    }
    
    @Deprecated
    @Override
    public void write(final ByteBuf buffer, final Short object) {
        buffer.writeShort((int)object);
    }
    
    @Override
    public Short from(final Object o) {
        if (o instanceof final Number number) {
            return number.shortValue();
        }
        if (o instanceof final Boolean boo) {
            return (short)(((boolean)boo) ? 1 : 0);
        }
        throw new UnsupportedOperationException();
    }
}
