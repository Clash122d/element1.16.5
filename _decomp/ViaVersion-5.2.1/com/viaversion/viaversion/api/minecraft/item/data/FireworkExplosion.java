// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record FireworkExplosion(int shape, int[] colors, int[] fadeColors, boolean hasTrail, boolean hasTwinkle) {
    public static final Type<FireworkExplosion> TYPE;
    public static final Type<FireworkExplosion[]> ARRAY_TYPE;
    
    static {
        TYPE = new Type<FireworkExplosion>() {
            @Override
            public FireworkExplosion read(final ByteBuf buffer) {
                final int shape = Types.VAR_INT.readPrimitive(buffer);
                final int[] colors = Types.INT_ARRAY_PRIMITIVE.read(buffer);
                final int[] fadeColors = Types.INT_ARRAY_PRIMITIVE.read(buffer);
                final boolean hasTrail = buffer.readBoolean();
                final boolean hasTwinkle = buffer.readBoolean();
                return new FireworkExplosion(shape, colors, fadeColors, hasTrail, hasTwinkle);
            }
            
            @Override
            public void write(final ByteBuf buffer, final FireworkExplosion value) {
                Types.VAR_INT.writePrimitive(buffer, value.shape);
                Types.INT_ARRAY_PRIMITIVE.write(buffer, value.colors);
                Types.INT_ARRAY_PRIMITIVE.write(buffer, value.fadeColors);
                buffer.writeBoolean(value.hasTrail);
                buffer.writeBoolean(value.hasTwinkle);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)FireworkExplosion.TYPE);
    }
}
