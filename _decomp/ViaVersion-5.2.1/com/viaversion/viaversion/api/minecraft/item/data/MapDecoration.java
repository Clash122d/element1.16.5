// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record MapDecoration(String type, double x, double z, float rotation) {
    public static final Type<MapDecoration> TYPE;
    
    static {
        TYPE = new Type<MapDecoration>() {
            @Override
            public MapDecoration read(final ByteBuf buffer) {
                final String type = Types.STRING.read(buffer);
                final double x = Types.DOUBLE.readPrimitive(buffer);
                final double z = Types.DOUBLE.readPrimitive(buffer);
                final float rotation = Types.FLOAT.readPrimitive(buffer);
                return new MapDecoration(type, x, z, rotation);
            }
            
            @Override
            public void write(final ByteBuf buffer, final MapDecoration value) {
                Types.STRING.write(buffer, value.type);
                buffer.writeDouble(value.x);
                buffer.writeDouble(value.z);
                buffer.writeFloat(value.rotation);
            }
        };
    }
}
