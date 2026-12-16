// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public class OffsetTransform extends ResettableExtent
{
    private final int dx;
    private final int dy;
    private final int dz;
    
    public OffsetTransform(final Extent parent, final int dx, final int dy, final int dz) {
        super(parent);
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 location, final BiomeType biome) {
        final int x = location.getX() + this.dx;
        final int y = location.getX() + this.dy;
        final int z = location.getX() + this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Override
    public boolean setBiome(int x, int y, int z, final BiomeType biome) {
        x += this.dx;
        y += this.dy;
        z += this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 location, final T block) throws WorldEditException {
        final int x = location.getX() + this.dx;
        final int y = location.getX() + this.dy;
        final int z = location.getX() + this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(int x, int y, int z, final T block) throws WorldEditException {
        x += this.dx;
        y += this.dy;
        z += this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBlock(x, y, z, block);
    }
}
