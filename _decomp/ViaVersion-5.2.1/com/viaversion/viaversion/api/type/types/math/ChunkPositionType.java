// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.math;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import com.viaversion.viaversion.api.type.Type;

public class ChunkPositionType extends Type<ChunkPosition>
{
    public ChunkPositionType() {
        super(ChunkPosition.class);
    }
    
    @Override
    public ChunkPosition read(final ByteBuf buffer) {
        final long chunkKey = Types.LONG.readPrimitive(buffer);
        return new ChunkPosition(chunkKey);
    }
    
    @Override
    public void write(final ByteBuf buffer, final ChunkPosition chunkPosition) {
        Types.LONG.writePrimitive(buffer, chunkPosition.chunkKey());
    }
}
