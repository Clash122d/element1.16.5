// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;

public class ExtentFilterBlock extends AbstractFilterBlock
{
    private final Extent extent;
    private BlockVector3 pos;
    
    public ExtentFilterBlock(final Extent extent) {
        this.extent = extent;
        this.pos = BlockVector3.ZERO;
    }
    
    public ExtentFilterBlock init(final BlockVector3 pos) {
        this.pos = pos;
        return this;
    }
    
    @Override
    public BaseBlock getFullBlock() {
        return this.pos.getFullBlock(this.extent);
    }
    
    @Override
    public void setFullBlock(final BaseBlock block) {
        this.pos.setFullBlock(this.extent, block);
    }
    
    @Override
    public BiomeType getBiome() {
        return this.pos.getBiome(this.extent);
    }
    
    @Override
    public void setBiome(final BiomeType type) {
        this.pos.setBiome(this.extent, type);
    }
    
    @Override
    public BlockVector3 getPosition() {
        return this.pos;
    }
    
    @Override
    public Extent getExtent() {
        return this.extent;
    }
}
