// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import java.util.function.Function;
import com.viaversion.viaversion.api.type.Type;

record UseCooldown(float seconds, String cooldownGroup) {
    public static final Type<UseCooldown> TYPE;
    
    public UseCooldown rewrite(final Function<String, String> idRewriter) {
        if (this.cooldownGroup == null) {
            return this;
        }
        final String mappedCooldownGroup = idRewriter.apply(this.cooldownGroup);
        return new UseCooldown(this.seconds, mappedCooldownGroup);
    }
    
    static {
        TYPE = new Type<UseCooldown>() {
            @Override
            public UseCooldown read(final ByteBuf buffer) {
                final float seconds = buffer.readFloat();
                final String cooldownGroup = Types.OPTIONAL_STRING.read(buffer);
                return new UseCooldown(seconds, cooldownGroup);
            }
            
            @Override
            public void write(final ByteBuf buffer, final UseCooldown value) {
                buffer.writeFloat(value.seconds());
                Types.OPTIONAL_STRING.write(buffer, value.cooldownGroup());
            }
        };
    }
}
