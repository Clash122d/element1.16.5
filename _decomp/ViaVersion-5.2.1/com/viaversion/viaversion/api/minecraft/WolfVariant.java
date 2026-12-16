// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.types.misc.HolderType;

record WolfVariant(String wildTexture, String tameTexture, String angryTexture, HolderSet biomes) {
    public static HolderType<WolfVariant> TYPE;
    
    static {
        WolfVariant.TYPE = new HolderType<WolfVariant>() {
            @Override
            public WolfVariant readDirect(final ByteBuf buffer) {
                final String wildTexture = Types.STRING.read(buffer);
                final String tameTexture = Types.STRING.read(buffer);
                final String angryTexture = Types.STRING.read(buffer);
                final HolderSet biomes = Types.HOLDER_SET.read(buffer);
                return new WolfVariant(wildTexture, tameTexture, angryTexture, biomes);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final WolfVariant variant) {
                Types.STRING.write(buffer, variant.wildTexture());
                Types.STRING.write(buffer, variant.tameTexture());
                Types.STRING.write(buffer, variant.angryTexture());
                Types.HOLDER_SET.write(buffer, variant.biomes());
            }
        };
    }
}
