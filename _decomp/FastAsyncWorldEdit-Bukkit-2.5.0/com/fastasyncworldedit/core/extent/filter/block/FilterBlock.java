// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.sk89q.worldedit.WorldEditException;
import javax.annotation.Nullable;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.blocks.TileEntityBlock;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;

public abstract class FilterBlock extends BlockVector3 implements Extent, TileEntityBlock
{
    public abstract Extent getExtent();
    
    public abstract int getOrdinal();
    
    public abstract void setOrdinal(final int ordinal);
    
    public abstract BlockState getBlock();
    
    public abstract void setBlock(final BlockState state);
    
    public abstract BaseBlock getFullBlock();
    
    public abstract void setFullBlock(final BaseBlock block);
    
    public abstract void setBiome(final BiomeType biome);
    
    public abstract BiomeType getBiome();
    
    @Override
    public abstract CompoundTag getNbtData();
    
    @Override
    public abstract void setNbtData(@Nullable final CompoundTag nbtData);
    
    @Override
    public boolean hasNbtData() {
        return this.getNbtData() != null;
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.getExtent().getMinimumPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.getExtent().getMaximumPoint();
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.getExtent().getBlock(x, y, z);
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        return this.getExtent().setTile(x, y, z, tile);
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        return this.getExtent().getFullBlock(x, y, z);
    }
    
    public BlockState getBlockBelow() {
        return this.getBlock(this.getX(), this.getY() - 1, this.getZ());
    }
    
    public BlockState getBlockAbove() {
        return this.getBlock(this.getX(), this.getY() + 1, this.getZ());
    }
    
    public BlockState getBlockNorth() {
        return this.getBlock(this.getX(), this.getY(), this.getZ() - 1);
    }
    
    public BlockState getBlockEast() {
        return this.getBlock(this.getX() + 1, this.getY(), this.getZ());
    }
    
    public BlockState getBlockSouth() {
        return this.getBlock(this.getX(), this.getY(), this.getZ() + 1);
    }
    
    public BlockState getBlockWest() {
        return this.getBlock(this.getX() - 1, this.getY(), this.getZ());
    }
    
    public BlockState getBlockRelativeY(final int y) {
        return this.getBlock(this.getX(), this.getY() + y, this.getZ());
    }
    
    @Override
    public abstract int getX();
    
    @Override
    public abstract int getY();
    
    @Override
    public abstract int getZ();
    
    public int getLocalX() {
        return this.getX() & 0xF;
    }
    
    public int getLocalY() {
        return this.getY() & 0xF;
    }
    
    public int getLocalZ() {
        return this.getZ() & 0xF;
    }
    
    public int getChunkX() {
        return this.getX() >> 4;
    }
    
    public int getChunkZ() {
        return this.getZ() >> 4;
    }
    
    @Override
    public boolean setOrdinal(final Extent orDefault, final int ordinal) {
        this.setOrdinal(ordinal);
        return true;
    }
    
    @Override
    public boolean setBlock(final Extent orDefault, final BlockState state) {
        this.setBlock(state);
        return true;
    }
    
    @Override
    public boolean setFullBlock(final Extent orDefault, final BaseBlock block) {
        this.setFullBlock(block);
        return true;
    }
    
    @Override
    public int getOrdinal(final Extent orDefault) {
        return this.getOrdinal();
    }
    
    @Override
    public BlockState getBlock(final Extent orDefault) {
        return this.getBlock();
    }
    
    @Override
    public BaseBlock getFullBlock(final Extent orDefault) {
        return this.getFullBlock();
    }
    
    @Override
    public boolean setBiome(final Extent orDefault, final BiomeType type) {
        this.setBiome(type);
        return true;
    }
    
    @Override
    public BiomeType getBiome(final Extent orDefault) {
        return this.getBiome();
    }
    
    @Override
    public CompoundTag getNbtData(final Extent orDefault) {
        return this.getNbtData();
    }
    
    @Override
    public BlockState getOrdinalBelow(final Extent orDefault) {
        return this.getBlockBelow();
    }
    
    @Override
    public BlockState getStateAbove(final Extent orDefault) {
        return this.getBlockAbove();
    }
    
    @Override
    public BlockState getStateRelativeY(final Extent orDefault, final int y) {
        return this.getBlockRelativeY(y);
    }
    
    @Nullable
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return null;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.setBiome(position.getX(), position.getY(), position.getZ(), biome);
    }
}
