// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import com.sk89q.worldedit.history.change.EntityRemove;
import java.util.Iterator;
import java.util.ArrayList;
import com.sk89q.worldedit.regions.Region;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.history.change.EntityCreate;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.history.change.BiomeChange3D;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.history.change.Change;
import com.sk89q.worldedit.history.change.BlockChange;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.history.changeset.ChangeSet;

public class ChangeSetExtent extends AbstractDelegateExtent
{
    private final ChangeSet changeSet;
    
    public ChangeSetExtent(final Extent extent, final ChangeSet changeSet) {
        super(extent);
        Preconditions.checkNotNull((Object)changeSet);
        this.changeSet = changeSet;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        final BaseBlock previous = this.getFullBlock(location);
        this.changeSet.add(new BlockChange(location, (BP)previous, (BC)block));
        return super.setBlock(location, block);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        final BiomeType previous = this.getBiome(position);
        this.changeSet.add(new BiomeChange3D(position, previous, biome));
        return super.setBiome(position, biome);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity state) {
        final Entity entity = super.createEntity(location, state);
        if (entity != null) {
            this.changeSet.add(new EntityCreate(location, entity.getState(), entity));
        }
        return entity;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity state, final UUID uuid) {
        final Entity entity = super.createEntity(location, state, uuid);
        if (entity != null) {
            this.changeSet.add(new EntityCreate(location, entity.getState(), entity));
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
    
    private class TrackedEntity implements Entity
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
        public boolean setLocation(final Location location) {
            return this.entity.setLocation(location);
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
                ChangeSetExtent.this.changeSet.add(new EntityRemove(location, state));
            }
            return success;
        }
        
        @Nullable
        @Override
        public <T> T getFacet(final Class<? extends T> cls) {
            return this.entity.getFacet(cls);
        }
    }
}
