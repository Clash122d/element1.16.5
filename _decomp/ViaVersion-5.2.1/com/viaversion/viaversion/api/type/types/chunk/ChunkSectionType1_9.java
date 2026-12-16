// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.chunk;

import java.util.function.IntToLongFunction;
import com.viaversion.viaversion.util.BiIntConsumer;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.util.CompactArrayUtil;
import java.util.Objects;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.type.Type;

public class ChunkSectionType1_9 extends Type<ChunkSection>
{
    private static final int GLOBAL_PALETTE = 13;
    
    public ChunkSectionType1_9() {
        super(ChunkSection.class);
    }
    
    @Override
    public ChunkSection read(final ByteBuf buffer) {
        int bitsPerBlock = buffer.readUnsignedByte();
        if (bitsPerBlock < 4) {
            bitsPerBlock = 4;
        }
        if (bitsPerBlock > 8) {
            bitsPerBlock = 13;
        }
        final int paletteLength = Types.VAR_INT.readPrimitive(buffer);
        final ChunkSection chunkSection = (bitsPerBlock != 13) ? new ChunkSectionImpl(true, paletteLength) : new ChunkSectionImpl(true);
        final DataPalette blockPalette = chunkSection.palette(PaletteType.BLOCKS);
        for (int i = 0; i < paletteLength; ++i) {
            if (bitsPerBlock != 13) {
                blockPalette.addId(Types.VAR_INT.readPrimitive(buffer));
            }
            else {
                Types.VAR_INT.readPrimitive(buffer);
            }
        }
        final long[] blockData = Types.LONG_ARRAY_PRIMITIVE.read(buffer);
        if (blockData.length > 0) {
            final int expectedLength = (int)Math.ceil(4096 * bitsPerBlock / 64.0);
            if (blockData.length == expectedLength) {
                final int bitsPerEntry = bitsPerBlock;
                final int entries = 4096;
                final long[] data = blockData;
                BiIntConsumer consumer;
                if (bitsPerBlock == 13) {
                    final DataPalette obj = blockPalette;
                    Objects.requireNonNull(obj);
                    consumer = obj::setIdAt;
                }
                else {
                    final DataPalette obj2 = blockPalette;
                    Objects.requireNonNull(obj2);
                    consumer = obj2::setPaletteIndexAt;
                }
                CompactArrayUtil.iterateCompactArray(bitsPerEntry, entries, data, consumer);
            }
        }
        return chunkSection;
    }
    
    @Override
    public void write(final ByteBuf buffer, final ChunkSection chunkSection) {
        int bitsPerBlock;
        DataPalette blockPalette;
        for (bitsPerBlock = 4, blockPalette = chunkSection.palette(PaletteType.BLOCKS); blockPalette.size() > 1 << bitsPerBlock; ++bitsPerBlock) {}
        if (bitsPerBlock > 8) {
            bitsPerBlock = 13;
        }
        buffer.writeByte(bitsPerBlock);
        if (bitsPerBlock != 13) {
            Types.VAR_INT.writePrimitive(buffer, blockPalette.size());
            for (int i = 0; i < blockPalette.size(); ++i) {
                Types.VAR_INT.writePrimitive(buffer, blockPalette.idByIndex(i));
            }
        }
        else {
            Types.VAR_INT.writePrimitive(buffer, 0);
        }
        final int bitsPerEntry = bitsPerBlock;
        final int entries = 4096;
        IntToLongFunction valueGetter;
        if (bitsPerBlock == 13) {
            final DataPalette obj = blockPalette;
            Objects.requireNonNull(obj);
            valueGetter = obj::idAt;
        }
        else {
            final DataPalette obj2 = blockPalette;
            Objects.requireNonNull(obj2);
            valueGetter = obj2::paletteIndexAt;
        }
        final long[] data = CompactArrayUtil.createCompactArray(bitsPerEntry, entries, valueGetter);
        Types.LONG_ARRAY_PRIMITIVE.write(buffer, data);
    }
}
