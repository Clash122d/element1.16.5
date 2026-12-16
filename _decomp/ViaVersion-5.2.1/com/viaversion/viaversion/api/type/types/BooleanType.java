// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.OptionalType;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.TypeConverter;
import com.viaversion.viaversion.api.type.Type;

public class BooleanType extends Type<Boolean> implements TypeConverter<Boolean>
{
    public BooleanType() {
        super(Boolean.class);
    }
    
    @Override
    public Boolean read(final ByteBuf buffer) {
        return buffer.readBoolean();
    }
    
    @Override
    public void write(final ByteBuf buffer, final Boolean object) {
        buffer.writeBoolean((boolean)object);
    }
    
    @Override
    public Boolean from(final Object o) {
        if (o instanceof final Number number) {
            return number.intValue() == 1;
        }
        return (Boolean)o;
    }
    
    public static final class OptionalBooleanType extends OptionalType<Boolean>
    {
        public OptionalBooleanType() {
            super(Types.BOOLEAN);
        }
    }
}
