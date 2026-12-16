// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Iterator;
import java.util.ArrayList;
import com.sk89q.worldedit.regions.Region;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.history.changeset.AbstractChangeSet;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class HistoryExtent extends AbstractDelegateExtent
{
    private final MutableBlockVector3 mutable;
    private AbstractChangeSet changeSet;
    
    public HistoryExtent(final Extent extent, final AbstractChangeSet changeSet) {
        super(extent);
        this.mutable = new MutableBlockVector3();
        Preconditions.checkNotNull((Object)changeSet);
        this.changeSet = changeSet;
    }
    
    public AbstractChangeSet getChangeSet() {
        return this.changeSet;
    }
    
    @Override
    public void setChangeSet(final AbstractChangeSet fcs) {
        this.changeSet = fcs;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        final BaseBlock previous = this.getFullBlock(x, y, z);
        if (previous.getInternalId() == block.getInternalId() && !previous.hasNbtData() && block instanceof BaseBlock && !block.hasNbtData()) {
            return false;
        }
        this.changeSet.add(x, y, z, previous, block.toBaseBlock());
        return this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return this.setBlock(location.getBlockX(), location.getBlockY(), location.getBlockZ(), block);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity state) {
        final Entity entity = super.createEntity(location, state);
        if (state != null) {
            this.changeSet.addEntityCreate(state.getNbtData());
        }
        return entity;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity state, final UUID uuid) {
        final Entity entity = super.createEntity(location, state, uuid);
        if (state != null) {
            this.changeSet.addEntityCreate(state.getNbtData());
        }
        return entity;
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        return this.wrapEntities(super.getEntities());
    }
    
    @Override
    public List<? extends Entity> getEntities(final Region region) {
        return this.wrapEntities(super.getEntities(region));
    }
    
    private List<? extends Entity> wrapEntities(final List<? extends Entity> entities) {
        final List<Entity> newList = new ArrayList<Entity>(entities.size());
        for (final Entity entity : entities) {
            newList.add(new TrackedEntity(entity));
        }
        return newList;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType newBiome) {
        final BiomeType oldBiome = this.getBiome(position);
        if (!oldBiome.getId().equals(newBiome.getId())) {
            this.changeSet.addBiomeChange(position.getBlockX(), position.getBlockY(), position.getBlockZ(), oldBiome, newBiome);
            return this.getExtent().setBiome(position, newBiome);
        }
        return false;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType newBiome) {
        final BiomeType oldBiome = this.getBiome(this.mutable.setComponents(x, y, z));
        if (!oldBiome.getId().equals(newBiome.getId())) {
            this.changeSet.addBiomeChange(x, y, z, oldBiome, newBiome);
            return this.getExtent().setBiome(x, y, z, newBiome);
        }
        return false;
    }
    
    @Override
    public Extent disableHistory() {
        return this.getExtent();
    }
    
    public class TrackedEntity implements Entity
    {
        private final Entity entity;
        
        private TrackedEntity(final Entity entity) {
            this.entity = entity;
        }
        
        @Override
        public BaseEntity getState() {
            return this.entity.getState();
        }
        
        @Override
        public Location getLocation() {
            return this.entity.getLocation();
        }
        
        @Override
        public Extent getExtent() {
            return this.entity.getExtent();
        }
        
        @Override
        public boolean remove() {
            final Location location = this.entity.getLocation();
            final BaseEntity state = this.entity.getState();
            final boolean success = this.entity.remove();
            if (state != null && success) {
                HistoryExtent.this.changeSet.addEntityRemove(state.getNbtData());
            }
            return success;
        }
        
        @Nullable
        @Override
        public <T> T getFacet(final Class<? extends T> cls) {
            return this.entity.getFacet(cls);
        }
        
        @Override
        public boolean setLocation(final Location location) {
            return this.entity.setLocation(location);
        }
    }
}
