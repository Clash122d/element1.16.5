// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.entity.Entity;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.clipboard.Clipboard;

public final class EmptyClipboard implements Clipboard
{
    private static final EmptyClipboard instance;
    
    public static EmptyClipboard getInstance() {
        return EmptyClipboard.instance;
    }
    
    @Nonnull
    @Override
    public Region getRegion() {
        return new CuboidRegion(BlockVector3.ZERO, BlockVector3.ZERO);
    }
    
    @Nonnull
    @Override
    public BlockVector3 getDimensions() {
        return BlockVector3.ZERO;
    }
    
    @Nonnull
    @Override
    public BlockVector3 getOrigin() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public void setOrigin(@Nonnull final BlockVector3 origin) {
    }
    
    @Override
    public void removeEntity(@Nonnull final Entity entity) {
    }
    
    @Nonnull
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Nonnull
    @Override
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Nonnull
    @Override
    public BaseBlock getFullBlock(@Nonnull final BlockVector3 position) {
        return BlockTypes.AIR.getDefaultState().toBaseBlock();
    }
    
    @Nonnull
    @Override
    public BlockState getBlock(@Nonnull final BlockVector3 position) {
        return BlockTypes.AIR.getDefaultState();
    }
    
    @Nullable
    @Override
    public BiomeType getBiome(@Nonnull final BlockVector3 position) {
        return null;
    }
    
    @Nonnull
    @Override
    public int[] getHeightMap(@Nullable final HeightMapType type) {
        return new int[256];
    }
    
    @Override
    public boolean setBlock(@Nonnull final BlockVector3 position, final BlockStateHolder block) throws WorldEditException {
        return false;
    }
    
    @Override
    public boolean setBlock(final int x, final int y, final int z, final BlockStateHolder block) throws WorldEditException {
        return false;
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, @Nonnull final CompoundTag tile) throws WorldEditException {
        return false;
    }
    
    @Override
    public boolean setBiome(@Nonnull final BlockVector3 position, @Nonnull final BiomeType biome) {
        return false;
    }
    
    @Override
    public boolean fullySupports3DBiomes() {
        return false;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, @Nonnull final BiomeType biome) {
        return false;
    }
    
    private EmptyClipboard() {
    }
    
    static {
        instance = new EmptyClipboard();
    }
}
