// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.chunk;

import java.util.List;
import com.viaversion.viaversion.api.minecraft.chunks.BaseChunk;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import com.viaversion.viaversion.api.type.types.version.Types1_16;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.Type;

public class ChunkType1_16 extends Type<Chunk>
{
    public static final Type<Chunk> TYPE;
    private static final CompoundTag[] EMPTY_COMPOUNDS;
    
    public ChunkType1_16() {
        super(Chunk.class);
    }
    
    @Override
    public Chunk read(final ByteBuf input) {
        final int chunkX = input.readInt();
        final int chunkZ = input.readInt();
        final boolean fullChunk = input.readBoolean();
        final boolean ignoreOldLightData = input.readBoolean();
        final int primaryBitmask = Types.VAR_INT.readPrimitive(input);
        final CompoundTag heightMap = Types.NAMED_COMPOUND_TAG.read(input);
        final int[] biomeData = (int[])(fullChunk ? new int[1024] : null);
        if (fullChunk) {
            for (int i = 0; i < 1024; ++i) {
                biomeData[i] = input.readInt();
            }
        }
        final ByteBuf data = input.readSlice(Types.VAR_INT.readPrimitive(input));
        final ChunkSection[] sections = new ChunkSection[16];
        for (int j = 0; j < 16; ++j) {
            if ((primaryBitmask & 1 << j) != 0x0) {
                final short nonAirBlocksCount = data.readShort();
                final ChunkSection section = Types1_16.CHUNK_SECTION.read(data);
                section.setNonAirBlocksCount(nonAirBlocksCount);
                sections[j] = section;
            }
        }
        final List<CompoundTag> nbtData = new ArrayList<CompoundTag>(Arrays.asList((CompoundTag[])Types.NAMED_COMPOUND_TAG_ARRAY.read(input)));
        return new BaseChunk(chunkX, chunkZ, fullChunk, ignoreOldLightData, primaryBitmask, sections, biomeData, heightMap, nbtData);
    }
    
    @Override
    public void write(final ByteBuf output, final Chunk chunk) {
        output.writeInt(chunk.getX());
        output.writeInt(chunk.getZ());
        output.writeBoolean(chunk.isFullChunk());
        output.writeBoolean(chunk.isIgnoreOldLightData());
        Types.VAR_INT.writePrimitive(output, chunk.getBitmask());
        Types.NAMED_COMPOUND_TAG.write(output, chunk.getHeightMap());
        if (chunk.isBiomeData()) {
            for (final int value : chunk.getBiomeData()) {
                output.writeInt(value);
            }
        }
        final ByteBuf buf = output.alloc().buffer();
        try {
            for (int i = 0; i < 16; ++i) {
                final ChunkSection section = chunk.getSections()[i];
                if (section != null) {
                    buf.writeShort(section.getNonAirBlocksCount());
                    Types1_16.CHUNK_SECTION.write(buf, section);
                }
            }
            buf.readerIndex(0);
            Types.VAR_INT.writePrimitive(output, buf.readableBytes());
            output.writeBytes(buf);
        }
        finally {
            buf.release();
        }
        Types.NAMED_COMPOUND_TAG_ARRAY.write(output, chunk.getBlockEntities().toArray(ChunkType1_16.EMPTY_COMPOUNDS));
    }
    
    static {
        TYPE = new ChunkType1_16();
        EMPTY_COMPOUNDS = new CompoundTag[0];
    }
}
