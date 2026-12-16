// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.NullExtent;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public abstract class SelectTransform extends ResettableExtent
{
    public SelectTransform() {
        super(new NullExtent());
    }
    
    public abstract AbstractDelegateExtent getExtent(final int x, final int y, final int z);
    
    public abstract AbstractDelegateExtent getExtent(final int x, final int z);
    
    public Extent getExtent(final BlockVector3 pos) {
        return this.getExtent(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ());
    }
    
    public Extent getExtent(final BlockVector2 pos) {
        return this.getExtent(pos.getBlockX(), pos.getBlockZ());
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.getExtent(x, y, z).setBlock(x, y, z, block);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 position, final T block) throws WorldEditException {
        return this.getExtent(position).setBlock(position, block);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location position, final BaseEntity entity) {
        return this.getExtent(position.getBlockX(), position.getBlockY(), position.getBlockZ()).createEntity(position, entity);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location position, final BaseEntity entity, final UUID uuid) {
        return this.getExtent(position.getBlockX(), position.getBlockY(), position.getBlockZ()).createEntity(position, entity, uuid);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.getExtent(position).setBiome(position, biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.getExtent(x, y, z).setBiome(x, y, z, biome);
    }
}
