// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import java.util.EnumSet;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.google.common.collect.Multimaps;
import java.util.Map;
import java.util.Collections;
import com.sk89q.worldedit.util.collection.BlockMap;
import com.google.common.collect.SetMultimap;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Set;

public class TracingExtent extends AbstractDelegateExtent
{
    private final Set<BlockVector3> touchedLocations;
    private final SetMultimap<BlockVector3, Action> failedActions;
    
    public TracingExtent(final Extent extent) {
        super(extent);
        this.touchedLocations = Collections.newSetFromMap((Map<BlockVector3, Boolean>)BlockMap.create());
        this.failedActions = (SetMultimap<BlockVector3, Action>)Multimaps.newSetMultimap((Map)BlockMap.create(), () -> EnumSet.noneOf(Action.class));
    }
    
    public boolean isActive() {
        return !this.touchedLocations.isEmpty();
    }
    
    public Set<BlockVector3> getTouchedLocations() {
        return Collections.unmodifiableSet((Set<? extends BlockVector3>)this.touchedLocations);
    }
    
    public SetMultimap<BlockVector3, Action> getFailedActions() {
        return (SetMultimap<BlockVector3, Action>)Multimaps.unmodifiableSetMultimap((SetMultimap)this.failedActions);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 location, final T block) throws WorldEditException {
        this.touchedLocations.add(location);
        final boolean result = super.setBlock(location, block);
        if (!result) {
            this.failedActions.put((Object)location, (Object)Action.SET_BLOCK);
        }
        return result;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        this.touchedLocations.add(position);
        final boolean result = super.setBiome(position, biome);
        if (!result) {
            this.failedActions.put((Object)position, (Object)Action.SET_BIOME);
        }
        return result;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        final BlockVector3 blockVector3 = location.toVector().toBlockPoint();
        this.touchedLocations.add(blockVector3);
        final Entity result = super.createEntity(location, entity);
        if (result == null) {
            this.failedActions.put((Object)blockVector3, (Object)Action.CREATE_ENTITY);
        }
        return result;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        final BlockVector3 blockVector3 = location.toVector().toBlockPoint();
        this.touchedLocations.add(blockVector3);
        final Entity result = super.createEntity(location, entity, uuid);
        if (result == null) {
            this.failedActions.put((Object)blockVector3, (Object)Action.CREATE_ENTITY);
        }
        return result;
    }
    
    @Override
    public String toString() {
        return "TracingExtent{delegate=" + this.getExtent();
    }
    
    public enum Action
    {
        SET_BLOCK, 
        SET_BIOME, 
        CREATE_ENTITY;
    }
}
