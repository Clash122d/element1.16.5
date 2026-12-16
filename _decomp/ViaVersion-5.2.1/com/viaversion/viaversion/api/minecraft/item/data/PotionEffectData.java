// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record PotionEffectData(int amplifier, int duration, boolean ambient, boolean showParticles, boolean showIcon, PotionEffectData hiddenEffect) {
    public static final Type<PotionEffectData> TYPE;
    public static final Type<PotionEffectData> OPTIONAL_TYPE;
    
    static {
        TYPE = new Type<PotionEffectData>() {
            @Override
            public PotionEffectData read(final ByteBuf buffer) {
                final int amplifier = Types.VAR_INT.readPrimitive(buffer);
                final int duration = Types.VAR_INT.readPrimitive(buffer);
                final boolean ambient = buffer.readBoolean();
                final boolean showParticles = buffer.readBoolean();
                final boolean showIcon = buffer.readBoolean();
                final PotionEffectData hiddenEffect = PotionEffectData.OPTIONAL_TYPE.read(buffer);
                return new PotionEffectData(amplifier, duration, ambient, showParticles, showIcon, hiddenEffect);
            }
            
            @Override
            public void write(final ByteBuf buffer, final PotionEffectData value) {
                Types.VAR_INT.writePrimitive(buffer, value.amplifier);
                Types.VAR_INT.writePrimitive(buffer, value.duration);
                buffer.writeBoolean(value.ambient);
                buffer.writeBoolean(value.showParticles);
                buffer.writeBoolean(value.showIcon);
                PotionEffectData.OPTIONAL_TYPE.write(buffer, value.hiddenEffect);
            }
        };
        OPTIONAL_TYPE = new OptionalType<PotionEffectData>() {};
    }
}
