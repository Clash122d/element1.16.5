// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.chunk;

import java.util.Iterator;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk1_18;
import com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.nbt.tag.CompoundTag;
import io.netty.buffer.ByteBuf;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.Type;

public final class ChunkType1_18 extends Type<Chunk>
{
    private final ChunkSectionType1_18 sectionType;
    private final int ySectionCount;
    
    public ChunkType1_18(final int ySectionCount, final int globalPaletteBlockBits, final int globalPaletteBiomeBits) {
        super(Chunk.class);
        Preconditions.checkArgument(ySectionCount > 0);
        this.sectionType = new ChunkSectionType1_18(globalPaletteBlockBits, globalPaletteBiomeBits);
        this.ySectionCount = ySectionCount;
    }
    
    @Override
    public Chunk read(final ByteBuf buffer) {
        final int chunkX = buffer.readInt();
        final int chunkZ = buffer.readInt();
        final CompoundTag heightMap = Types.NAMED_COMPOUND_TAG.read(buffer);
        final ByteBuf sectionsBuf = buffer.readSlice(Types.VAR_INT.readPrimitive(buffer));
        final ChunkSection[] sections = new ChunkSection[this.ySectionCount];
        for (int i = 0; i < this.ySectionCount; ++i) {
            sections[i] = this.sectionType.read(sectionsBuf);
        }
        final int blockEntitiesLength = Types.VAR_INT.readPrimitive(buffer);
        final List<BlockEntity> blockEntities = new ArrayList<BlockEntity>(blockEntitiesLength);
        for (int j = 0; j < blockEntitiesLength; ++j) {
            blockEntities.add(Types.BLOCK_ENTITY1_18.read(buffer));
        }
        return new Chunk1_18(chunkX, chunkZ, sections, heightMap, blockEntities);
    }
    
    @Override
    public void write(final ByteBuf buffer, final Chunk chunk) {
        buffer.writeInt(chunk.getX());
        buffer.writeInt(chunk.getZ());
        Types.NAMED_COMPOUND_TAG.write(buffer, chunk.getHeightMap());
        Types.VAR_INT.writePrimitive(buffer, this.sectionType.serializedSize(chunk));
        for (final ChunkSection section : chunk.getSections()) {
            this.sectionType.write(buffer, section);
        }
        Types.VAR_INT.writePrimitive(buffer, chunk.blockEntities().size());
        for (final BlockEntity blockEntity : chunk.blockEntities()) {
            Types.BLOCK_ENTITY1_18.write(buffer, blockEntity);
        }
    }
}
