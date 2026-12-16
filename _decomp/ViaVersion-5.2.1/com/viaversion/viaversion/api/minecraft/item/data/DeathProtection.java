// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record DeathProtection(Consumable1_21_2.ConsumeEffect<?>[] deathEffects) {
    public static final Type<DeathProtection> TYPE;
    
    static {
        TYPE = new Type<DeathProtection>() {
            @Override
            public DeathProtection read(final ByteBuf buffer) {
                final Consumable1_21_2.ConsumeEffect<?>[] deathEffects = Consumable1_21_2.ConsumeEffect.ARRAY_TYPE.read(buffer);
                return new DeathProtection(deathEffects);
            }
            
            @Override
            public void write(final ByteBuf buffer, final DeathProtection value) {
                Consumable1_21_2.ConsumeEffect.ARRAY_TYPE.write(buffer, value.deathEffects);
            }
        };
    }
}
