// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.block;

import com.viaversion.viaversion.api.minecraft.BlockChangeRecord1_8;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;
import com.viaversion.viaversion.api.type.Type;

public class BlockChangeRecordType extends Type<BlockChangeRecord>
{
    public BlockChangeRecordType() {
        super(BlockChangeRecord.class);
    }
    
    @Override
    public BlockChangeRecord read(final ByteBuf buffer) {
        final short position = Types.SHORT.readPrimitive(buffer);
        final int blockId = Types.VAR_INT.readPrimitive(buffer);
        return new BlockChangeRecord1_8(position >> 12 & 0xF, position & 0xFF, position >> 8 & 0xF, blockId);
    }
    
    @Override
    public void write(final ByteBuf buffer, final BlockChangeRecord object) {
        Types.SHORT.writePrimitive(buffer, (short)(object.getSectionX() << 12 | object.getSectionZ() << 8 | object.getY()));
        Types.VAR_INT.writePrimitive(buffer, object.getBlockId());
    }
}
