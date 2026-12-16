// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent;

import com.sk89q.worldedit.function.operation.Operation;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import java.util.Collections;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;

public class NullExtent implements Extent
{
    public static final NullExtent INSTANCE;
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public List<Entity> getEntities(final Region region) {
        return Collections.emptyList();
    }
    
    @Override
    public List<Entity> getEntities() {
        return Collections.emptyList();
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        return null;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        return null;
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return BlockTypes.AIR.getDefaultState();
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.getBlock(position).toBaseBlock();
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return BiomeTypes.THE_VOID;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block) throws WorldEditException {
        return false;
    }
    
    @Override
    public boolean fullySupports3DBiomes() {
        return false;
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        return false;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return false;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return false;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return false;
    }
    
    @Override
    public Extent addProcessor(final IBatchProcessor processor) {
        return this;
    }
    
    @Override
    public Extent addPostProcessor(final IBatchProcessor processor) {
        return this;
    }
    
    @Nullable
    @Override
    public Operation commit() {
        return null;
    }
    
    static {
        INSTANCE = new NullExtent();
    }
}
