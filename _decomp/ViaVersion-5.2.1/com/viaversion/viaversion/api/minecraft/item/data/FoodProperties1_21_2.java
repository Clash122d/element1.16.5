// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record FoodProperties1_21_2(int nutrition, float saturationModifier, boolean canAlwaysEat) {
    public static final Type<FoodProperties1_21_2> TYPE;
    
    static {
        TYPE = new Type<FoodProperties1_21_2>() {
            @Override
            public FoodProperties1_21_2 read(final ByteBuf buffer) {
                final int nutrition = Types.VAR_INT.readPrimitive(buffer);
                final float saturationModifier = buffer.readFloat();
                final boolean canAlwaysEat = buffer.readBoolean();
                return new FoodProperties1_21_2(nutrition, saturationModifier, canAlwaysEat);
            }
            
            @Override
            public void write(final ByteBuf buffer, final FoodProperties1_21_2 value) {
                Types.VAR_INT.writePrimitive(buffer, value.nutrition);
                buffer.writeFloat(value.saturationModifier);
                buffer.writeBoolean(value.canAlwaysEat);
            }
        };
    }
}
