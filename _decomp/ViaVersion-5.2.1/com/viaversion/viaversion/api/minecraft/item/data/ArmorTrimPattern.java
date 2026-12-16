// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.types.misc.HolderType;
import com.viaversion.nbt.tag.Tag;

record ArmorTrimPattern(String assetName, int itemId, Tag description, boolean decal) {
    public static final HolderType<ArmorTrimPattern> TYPE;
    
    public ArmorTrimPattern rewrite(final Int2IntFunction idRewriteFunction) {
        return new ArmorTrimPattern(this.assetName, idRewriteFunction.applyAsInt(this.itemId), this.description, this.decal);
    }
    
    static {
        TYPE = new HolderType<ArmorTrimPattern>() {
            @Override
            public ArmorTrimPattern readDirect(final ByteBuf buffer) {
                final String assetName = Types.STRING.read(buffer);
                final int itemId = Types.VAR_INT.readPrimitive(buffer);
                final Tag description = Types.TAG.read(buffer);
                final boolean decal = buffer.readBoolean();
                return new ArmorTrimPattern(assetName, itemId, description, decal);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final ArmorTrimPattern value) {
                Types.STRING.write(buffer, value.assetName());
                Types.VAR_INT.writePrimitive(buffer, value.itemId());
                Types.TAG.write(buffer, value.description());
                buffer.writeBoolean(value.decal());
            }
        };
    }
}
