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

public class ChunkSectionType1_13 extends Type<ChunkSection>
{
    private static final int GLOBAL_PALETTE = 14;
    
    public ChunkSectionType1_13() {
        super(ChunkSection.class);
    }
    
    @Override
    public ChunkSection read(final ByteBuf buffer) {
        int bitsPerBlock = buffer.readUnsignedByte();
        if (bitsPerBlock > 8) {
            bitsPerBlock = 14;
        }
        else if (bitsPerBlock < 4) {
            bitsPerBlock = 4;
        }
        ChunkSection chunkSection;
        if (bitsPerBlock != 14) {
            final int paletteLength = Types.VAR_INT.readPrimitive(buffer);
            chunkSection = new ChunkSectionImpl(true, paletteLength);
            final DataPalette blockPalette = chunkSection.palette(PaletteType.BLOCKS);
            for (int i = 0; i < paletteLength; ++i) {
                blockPalette.addId(Types.VAR_INT.readPrimitive(buffer));
            }
        }
        else {
            chunkSection = new ChunkSectionImpl(true);
        }
        final long[] blockData = Types.LONG_ARRAY_PRIMITIVE.read(buffer);
        if (blockData.length > 0) {
            final int expectedLength = (int)Math.ceil(4096 * bitsPerBlock / 64.0);
            if (blockData.length == expectedLength) {
                final DataPalette blockPalette2 = chunkSection.palette(PaletteType.BLOCKS);
                final int bitsPerEntry = bitsPerBlock;
                final int entries = 4096;
                final long[] data = blockData;
                BiIntConsumer consumer;
                if (bitsPerBlock == 14) {
                    final DataPalette obj = blockPalette2;
                    Objects.requireNonNull(obj);
                    consumer = obj::setIdAt;
                }
                else {
                    final DataPalette obj2 = blockPalette2;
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
            bitsPerBlock = 14;
        }
        buffer.writeByte(bitsPerBlock);
        if (bitsPerBlock != 14) {
            Types.VAR_INT.writePrimitive(buffer, blockPalette.size());
            for (int i = 0; i < blockPalette.size(); ++i) {
                Types.VAR_INT.writePrimitive(buffer, blockPalette.idByIndex(i));
            }
        }
        final int bitsPerEntry = bitsPerBlock;
        final int entries = 4096;
        IntToLongFunction valueGetter;
        if (bitsPerBlock == 14) {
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
