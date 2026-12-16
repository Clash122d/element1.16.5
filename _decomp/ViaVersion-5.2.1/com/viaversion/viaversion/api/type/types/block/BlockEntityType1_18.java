// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.block;

import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntityImpl;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import com.viaversion.viaversion.api.type.Type;

public class BlockEntityType1_18 extends Type<BlockEntity>
{
    public BlockEntityType1_18() {
        super(BlockEntity.class);
    }
    
    @Override
    public BlockEntity read(final ByteBuf buffer) {
        final byte xz = buffer.readByte();
        final short y = buffer.readShort();
        final int typeId = Types.VAR_INT.readPrimitive(buffer);
        final CompoundTag tag = Types.NAMED_COMPOUND_TAG.read(buffer);
        return new BlockEntityImpl(xz, y, typeId, tag);
    }
    
    @Override
    public void write(final ByteBuf buffer, final BlockEntity entity) {
        buffer.writeByte((int)entity.packedXZ());
        buffer.writeShort((int)entity.y());
        Types.VAR_INT.writePrimitive(buffer, entity.typeId());
        Types.NAMED_COMPOUND_TAG.write(buffer, entity.tag());
    }
}
