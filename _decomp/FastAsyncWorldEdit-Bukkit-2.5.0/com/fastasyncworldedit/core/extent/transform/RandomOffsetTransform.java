// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import java.util.SplittableRandom;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public class RandomOffsetTransform extends ResettableExtent
{
    private final int dx;
    private final int dy;
    private final int dz;
    private transient SplittableRandom random;
    
    public RandomOffsetTransform(final Extent parent, final int dx, final int dy, final int dz) {
        super(parent);
        this.dx = dx + 1;
        this.dy = dy + 1;
        this.dz = dz + 1;
        this.random = new SplittableRandom();
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        final int x = position.getBlockX() + this.random.nextInt(1 + (this.dx << 1)) - this.dx;
        final int y = position.getBlockY() + this.random.nextInt(1 + (this.dy << 1)) - this.dy;
        final int z = position.getBlockZ() + this.random.nextInt(1 + (this.dz << 1)) - this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Override
    public boolean setBiome(int x, int y, int z, final BiomeType biome) {
        x = x + this.random.nextInt(1 + (this.dx << 1)) - this.dx;
        y = y + this.random.nextInt(1 + (this.dy << 1)) - this.dy;
        z = z + this.random.nextInt(1 + (this.dz << 1)) - this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 pos, final T block) throws WorldEditException {
        final int x = pos.getBlockX() + this.random.nextInt(1 + (this.dx << 1)) - this.dx;
        final int y = pos.getBlockY() + this.random.nextInt(1 + (this.dy << 1)) - this.dy;
        final int z = pos.getBlockZ() + this.random.nextInt(1 + (this.dz << 1)) - this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(int x, int y, int z, final T block) throws WorldEditException {
        x = x + this.random.nextInt(1 + (this.dx << 1)) - this.dx;
        y = y + this.random.nextInt(1 + (this.dy << 1)) - this.dy;
        z = z + this.random.nextInt(1 + (this.dz << 1)) - this.dz;
        return this.getExtent().contains(x, y, z) && this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public ResettableExtent setExtent(final Extent extent) {
        this.random = new SplittableRandom();
        return super.setExtent(extent);
    }
}
