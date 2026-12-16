// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.block;

import com.viaversion.viaversion.api.minecraft.BlockChangeRecord1_16_2;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.BlockChangeRecord;
import com.viaversion.viaversion.api.type.Type;

public class VarLongBlockChangeRecordType extends Type<BlockChangeRecord>
{
    public VarLongBlockChangeRecordType() {
        super(BlockChangeRecord.class);
    }
    
    @Override
    public BlockChangeRecord read(final ByteBuf buffer) {
        final long data = Types.VAR_LONG.readPrimitive(buffer);
        final short position = (short)(data & 0xFFFL);
        return new BlockChangeRecord1_16_2(position >>> 8 & 0xF, position & 0xF, position >>> 4 & 0xF, (int)(data >>> 12));
    }
    
    @Override
    public void write(final ByteBuf buffer, final BlockChangeRecord object) {
        final short position = (short)(object.getSectionX() << 8 | object.getSectionZ() << 4 | object.getSectionY());
        Types.VAR_LONG.writePrimitive(buffer, (long)object.getBlockId() << 12 | (long)position);
    }
}
