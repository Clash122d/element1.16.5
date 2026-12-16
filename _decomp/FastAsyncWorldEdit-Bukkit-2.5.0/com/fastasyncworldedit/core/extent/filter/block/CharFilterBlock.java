// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter.block;

import javax.annotation.Nonnull;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.fastasyncworldedit.core.queue.implementation.blocks.CharBlocks;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.registry.BlockMaterial;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.queue.Filter;
import com.fastasyncworldedit.core.queue.FilterBlockMask;
import com.fastasyncworldedit.core.queue.implementation.Flood;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.queue.IBlocks;
import com.sk89q.worldedit.extent.Extent;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.implementation.blocks.CharGetBlocks;

public class CharFilterBlock extends ChunkFilterBlock
{
    private static final SetDelegate FULL;
    private static final SetDelegate NULL;
    private int maxLayer;
    private int minLayer;
    private CharGetBlocks get;
    private IChunkSet set;
    private char[] getArr;
    @Nullable
    private char[] setArr;
    private SetDelegate delegate;
    private int layer;
    private int index;
    private int x;
    private int y;
    private int z;
    private int xx;
    private int yy;
    private int zz;
    private int chunkX;
    private int chunkZ;
    
    public CharFilterBlock(final Extent extent) {
        super(extent);
    }
    
