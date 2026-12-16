// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record Unbreakable(boolean showInTooltip) {
    public static final Type<Unbreakable> TYPE;
    
    static {
        TYPE = new Type<Unbreakable>() {
            @Override
            public Unbreakable read(final ByteBuf buffer) {
                return new Unbreakable(buffer.readBoolean());
            }
            
            @Override
            public void write(final ByteBuf buffer, final Unbreakable value) {
                buffer.writeBoolean(value.showInTooltip());
            }
        };
    }
}
