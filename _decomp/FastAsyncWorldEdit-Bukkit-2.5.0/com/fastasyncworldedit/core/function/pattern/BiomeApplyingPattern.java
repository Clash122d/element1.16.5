// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.biome.BiomeType;

public class BiomeApplyingPattern extends AbstractExtentPattern
{
    private final BiomeType biomeType;
    
    public BiomeApplyingPattern(final Extent extent, final BiomeType biomeType) {
        super(extent);
        this.biomeType = biomeType;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        this.getExtent().setBiome(position, this.biomeType);
        return this.getExtent().getFullBlock(position);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        return extent.setBiome(set, this.biomeType);
    }
}
