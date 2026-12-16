// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record DamageResistant(String typesTagKey) {
    public static final Type<DamageResistant> TYPE;
    
    static {
        TYPE = new Type<DamageResistant>() {
            @Override
            public DamageResistant read(final ByteBuf buffer) {
                final String typesTagKey = Types.STRING.read(buffer);
                return new DamageResistant(typesTagKey);
            }
            
            @Override
            public void write(final ByteBuf buffer, final DamageResistant value) {
                Types.STRING.write(buffer, value.typesTagKey());
            }
        };
    }
}
