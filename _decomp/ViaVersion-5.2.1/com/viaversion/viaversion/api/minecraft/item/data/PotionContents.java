// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record PotionContents(Integer potion, Integer customColor, PotionEffect[] customEffects, String customName) {
    public static final Type<PotionContents> TYPE1_20_5;
    public static final Type<PotionContents> TYPE1_21_2;
    
    public PotionContents(final Integer potion, final Integer customColor, final PotionEffect[] customEffects) {
        this(potion, customColor, customEffects, null);
    }
    
    static {
        TYPE1_20_5 = new Type<PotionContents>() {
            @Override
            public PotionContents read(final ByteBuf buffer) {
                final Integer potion = buffer.readBoolean() ? Integer.valueOf(Types.VAR_INT.readPrimitive(buffer)) : null;
                final Integer customColor = buffer.readBoolean() ? Integer.valueOf(buffer.readInt()) : null;
                final PotionEffect[] customEffects = PotionEffect.ARRAY_TYPE.read(buffer);
                return new PotionContents(potion, customColor, customEffects, null);
            }
            
            @Override
            public void write(final ByteBuf buffer, final PotionContents value) {
                buffer.writeBoolean(value.potion != null);
                if (value.potion != null) {
                    Types.VAR_INT.writePrimitive(buffer, value.potion);
                }
                buffer.writeBoolean(value.customColor != null);
                if (value.customColor != null) {
                    buffer.writeInt((int)value.customColor);
                }
                PotionEffect.ARRAY_TYPE.write(buffer, value.customEffects);
            }
        };
        TYPE1_21_2 = new Type<PotionContents>() {
            @Override
            public PotionContents read(final ByteBuf buffer) {
                final Integer potion = buffer.readBoolean() ? Integer.valueOf(Types.VAR_INT.readPrimitive(buffer)) : null;
                final Integer customColor = buffer.readBoolean() ? Integer.valueOf(buffer.readInt()) : null;
                final PotionEffect[] customEffects = PotionEffect.ARRAY_TYPE.read(buffer);
                final String customName = Types.OPTIONAL_STRING.read(buffer);
                return new PotionContents(potion, customColor, customEffects, customName);
            }
            
            @Override
            public void write(final ByteBuf buffer, final PotionContents value) {
                buffer.writeBoolean(value.potion != null);
                if (value.potion != null) {
                    Types.VAR_INT.writePrimitive(buffer, value.potion);
                }
                buffer.writeBoolean(value.customColor != null);
                if (value.customColor != null) {
                    buffer.writeInt((int)value.customColor);
                }
                PotionEffect.ARRAY_TYPE.write(buffer, value.customEffects);
                Types.OPTIONAL_STRING.write(buffer, value.customName);
            }
        };
    }
}
