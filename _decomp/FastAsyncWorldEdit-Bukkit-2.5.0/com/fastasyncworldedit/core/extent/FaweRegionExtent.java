// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.util.WEManager;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;
import java.util.Collection;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.fastasyncworldedit.core.queue.IBatchProcessor;

public abstract class FaweRegionExtent extends ResettableExtent implements IBatchProcessor
{
    private final FaweLimit limit;
    
    public FaweRegionExtent(final Extent extent, final FaweLimit limit) {
        super(extent);
        this.limit = limit;
    }
    
    @Override
    public abstract boolean contains(final int x, final int y, final int z);
    
    public abstract boolean contains(final int x, final int z);
    
    public abstract Collection<Region> getRegions();
    
    public boolean isGlobal() {
        for (final Region r : this.getRegions()) {
            if (r.isGlobal()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Extent construct(final Extent child) {
        if (this.getExtent() != child) {
            new ExtentTraverser<Extent>(this).setNext(child);
        }
        return this;
    }
    
    @Override
    public final boolean contains(final BlockVector3 p) {
        return this.contains(p.getBlockX(), p.getBlockY(), p.getBlockZ());
    }
    
    public final boolean contains(final BlockVector2 p) {
        return this.contains(p.getBlockX(), p.getBlockZ());
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        if (!this.contains(x, y, z)) {
            if (!this.limit.MAX_FAILS()) {
                WEManager.weManager().cancelEditSafe(this, FaweCache.OUTSIDE_REGION);
            }
            return false;
        }
        return super.setBlock(x, y, z, block);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        if (!this.contains(x, y, z)) {
            if (!this.limit.MAX_FAILS()) {
                WEManager.weManager().cancelEditSafe(this, FaweCache.OUTSIDE_REGION);
            }
            return false;
        }
        return super.setBiome(x, y, z, biome);
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.getBiomeType(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        if (!this.contains(x, z)) {
            if (!this.limit.MAX_FAILS()) {
                WEManager.weManager().cancelEditSafe(this, FaweCache.OUTSIDE_REGION);
            }
            return null;
        }
        return super.getBiomeType(x, y, z);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.getFullBlock(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        if (!this.contains(x, y, z)) {
            if (!this.limit.MAX_FAILS()) {
                WEManager.weManager().cancelEditSafe(this, FaweCache.OUTSIDE_REGION);
            }
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
        return super.getFullBlock(x, y, z);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return this.getBlock(position.getX(), position.getY(), position.getZ());
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        if (!this.contains(x, y, z)) {
            if (!this.limit.MAX_FAILS()) {
                WEManager.weManager().cancelEditSafe(this, FaweCache.OUTSIDE_REGION);
            }
            return BlockTypes.AIR.getDefaultState();
        }
        return super.getBlock(x, y, z);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        if (!this.contains(location.getBlockX(), location.getBlockY(), location.getBlockZ())) {
            if (!this.limit.MAX_FAILS()) {
                WEManager.weManager().cancelEditSafe(this, FaweCache.OUTSIDE_REGION);
            }
            return null;
        }
        return super.createEntity(location, entity);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        if (!this.contains(location.getBlockX(), location.getBlockY(), location.getBlockZ())) {
            if (!this.limit.MAX_FAILS()) {
                WEManager.weManager().cancelEditSafe(this, FaweCache.OUTSIDE_REGION);
            }
            return null;
        }
        return super.createEntity(location, entity, uuid);
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.READING_SET_BLOCKS;
    }
}
