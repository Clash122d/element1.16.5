// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.types.misc.HolderType;
import com.viaversion.nbt.tag.Tag;

record PaintingVariant(int width, int height, String assetId, Tag title, Tag author) {
    public static HolderType<PaintingVariant> TYPE1_21;
    public static HolderType<PaintingVariant> TYPE1_21_2;
    
    public PaintingVariant(final int width, final int height, final String assetId) {
        this(width, height, assetId, null, null);
    }
    
    static {
        PaintingVariant.TYPE1_21 = new HolderType<PaintingVariant>() {
            @Override
            public PaintingVariant readDirect(final ByteBuf buffer) {
                final int width = Types.VAR_INT.readPrimitive(buffer);
                final int height = Types.VAR_INT.readPrimitive(buffer);
                final String assetId = Types.STRING.read(buffer);
                return new PaintingVariant(width, height, assetId);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final PaintingVariant variant) {
                Types.VAR_INT.writePrimitive(buffer, variant.width());
                Types.VAR_INT.writePrimitive(buffer, variant.height());
                Types.STRING.write(buffer, variant.assetId());
            }
        };
        PaintingVariant.TYPE1_21_2 = new HolderType<PaintingVariant>() {
            @Override
            public PaintingVariant readDirect(final ByteBuf buffer) {
                final int width = Types.VAR_INT.readPrimitive(buffer);
                final int height = Types.VAR_INT.readPrimitive(buffer);
                final String assetId = Types.STRING.read(buffer);
                final Tag title = Types.OPTIONAL_TAG.read(buffer);
                final Tag author = Types.OPTIONAL_TAG.read(buffer);
                return new PaintingVariant(width, height, assetId, title, author);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final PaintingVariant variant) {
                Types.VAR_INT.writePrimitive(buffer, variant.width());
                Types.VAR_INT.writePrimitive(buffer, variant.height());
                Types.STRING.write(buffer, variant.assetId());
                Types.OPTIONAL_TAG.write(buffer, variant.title());
                Types.OPTIONAL_TAG.write(buffer, variant.author());
            }
        };
    }
}
