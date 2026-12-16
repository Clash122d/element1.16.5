// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record SuspiciousStewEffect(int mobEffect, int duration) {
    public static final Type<SuspiciousStewEffect> TYPE;
    public static final Type<SuspiciousStewEffect[]> ARRAY_TYPE;
    
    static {
        TYPE = new Type<SuspiciousStewEffect>() {
            @Override
            public SuspiciousStewEffect read(final ByteBuf buffer) {
                final int effect = Types.VAR_INT.readPrimitive(buffer);
                final int duration = Types.VAR_INT.readPrimitive(buffer);
                return new SuspiciousStewEffect(effect, duration);
            }
            
            @Override
            public void write(final ByteBuf buffer, final SuspiciousStewEffect value) {
                Types.VAR_INT.writePrimitive(buffer, value.mobEffect);
                Types.VAR_INT.writePrimitive(buffer, value.duration);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)SuspiciousStewEffect.TYPE);
    }
}
