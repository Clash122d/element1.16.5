// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record Fireworks(int flightDuration, FireworkExplosion[] explosions) {
    public static final Type<Fireworks> TYPE;
    
    static {
        TYPE = new Type<Fireworks>() {
            @Override
            public Fireworks read(final ByteBuf buffer) {
                final int flightDuration = Types.VAR_INT.readPrimitive(buffer);
                final FireworkExplosion[] explosions = FireworkExplosion.ARRAY_TYPE.read(buffer);
                return new Fireworks(flightDuration, explosions);
            }
            
            @Override
            public void write(final ByteBuf buffer, final Fireworks value) {
                Types.VAR_INT.writePrimitive(buffer, value.flightDuration);
                FireworkExplosion.ARRAY_TYPE.write(buffer, value.explosions);
            }
        };
    }
}
