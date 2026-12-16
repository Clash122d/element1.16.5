// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import javax.annotation.Nullable;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extent.Extent;

@Deprecated(forRemoval = true, since = "2.3.0")
public class ArrayFilterBlock extends AbstractExtentFilterBlock
{
    private final char[] blocks;
    private final byte[] heights;
    private final int yOffset;
    private final int width;
    private final int length;
    private int x;
    private int z;
    private int index;
    
    public ArrayFilterBlock(final Extent extent, final char[] blocks, final byte[] heights, final int width, final int length, final int yOffset) {
        super(extent);
        this.blocks = blocks;
        this.width = width;
        this.length = length;
        this.heights = heights;
        this.yOffset = yOffset;
    }
    
    public void init(final int x, final int z, final int index) {
        this.x = x;
        this.z = z;
        this.index = index;
    }
    
    @Override
    public int getOrdinal() {
        return this.blocks[this.index];
    }
    
    @Override
    public void setOrdinal(final int ordinal) {
        this.blocks[this.index] = (char)ordinal;
    }
    
    @Override
    public BlockState getBlock() {
        return BlockTypesCache.states[this.getOrdinal()];
    }
    
    @Override
    public BaseBlock getFullBlock() {
        return this.getBlock().toBaseBlock();
    }
    
    @Override
    public void setFullBlock(final BaseBlock block) {
        this.blocks[this.index] = block.getOrdinalChar();
    }
    
    @Override
    public CompoundTag getNbtData() {
        return null;
    }
    
    @Override
    public void setNbtData(@Nullable final CompoundTag nbtData) {
    }
    
    @Override
    public int getX() {
        return this.x;
    }
    
    @Override
    public int getY() {
        return (this.heights[this.index] & 0xFF) + this.yOffset;
    }
    
    @Override
    public int getZ() {
        return this.z;
    }
    
    @Override
    public void setBlock(final BlockState state) {
        this.blocks[this.index] = state.getOrdinalChar();
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Override
    public void setBiome(final BiomeType biome) {
        this.getExtent().setBiome(this.getX(), this.getY(), this.getZ(), biome);
    }
    
    @Override
    public BiomeType getBiome() {
        return this.getExtent().getBiomeType(this.getX(), this.getY(), this.getZ());
    }
}
