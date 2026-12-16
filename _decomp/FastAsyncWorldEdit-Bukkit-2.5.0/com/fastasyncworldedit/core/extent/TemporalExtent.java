// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockStateHolder;

public class TemporalExtent extends PassthroughExtent
{
    private int x;
    private int y;
    private int z;
    private BlockStateHolder<?> block;
    private int bx;
    private int bz;
    private BiomeType biome;
    
    public TemporalExtent(final Extent extent) {
        super(extent);
        this.z = Integer.MAX_VALUE;
        this.block = BlockTypes.AIR.getDefaultState();
        this.bz = Integer.MAX_VALUE;
        this.biome = null;
    }
    
    public <B extends BlockStateHolder<B>> void set(final int x, final int y, final int z, final B block) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.block = block;
    }
    
    public void set(final int x, final int z, final BiomeType biome) {
        this.bx = x;
        this.bz = z;
        this.biome = biome;
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        if (position.getX() == this.x && position.getY() == this.y && position.getZ() == this.z) {
            return this.block.toImmutableState();
        }
        return super.getBlock(position);
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        if (this.x == x && this.y == y && this.z == z) {
            return this.block.toImmutableState();
        }
        return super.getBlock(x, y, z);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        if (position.getX() != this.x || position.getY() != this.y || position.getZ() != this.z) {
            return super.getFullBlock(position);
        }
        if (this.block instanceof final BaseBlock baseBlock) {
            return baseBlock;
        }
        return this.block.toBaseBlock();
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        if (position.getX() == this.bx && position.getZ() == this.bz) {
            return this.biome;
        }
        return super.getBiome(position);
    }
}
