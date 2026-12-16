// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.math;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.OptionalType;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.type.Type;

public class BlockPositionType1_14 extends Type<BlockPosition>
{
    public BlockPositionType1_14() {
        super(BlockPosition.class);
    }
    
    @Override
    public BlockPosition read(final ByteBuf buffer) {
        final long val = buffer.readLong();
        final long x = val >> 38;
        final long y = val << 52 >> 52;
        final long z = val << 26 >> 38;
        return new BlockPosition((int)x, (int)y, (int)z);
    }
    
    @Override
    public void write(final ByteBuf buffer, final BlockPosition object) {
        buffer.writeLong(((long)object.x() & 0x3FFFFFFL) << 38 | (long)(object.y() & 0xFFF) | ((long)object.z() & 0x3FFFFFFL) << 12);
    }
    
    public static final class OptionalBlockPositionType extends OptionalType<BlockPosition>
    {
        public OptionalBlockPositionType() {
            super(Types.BLOCK_POSITION1_14);
        }
    }
}
