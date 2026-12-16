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
import java.util.BitSet;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.google.common.base.Preconditions;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.Type;

public final class ChunkType1_17 extends Type<Chunk>
{
    private static final CompoundTag[] EMPTY_COMPOUNDS;
    private final int ySectionCount;
    
    public ChunkType1_17(final int ySectionCount) {
        super(Chunk.class);
        Preconditions.checkArgument(ySectionCount > 0);
        this.ySectionCount = ySectionCount;
    }
    
    @Override
    public Chunk read(final ByteBuf input) {
        final int chunkX = input.readInt();
        final int chunkZ = input.readInt();
        final BitSet sectionsMask = BitSet.valueOf(Types.LONG_ARRAY_PRIMITIVE.read(input));
        final CompoundTag heightMap = Types.NAMED_COMPOUND_TAG.read(input);
        final int[] biomeData = Types.VAR_INT_ARRAY_PRIMITIVE.read(input);
        final ByteBuf data = input.readSlice(Types.VAR_INT.readPrimitive(input));
        final ChunkSection[] sections = new ChunkSection[this.ySectionCount];
        for (int i = 0; i < this.ySectionCount; ++i) {
            if (sectionsMask.get(i)) {
                final short nonAirBlocksCount = data.readShort();
                final ChunkSection section = Types1_16.CHUNK_SECTION.read(data);
                section.setNonAirBlocksCount(nonAirBlocksCount);
                sections[i] = section;
            }
        }
        final List<CompoundTag> nbtData = new ArrayList<CompoundTag>(Arrays.asList((CompoundTag[])Types.NAMED_COMPOUND_TAG_ARRAY.read(input)));
        return new BaseChunk(chunkX, chunkZ, true, false, sectionsMask, sections, biomeData, heightMap, nbtData);
    }
    
    @Override
    public void write(final ByteBuf output, final Chunk chunk) {
        output.writeInt(chunk.getX());
        output.writeInt(chunk.getZ());
        Types.LONG_ARRAY_PRIMITIVE.write(output, chunk.getChunkMask().toLongArray());
        Types.NAMED_COMPOUND_TAG.write(output, chunk.getHeightMap());
        Types.VAR_INT_ARRAY_PRIMITIVE.write(output, chunk.getBiomeData());
        final ByteBuf buf = output.alloc().buffer();
        try {
            final ChunkSection[] sections2;
            final ChunkSection[] sections = sections2 = chunk.getSections();
            for (final ChunkSection section : sections2) {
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
        Types.NAMED_COMPOUND_TAG_ARRAY.write(output, chunk.getBlockEntities().toArray(ChunkType1_17.EMPTY_COMPOUNDS));
    }
    
    static {
        EMPTY_COMPOUNDS = new CompoundTag[0];
    }
}
