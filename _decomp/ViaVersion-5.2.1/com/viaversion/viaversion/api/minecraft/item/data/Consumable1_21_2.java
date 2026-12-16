// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.Holder;

record Consumable1_21_2(float consumeSeconds, int animationType, Holder<SoundEvent> sound, boolean hasConsumeParticles, ConsumeEffect<?>[] consumeEffects) {
    public static final Type<?>[] EFFECT_TYPES;
    public static final Type<Consumable1_21_2> TYPE;
    
    static {
        EFFECT_TYPES = new Type[] { ApplyStatusEffects.TYPE, Types.HOLDER_SET, Types.EMPTY, Types.FLOAT, Types.SOUND_EVENT };
        TYPE = new Type<Consumable1_21_2>() {
            @Override
            public Consumable1_21_2 read(final ByteBuf buffer) {
                final float consumeSeconds = buffer.readFloat();
                final int animationType = Types.VAR_INT.readPrimitive(buffer);
                final Holder<SoundEvent> sound = Types.SOUND_EVENT.read(buffer);
                final boolean hasConsumeParticles = buffer.readBoolean();
                final ConsumeEffect<?>[] consumeEffects = ConsumeEffect.ARRAY_TYPE.read(buffer);
                return new Consumable1_21_2(consumeSeconds, animationType, sound, hasConsumeParticles, consumeEffects);
            }
            
            @Override
            public void write(final ByteBuf buffer, final Consumable1_21_2 value) {
                buffer.writeFloat(value.consumeSeconds);
                Types.VAR_INT.writePrimitive(buffer, value.animationType);
                Types.SOUND_EVENT.write(buffer, value.sound);
                buffer.writeBoolean(value.hasConsumeParticles);
                ConsumeEffect.ARRAY_TYPE.write(buffer, value.consumeEffects);
            }
        };
    }
    
    record ConsumeEffect<T>(int id, Type<T> type, T value) {
        public static final Type<ConsumeEffect<?>> TYPE;
        public static final Type<ConsumeEffect<?>[]> ARRAY_TYPE;
        
        static <T> ConsumeEffect<T> of(final int id, final Type<T> type, final Object value) {
            return new ConsumeEffect<T>(id, type, (T)value);
        }
        
        void writeValue(final ByteBuf buf) {
            this.type.write(buf, this.value);
        }
        
        static {
            TYPE = new Type<ConsumeEffect<?>>() {
                @Override
                public ConsumeEffect<?> read(final ByteBuf buffer) {
                    final int effectType = Types.VAR_INT.readPrimitive(buffer);
                    final Type<?> type = Consumable1_21_2.EFFECT_TYPES[effectType];
                    final Object value = type.read(buffer);
                    return ConsumeEffect.of(effectType, type, value);
                }
                
                @Override
                public void write(final ByteBuf buffer, final ConsumeEffect<?> value) {
                    Types.VAR_INT.writePrimitive(buffer, value.id);
                    value.writeValue(buffer);
                }
            };
            ARRAY_TYPE = new ArrayType((Type<Object>)ConsumeEffect.TYPE);
        }
    }
    
    record ApplyStatusEffects(PotionEffect[] effects, float probability) {
        public static final Type<ApplyStatusEffects> TYPE;
        
        static {
            TYPE = new Type<ApplyStatusEffects>() {
                @Override
                public ApplyStatusEffects read(final ByteBuf buffer) {
                    final PotionEffect[] effects = PotionEffect.ARRAY_TYPE.read(buffer);
                    final float probability = buffer.readFloat();
                    return new ApplyStatusEffects(effects, probability);
                }
                
                @Override
                public void write(final ByteBuf buffer, final ApplyStatusEffects value) {
                    PotionEffect.ARRAY_TYPE.write(buffer, value.effects);
                    buffer.writeFloat(value.probability);
                }
            };
        }
    }
}
