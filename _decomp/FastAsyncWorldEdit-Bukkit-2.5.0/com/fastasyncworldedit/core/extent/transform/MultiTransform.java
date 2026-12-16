// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import java.util.Iterator;
import java.util.Collection;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public class MultiTransform extends RandomTransform
{
    private ResettableExtent[] extents;
    
    public MultiTransform(final Collection<ResettableExtent> extents) {
        for (final ResettableExtent extent : extents) {
            this.add(extent, 1.0);
        }
    }
    
    public MultiTransform() {
        this.extents = new ResettableExtent[0];
    }
    
    @Override
    public void add(final ResettableExtent extent, final double chance) {
        super.add(extent, chance);
        this.extents = this.getExtents().toArray(new ResettableExtent[0]);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        boolean result = false;
        for (final AbstractDelegateExtent extent : this.extents) {
            result |= extent.setBlock(x, y, z, block);
        }
        return result;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 location, final T block) throws WorldEditException {
        boolean result = false;
        for (final AbstractDelegateExtent extent : this.extents) {
            result |= extent.setBlock(location, block);
        }
        return result;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        boolean result = false;
        for (final AbstractDelegateExtent extent : this.extents) {
            result |= extent.setBiome(position, biome);
        }
        return result;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        boolean result = false;
        for (final AbstractDelegateExtent extent : this.extents) {
            result |= extent.setBiome(x, y, z, biome);
        }
        return result;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        Entity created = null;
        for (final AbstractDelegateExtent extent : this.extents) {
            created = extent.createEntity(location, entity);
        }
        return created;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        Entity created = null;
        for (final AbstractDelegateExtent extent : this.extents) {
            created = extent.createEntity(location, entity, uuid);
        }
        return created;
    }
}
