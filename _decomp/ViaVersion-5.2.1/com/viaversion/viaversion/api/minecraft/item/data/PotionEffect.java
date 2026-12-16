// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record PotionEffect(int effect, PotionEffectData effectData) {
    public static final Type<PotionEffect> TYPE;
    public static final Type<PotionEffect[]> ARRAY_TYPE;
    
    static {
        TYPE = new Type<PotionEffect>() {
            @Override
            public PotionEffect read(final ByteBuf buffer) {
                final int effect = Types.VAR_INT.readPrimitive(buffer);
                final PotionEffectData effectData = PotionEffectData.TYPE.read(buffer);
                return new PotionEffect(effect, effectData);
            }
            
            @Override
            public void write(final ByteBuf buffer, final PotionEffect value) {
                Types.VAR_INT.writePrimitive(buffer, value.effect);
                PotionEffectData.TYPE.write(buffer, value.effectData);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)PotionEffect.TYPE);
    }
}
