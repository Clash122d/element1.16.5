// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;

public abstract class AbstractSingleFilterBlock extends FilterBlock
{
    private BaseBlock block;
    private BiomeType biome;
    
    public AbstractSingleFilterBlock init(final BaseBlock block) {
        this.block = block;
        return this;
    }
    
    public AbstractSingleFilterBlock init(final BiomeType type) {
        this.biome = type;
        return this;
    }
    
    @Override
    public Extent getExtent() {
        return this;
    }
    
    @Override
    public int getOrdinal() {
        return this.block.getOrdinal();
    }
    
    @Override
    public void setOrdinal(final int ordinal) {
        this.setBlock(BlockState.getFromOrdinal(ordinal));
    }
    
    @Override
    public BlockState getBlock() {
        return this.block.toBlockState();
    }
    
    @Override
    public void setBlock(final BlockState state) {
        this.setFullBlock(state.toBaseBlock(this.block.getNbtData()));
    }
    
    @Override
    public BaseBlock getFullBlock() {
        return this.block;
    }
    
    @Override
    public void setFullBlock(final BaseBlock block) {
        this.block = block;
    }
    
    @Override
    public void setBiome(final BiomeType type) {
        this.biome = type;
    }
    
    @Override
    public BiomeType getBiome() {
        return this.biome;
    }
    
    @Override
    public CompoundTag getNbtData() {
        return this.block.getNbtData();
    }
    
    @Override
    public void setNbtData(@Nullable final CompoundTag nbtData) {
        this.block = this.block.toBaseBlock(nbtData);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.at(this.getX(), this.getY(), this.getZ());
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.at(this.getX(), this.getY(), this.getZ());
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        if (x == this.getX() && y == this.getY() && z == this.getZ()) {
            this.setFullBlock(block.toBaseBlock());
            return true;
        }
        return this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.getExtent().setBiome(x, y, z, biome);
    }
}
