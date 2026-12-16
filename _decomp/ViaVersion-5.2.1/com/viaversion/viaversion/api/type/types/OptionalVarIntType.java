// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

public class OptionalVarIntType extends Type<Integer>
{
    public OptionalVarIntType() {
        super(Integer.class);
    }
    
    @Override
    public Integer read(final ByteBuf buffer) {
        final int value = Types.VAR_INT.readPrimitive(buffer);
        return (value == 0) ? null : Integer.valueOf(value - 1);
    }
    
    @Override
    public void write(final ByteBuf buffer, final Integer object) {
        if (object == null) {
            Types.VAR_INT.writePrimitive(buffer, 0);
        }
        else {
            Types.VAR_INT.writePrimitive(buffer, object + 1);
        }
    }
}
