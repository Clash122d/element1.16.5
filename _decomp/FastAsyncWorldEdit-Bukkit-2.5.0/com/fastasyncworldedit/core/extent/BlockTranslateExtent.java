// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class BlockTranslateExtent extends AbstractDelegateExtent
{
    private final int dx;
    private final int dy;
    private final int dz;
    
    public BlockTranslateExtent(final Extent extent, final int dx, final int dy, final int dz) {
        super(extent);
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 location, final T block) throws WorldEditException {
        return this.getExtent().setBlock(location.getX() + this.dx, location.getY() + this.dy, location.getZ() + this.dz, block);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.getExtent().setBlock(x + this.dx, y + this.dy, z + this.dz, block);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return super.setBiome(position.add(this.dx, this.dy, this.dz), biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return super.setBiome(x + this.dx, y + this.dy, z + this.dz, biome);
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return super.getBiome(position.add(this.dx, this.dy, this.dz));
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 location) {
        return this.getBlock(location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return super.getBlock(x + this.dx, y + this.dy, z + this.dz);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 pos) {
        return super.getFullBlock(pos.add(this.dx, this.dy, this.dz));
    }
}
