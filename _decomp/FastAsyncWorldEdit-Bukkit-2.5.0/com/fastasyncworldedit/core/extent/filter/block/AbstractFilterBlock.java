// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import javax.annotation.Nullable;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;

public abstract class AbstractFilterBlock extends FilterBlock
{
    @Override
    public abstract BaseBlock getFullBlock();
    
    @Override
    public abstract void setFullBlock(final BaseBlock block);
    
    @Override
    public abstract BiomeType getBiome();
    
    @Override
    public abstract void setBiome(final BiomeType type);
    
    public abstract BlockVector3 getPosition();
    
    @Override
    public abstract Extent getExtent();
    
    @Override
    public int getX() {
        return this.getPosition().getX();
    }
    
    @Override
    public int getY() {
        return this.getPosition().getY();
    }
    
    @Override
    public int getZ() {
        return this.getPosition().getZ();
    }
    
    @Override
    public int getOrdinal() {
        return this.getBlock().getOrdinal();
    }
    
    @Override
    public void setOrdinal(final int ordinal) {
        this.setBlock(BlockState.getFromOrdinal(ordinal));
    }
    
    @Override
    public BlockState getBlock() {
        return this.getFullBlock().toBlockState();
    }
    
    @Override
    public CompoundTag getNbtData() {
        return this.getFullBlock().getNbtData();
    }
    
    @Override
    public void setNbtData(@Nullable final CompoundTag nbtData) {
        this.setFullBlock(this.getFullBlock().toBaseBlock(nbtData));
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
    public void setBlock(final BlockState state) {
        this.setFullBlock(state.toBaseBlock(this.getBlock().getNbtData()));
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
        if (x == this.getX() && y == this.getY() && z == this.getZ()) {
            this.setBiome(biome);
            return true;
        }
        return this.getExtent().setBiome(x, y, z, biome);
    }
}
