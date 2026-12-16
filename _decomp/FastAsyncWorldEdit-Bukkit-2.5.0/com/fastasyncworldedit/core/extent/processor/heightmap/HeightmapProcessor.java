// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor.heightmap;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import java.util.Arrays;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public class HeightmapProcessor implements IBatchProcessor
{
    private static final HeightMapType[] TYPES;
    private static final int BLOCKS_PER_Y_SHIFT = 8;
    private static final int BLOCKS_PER_Y = 256;
    private static final boolean[] COMPLETE;
    private static final char[] AIR_LAYER;
    private final int minY;
    private final int maxY;
    
    public HeightmapProcessor(final int minY, final int maxY) {
        this.minY = minY;
        this.maxY = maxY;
    }
    
    private static int index(final int y, final int offset) {
        return (y << 8) + offset;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final int[][] heightmaps = new int[HeightmapProcessor.TYPES.length][256];
        final boolean[][] updated = new boolean[HeightmapProcessor.TYPES.length][256];
        int skip = 0;
        final int allSkipped = (1 << HeightmapProcessor.TYPES.length) - 1;
    Label_0470:
        for (int layer = this.maxY >> 4; layer >= this.minY >> 4; --layer) {
            boolean hasSectionSet = set.hasSection(layer);
            boolean hasSectionGet = get.hasSection(layer);
            if (hasSectionSet || hasSectionGet) {
                final char[] setSection = (char[])(hasSectionSet ? set.loadIfPresent(layer) : null);
                if (setSection == null || Arrays.equals(setSection, FaweCache.INSTANCE.EMPTY_CHAR_4096) || Arrays.equals(setSection, HeightmapProcessor.AIR_LAYER)) {
                    hasSectionSet = false;
                }
                if (hasSectionSet || hasSectionGet) {
                    char[] getSection = null;
                    for (int y = 15; y >= 0; --y) {
                        for (int j = 0; j < 256; ++j) {
                            char ordinal = '\0';
                            if (hasSectionSet) {
                                ordinal = setSection[index(y, j)];
                            }
                            if (ordinal == '\0') {
                                if (!hasSectionGet) {
                                    if (!hasSectionSet) {
                                        continue Label_0470;
                                    }
                                    continue;
                                }
                                else {
                                    if (getSection == null) {
                                        getSection = get.load(layer);
                                        if (Arrays.equals(getSection, FaweCache.INSTANCE.EMPTY_CHAR_4096) || Arrays.equals(getSection, HeightmapProcessor.AIR_LAYER)) {
                                            hasSectionGet = false;
                                            if (!hasSectionSet) {
                                                continue Label_0470;
                                            }
                                            continue;
                                        }
                                    }
                                    ordinal = getSection[index(y, j)];
                                }
                            }
                            if (ordinal >= '\u0004') {
                                final BlockState block = BlockTypesCache.states[ordinal];
                                if (block != null) {
                                    for (int i = 0; i < HeightmapProcessor.TYPES.length; ++i) {
                                        if ((skip & 1 << i) == 0x0) {
                                            final HeightMapType type = HeightmapProcessor.TYPES[i];
                                            if (!updated[i][j] && type.includes(block)) {
                                                heightmaps[i][j] = (layer - get.getMinSectionPosition() << 4) + y + 1;
                                                updated[i][j] = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    for (int k = 0; k < updated.length; ++k) {
                        if ((skip & 1 << k) == 0x0 && Arrays.equals(updated[k], HeightmapProcessor.COMPLETE)) {
                            skip |= 1 << k;
                        }
                    }
                    if (skip == allSkipped) {
                        break;
                    }
                }
            }
        }
        for (int l = 0; l < HeightmapProcessor.TYPES.length; ++l) {
            set.setHeightMap(HeightmapProcessor.TYPES[l], heightmaps[l]);
        }
        return set;
    }
    
    @Nullable
    @Override
    public Extent construct(final Extent child) {
        throw new UnsupportedOperationException("Processing only");
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.READING_SET_BLOCKS;
    }
    
    static {
        TYPES = HeightMapType.values();
        COMPLETE = new boolean[256];
        AIR_LAYER = new char[4096];
        Arrays.fill(HeightmapProcessor.COMPLETE, true);
        Arrays.fill(HeightmapProcessor.AIR_LAYER, '\u0001');
    }
}
