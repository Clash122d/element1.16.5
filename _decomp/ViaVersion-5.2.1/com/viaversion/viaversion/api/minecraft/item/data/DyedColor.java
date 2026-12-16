// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record DyedColor(int rgb, boolean showInTooltip) {
    public static final Type<DyedColor> TYPE;
    
    static {
        TYPE = new Type<DyedColor>() {
            @Override
            public DyedColor read(final ByteBuf buffer) {
                final int rgb = buffer.readInt();
                final boolean showInTooltip = buffer.readBoolean();
                return new DyedColor(rgb, showInTooltip);
            }
            
            @Override
            public void write(final ByteBuf buffer, final DyedColor value) {
                buffer.writeInt(value.rgb);
                buffer.writeBoolean(value.showInTooltip);
            }
        };
    }
}
