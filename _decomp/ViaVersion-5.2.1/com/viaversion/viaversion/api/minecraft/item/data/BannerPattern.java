// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.types.misc.HolderType;

record BannerPattern(String assetId, String translationKey) {
    public static final HolderType<BannerPattern> TYPE;
    
    static {
        TYPE = new HolderType<BannerPattern>() {
            @Override
            public BannerPattern readDirect(final ByteBuf buffer) {
                final String assetId = Types.STRING.read(buffer);
                final String translationKey = Types.STRING.read(buffer);
                return new BannerPattern(assetId, translationKey);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final BannerPattern value) {
                Types.STRING.write(buffer, value.assetId);
                Types.STRING.write(buffer, value.translationKey);
            }
        };
    }
}
