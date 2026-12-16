// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.Holder;

record BannerPatternLayer(Holder<BannerPattern> pattern, int dyeColor) {
    public static final Type<BannerPatternLayer> TYPE;
    public static final Type<BannerPatternLayer[]> ARRAY_TYPE;
    
    static {
        TYPE = new Type<BannerPatternLayer>() {
            @Override
            public BannerPatternLayer read(final ByteBuf buffer) {
                final Holder<BannerPattern> pattern = BannerPattern.TYPE.read(buffer);
                final int color = Types.VAR_INT.readPrimitive(buffer);
                return new BannerPatternLayer(pattern, color);
            }
            
            @Override
            public void write(final ByteBuf buffer, final BannerPatternLayer value) {
                BannerPattern.TYPE.write(buffer, value.pattern);
                Types.VAR_INT.writePrimitive(buffer, value.dyeColor);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)BannerPatternLayer.TYPE);
    }
}
