// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.UUID;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.util.WEManager;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class ProcessedWEExtent extends AbstractDelegateExtent
{
    private final FaweLimit limit;
    private final Extent extent;
    
    public ProcessedWEExtent(final Extent parent, final FaweLimit limit) {
        super(parent);
        this.limit = limit;
        this.extent = parent;
    }
    
    public void setLimit(final FaweLimit other) {
        this.limit.set(other);
    }
    
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        if (entity == null) {
            return null;
        }
        if (!this.limit.MAX_ENTITIES()) {
            WEManager.weManager().cancelEditSafe(this, FaweCache.MAX_ENTITIES);
            return null;
        }
        return super.createEntity(location, entity);
    }
    
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        if (entity == null) {
            return null;
        }
        if (!this.limit.MAX_ENTITIES()) {
            WEManager.weManager().cancelEditSafe(this, FaweCache.MAX_ENTITIES);
            return null;
        }
        return super.createEntity(location, entity, uuid);
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        if (!this.limit.MAX_CHECKS()) {
            WEManager.weManager().cancelEditSafe(this, FaweCache.MAX_CHECKS);
            return BlockTypes.AIR.getDefaultState();
        }
        return this.extent.getBlock(x, y, z);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 pos) {
        if (!this.limit.MAX_CHECKS()) {
            WEManager.weManager().cancelEditSafe(this, FaweCache.MAX_CHECKS);
            return BlockTypes.AIR.getDefaultState().toBaseBlock();
        }
        return this.extent.getFullBlock(pos);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return this.setBlock(location.getBlockX(), location.getBlockY(), location.getBlockZ(), block);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 location) {
        return this.getBlock(location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        final boolean hasNbt = block instanceof BaseBlock && block.hasNbtData();
        if (hasNbt) {
            if (!this.limit.MAX_BLOCKSTATES()) {
                WEManager.weManager().cancelEdit(this, FaweCache.MAX_TILES);
                return false;
            }
            if (!this.limit.MAX_CHANGES()) {
                WEManager.weManager().cancelEdit(this, FaweCache.MAX_CHANGES);
                return false;
            }
            return this.extent.setBlock(x, y, z, block);
        }
        else {
            if (!this.limit.MAX_CHANGES()) {
                WEManager.weManager().cancelEdit(this, FaweCache.MAX_CHANGES);
                return false;
            }
            return this.extent.setBlock(x, y, z, block);
        }
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        if (!this.limit.MAX_CHANGES()) {
            WEManager.weManager().cancelEditSafe(this, FaweCache.MAX_CHANGES);
            return false;
        }
        return super.setBiome(position, biome);
    }
}
