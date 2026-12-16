// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.Arrays;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.chunks.BaseChunk;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.ArrayList;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;

public class ChunkUtil
{
    public static Chunk createEmptyChunk(final int chunkX, final int chunkZ) {
        return createEmptyChunk(chunkX, chunkZ, 16, 65535);
    }
    
    public static Chunk createEmptyChunk(final int chunkX, final int chunkZ, final int sectionCount) {
        int sectionBitmask = 0;
        for (int i = 0; i < sectionCount; ++i) {
            sectionBitmask = (sectionBitmask << 1 | 0x1);
        }
        return createEmptyChunk(chunkX, chunkZ, sectionCount, sectionBitmask);
    }
    
    public static Chunk createEmptyChunk(final int chunkX, final int chunkZ, final int sectionCount, final int bitmask) {
        final ChunkSection[] airSections = new ChunkSection[sectionCount];
        for (int i = 0; i < airSections.length; ++i) {
            airSections[i] = new ChunkSectionImpl(true);
            airSections[i].palette(PaletteType.BLOCKS).addId(0);
        }
        return new BaseChunk(chunkX, chunkZ, true, false, bitmask, airSections, new int[256], new ArrayList<CompoundTag>());
    }
    
    public static void setDummySkylight(final Chunk chunk) {
        setDummySkylight(chunk, false);
    }
    
    public static void setDummySkylight(final Chunk chunk, final boolean fullbright) {
        for (final ChunkSection section : chunk.getSections()) {
            if (section != null) {
                if (section.hasLight()) {
                    final byte[] skyLight = new byte[2048];
                    if (fullbright) {
                        Arrays.fill(skyLight, (byte)(-1));
                    }
                    section.getLight().setSkyLight(skyLight);
                }
            }
        }
    }
}
