// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.io.FileNotFoundException;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Set;

public class FilteredTextureUtil extends TextureUtil
{
    private final Set<BlockType> blocks;
    
    public FilteredTextureUtil(final TextureUtil parent, final Set<BlockType> blocks) throws FileNotFoundException {
        super(parent.getFolder());
        this.blocks = blocks;
        this.validMixBiomeColors = parent.validMixBiomeColors;
        this.validMixBiomeIds = parent.validMixBiomeIds;
        this.validBiomes = parent.validBiomes;
        this.blockColors = parent.blockColors;
        this.blockDistance = parent.blockDistance;
        this.distances = parent.distances;
        this.validColors = new int[this.distances.length];
        this.validBlockIds = new int[this.distances.length];
        int num = 0;
        for (int i = 0; i < parent.validBlockIds.length; ++i) {
            final BlockType block = BlockTypes.get(parent.validBlockIds[i]);
            if (blocks.contains(block)) {
                ++num;
            }
        }
        this.validBlockIds = new int[num];
        this.validColors = new int[num];
        num = 0;
        for (int i = 0; i < parent.validBlockIds.length; ++i) {
            final BlockType block = BlockTypes.get(parent.validBlockIds[i]);
            if (blocks.contains(block)) {
                this.validBlockIds[num] = parent.validBlockIds[i];
                this.validColors[num++] = parent.validColors[i];
            }
        }
        this.calculateLayerArrays();
    }
}