    @Override
    public final synchronized ChunkFilterBlock initChunk(final int chunkX, final int chunkZ) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.xx = chunkX << 4;
        this.zz = chunkZ << 4;
        return this;
    }
    
    @Override
    public final synchronized ChunkFilterBlock initLayer(final IBlocks iget, final IChunkSet iset, final int layer) {
        this.get = (CharGetBlocks)iget;
        this.minLayer = this.get.getMinSectionPosition();
        this.maxLayer = this.get.getMaxSectionPosition();
        this.layer = layer;
        if (!iget.hasSection(layer)) {
            this.getArr = FaweCache.INSTANCE.EMPTY_CHAR_4096;
        }
        else {
            this.getArr = iget.load(layer);
        }
        this.set = iset;
        if (this.set.hasSection(layer)) {
            this.setArr = this.set.load(layer);
            this.delegate = CharFilterBlock.FULL;
        }
        else {
            this.delegate = CharFilterBlock.NULL;
            this.setArr = null;
        }
        this.yy = layer << 4;
        return this;
    }
    
    @Override
    public synchronized void flood(final IChunkGet iget, final IChunkSet iset, final int layer, final Flood flood, final FilterBlockMask mask) {
        final int maxDepth = flood.getMaxDepth();
        final boolean checkDepth = maxDepth < 65535;
        if (this.initLayer(iget, iset, layer) != null) {
            while ((this.index = flood.poll()) != -1) {
                this.x = (this.index & 0xF);
                this.z = (this.index >> 4 & 0xF);
                this.y = (this.index >> 8 & 0xF);
                if (mask.applyBlock(this)) {
                    final int depth = this.index >> 12;
                    if (checkDepth && depth > maxDepth) {
                        continue;
                    }
                    flood.apply(this.x, this.y, this.z, depth);
                }
            }
        }
    }
    
    @Override
    public synchronized void filter(final Filter filter, final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.index = (x | z << 4 | y << 8);
        filter.applyBlock(this);
    }
    
    @Override
    public synchronized void filter(final Filter filter, final int startY, final int endY) {
        this.y = startY;
        this.index = startY << 8;
        while (this.y <= endY) {
            this.z = 0;
            while (this.z < 16) {
                this.x = 0;
                while (this.x < 16) {
                    filter.applyBlock(this);
                    ++this.x;
                    ++this.index;
                }
                ++this.z;
            }
            ++this.y;
        }
    }
    
    @Override
    public synchronized void filter(final Filter filter, final int minX, final int minY, final int minZ, final int maxX, final int maxY, final int maxZ) {
        final int yis = minY << 8;
        final int zis = minZ << 4;
        final int zie = 15 - maxZ << 4;
        final int xie = 15 - maxX;
        this.y = minY;
        this.index = yis;
        while (this.y <= maxY) {
            this.index += zis;
            this.z = minZ;
            while (this.z <= maxZ) {
                this.index += minX;
                this.x = minX;
                while (this.x <= maxX) {
                    filter.applyBlock(this);
                    ++this.x;
                    ++this.index;
                }
                this.index += xie;
                ++this.z;
            }
            this.index += zie;
            ++this.y;
        }
    }
    
    @Override
    public final synchronized void filter(final Filter filter, final Region region) {
        this.y = 0;
        this.index = 0;
        while (this.y < 16) {
            final int absY = this.yy + this.y;
            this.z = 0;
            while (this.z < 16) {
                final int absZ = this.zz + this.z;
                this.x = 0;
                while (this.x < 16) {
                    final int absX = this.xx + this.x;
                    if (region.contains(absX, absY, absZ)) {
                        filter.applyBlock(this);
                    }
                    ++this.x;
                    ++this.index;
                }
                ++this.z;
            }
            ++this.y;
        }
    }
    
    @Override
    public final synchronized void filter(final Filter filter) {
        this.y = 0;
        this.index = 0;
        while (this.y < 16) {
            this.z = 0;
            while (this.z < 16) {
                this.x = 0;
                while (this.x < 16) {
                    filter.applyBlock(this);
                    ++this.x;
                    ++this.index;
                }
                ++this.z;
            }
            ++this.y;
        }
    }
    
    @Override
    public void setBiome(final BiomeType biome) {
        this.set.setBiome(this.x, this.y, this.z, biome);
    }
    
    @Override
    public BiomeType getBiome() {
        return this.get.getBiomeType(this.x, this.y, this.z);
    }
    
    @Override
    public final int getX() {
        return this.xx + this.x;
    }
    
    @Override
    public final int getY() {
        return this.yy + this.y;
    }
    
    @Override
    public final int getZ() {
        return this.zz + this.z;
    }
    
    @Override
    public final int getLocalX() {
        return this.x;
    }
    
    @Override
    public final int getLocalY() {
        return this.y;
    }
    
    @Override
    public final int getLocalZ() {
        return this.z;
    }
    
    @Override
    public final int getChunkX() {
        return this.chunkX;
    }
    
    @Override
    public final int getChunkZ() {
        return this.chunkZ;
    }
    
    public final char getOrdinalChar() {
        return this.getArr[this.index];
    }
    
    @Override
    public final int getOrdinal() {
        return this.getArr[this.index];
    }
    
    @Override
    public void setOrdinal(final int ordinal) {
        this.delegate.set(this, (char)ordinal);
    }
    
    @Override
    public final BlockState getBlock() {
        final int ordinal = this.getArr[this.index];
        return BlockTypesCache.states[ordinal];
    }
    
    @Override
    public void setBlock(final BlockState state) {
        this.delegate.set(this, state.getOrdinalChar());
    }
    
    @Override
    public final BaseBlock getFullBlock() {
        final BlockState state = this.getBlock();
        final BlockMaterial material = state.getMaterial();
        if (material.hasContainer()) {
            final CompoundTag tag = this.get.getTile(this.x, this.y + this.yy, this.z);
            return state.toBaseBlock(tag);
        }
        return state.toBaseBlock();
    }
    
    @Override
    public void setFullBlock(final BaseBlock block) {
        this.delegate.set(this, block.getOrdinalChar());
        final CompoundTag nbt = block.getNbtData();
        if (nbt != null) {
            this.set.setTile(this.x, this.yy + this.y, this.z, nbt);
        }
    }
    
    @Override
    public final CompoundTag getNbtData() {
        return this.get.getTile(this.x, this.y + this.yy, this.z);
    }
    
    @Override
    public void setNbtData(final CompoundTag tag) {
        if (tag != null) {
            this.set.setTile(this.x, this.y + this.yy, this.z, tag);
        }
    }
    
    @Override
    public boolean hasNbtData() {
        final BlockState state = this.getBlock();
        final BlockMaterial material = state.getMaterial();
        return material.hasContainer();
    }
    
    @Override
    public final BlockState getBlockNorth() {
        if (this.z > 0) {
            return BlockTypesCache.states[this.getArr[this.index - 16]];
        }
        return this.getExtent().getBlock(this.getX(), this.getY(), this.getZ() - 1);
    }
    
    @Override
    public final BlockState getBlockEast() {
        if (this.x < 15) {
            return BlockTypesCache.states[this.getArr[this.index + 1]];
        }
        return this.getExtent().getBlock(this.getX() + 1, this.getY(), this.getZ());
    }
    
    @Override
    public final BlockState getBlockSouth() {
        if (this.z < 15) {
            return BlockTypesCache.states[this.getArr[this.index + 16]];
        }
        return this.getExtent().getBlock(this.getX(), this.getY(), this.getZ() + 1);
    }
    
    @Override
    public final BlockState getBlockWest() {
        if (this.x > 0) {
            return BlockTypesCache.states[this.getArr[this.index - 1]];
        }
        return this.getExtent().getBlock(this.getX() - 1, this.getY(), this.getZ());
    }
    
    @Override
    public final BlockState getBlockBelow() {
        if (this.y > 0) {
            return BlockTypesCache.states[this.getArr[this.index - 256]];
        }
        if (this.layer > this.minLayer) {
            final int newLayer = this.layer - 1;
            final CharGetBlocks chunk = this.get;
            return BlockTypesCache.states[chunk.sections[newLayer].get(chunk, newLayer, this.index + 3840)];
        }
        return BlockTypes.__RESERVED__.getDefaultState();
    }
    
    @Override
    public final BlockState getBlockAbove() {
        if (this.y < 16) {
            return BlockTypesCache.states[this.getArr[this.index + 256]];
        }
        if (this.layer < this.maxLayer) {
            final int newLayer = this.layer + 1;
            final CharGetBlocks chunk = this.get;
            return BlockTypesCache.states[chunk.sections[newLayer].get(chunk, newLayer, this.index - 3840)];
        }
        return BlockTypes.__RESERVED__.getDefaultState();
    }
    
    @Override
    public final BlockState getBlockRelativeY(final int y) {
        final int newY = this.y + y;
        final int layerAdd = newY >> 4;
        if (layerAdd == 0) {
            return BlockTypesCache.states[this.getArr[this.index + (y << 8)]];
        }
        if ((layerAdd > 0 && layerAdd < this.maxLayer - this.layer) || (layerAdd < 0 && layerAdd < this.minLayer - this.layer)) {
            final int newLayer = this.layer + layerAdd;
            final int index = this.index + ((y & 0xF) << 8);
            return BlockTypesCache.states[this.get.sections[newLayer].get(this.get, newLayer, index)];
        }
        return BlockTypes.__RESERVED__.getDefaultState();
    }
    
    @Override
    public char getOrdinalChar(final Extent orDefault) {
        return this.getOrdinalChar();
    }
    
    private SetDelegate initSet() {
        this.setArr = this.set.load(this.layer);
        return this.delegate = CharFilterBlock.FULL;
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        if (x >> 4 == this.chunkX && z >> 4 == this.chunkZ) {
            return this.get.getBiomeType(x & 0xF, y, z & 0xF);
        }
        return this.getExtent().getBiomeType(x, y, z);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.setBiome(position.getX(), position.getY(), position.getBlockZ(), biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        if (x >> 4 == this.chunkX && z >> 4 == this.chunkZ) {
            return this.set.setBiome(x & 0xF, y, z & 0xF, biome);
        }
        return this.getExtent().setBiome(x, y, z, biome);
    }
    
    static {
        FULL = ((block, value) -> block.setArr[block.index] = value);
        NULL = ((block, value) -> block.initSet().set(block, value));
    }
    
    private interface SetDelegate
    {
        void set(@Nonnull final CharFilterBlock block, final char value);
    }
}
