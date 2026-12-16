// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session.request;

import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.Extent;

public class RequestExtent implements Extent
{
    private Request request;
    
    protected Extent getExtent() {
        if (this.request == null || !this.request.isValid()) {
            this.request = Request.request();
        }
        final EditSession editSession = this.request.getEditSession();
        return (Extent)((editSession == null) ? this.request.getWorld() : editSession);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.getExtent().getMinimumPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.getExtent().getMaximumPoint();
    }
    
    @Override
    public List<? extends Entity> getEntities(final Region region) {
        return this.getExtent().getEntities(region);
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        return this.getExtent().getEntities();
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        return this.getExtent().createEntity(location, entity);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        return this.getExtent().createEntity(location, entity, uuid);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return this.getExtent().getBlock(position);
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.getExtent().getFullBlock(position);
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.getExtent().getBiome(position);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final BlockVector3 position, final T block) throws WorldEditException {
        return this.getExtent().setBlock(position, block);
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.getExtent().setBlock(x, y, z, block);
    }
    
    @Override
    public boolean fullySupports3DBiomes() {
        return this.getExtent().fullySupports3DBiomes();
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        return this.getExtent().setTile(x, y, z, tile);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        return this.getExtent().setBiome(position, biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Nullable
    @Override
    public Operation commit() {
        final Operation commit = this.getExtent().commit();
        this.request = null;
        return commit;
    }
}
