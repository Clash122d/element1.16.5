// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue;

import com.sk89q.jnbt.NBTUtils;
import java.util.List;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.DoubleTag;
import java.util.ArrayList;
import com.sk89q.jnbt.StringTag;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import java.util.UUID;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.extent.Extent;

public interface IChunkExtent<T extends IChunk> extends Extent
{
    T getOrCreateChunk(final int chunkX, final int chunkZ);
    
    default <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B state) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.setBlock(x & 0xF, y, z & 0xF, state);
    }
    
    default boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.setTile(x & 0xF, y, z & 0xF, tile);
    }
    
    default boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.setBiome(x & 0xF, y, z & 0xF, biome);
    }
    
    default boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        final IChunk chunk = this.getOrCreateChunk(position.getX() >> 4, position.getZ() >> 4);
        return chunk.setBiome(position.getX() & 0xF, position.getY(), position.getZ() & 0xF, biome);
    }
    
    default BlockState getBlock(final int x, final int y, final int z) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.getBlock(x & 0xF, y, z & 0xF);
    }
    
    default BaseBlock getFullBlock(final int x, final int y, final int z) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.getFullBlock(x & 0xF, y, z & 0xF);
    }
    
    default BiomeType getBiomeType(final int x, final int y, final int z) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.getBiomeType(x & 0xF, y, z & 0xF);
    }
    
    default BiomeType getBiome(final BlockVector3 position) {
        final IChunk chunk = this.getOrCreateChunk(position.getX() >> 4, position.getZ() >> 4);
        return chunk.getBiomeType(position.getX() & 0xF, position.getY(), position.getZ() & 0xF);
    }
    
    default void setSkyLight(final int x, final int y, final int z, final int value) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        chunk.setSkyLight(x & 0xF, y, z & 0xF, value);
    }
    
    default void setBlockLight(final int x, final int y, final int z, final int value) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        chunk.setSkyLight(x & 0xF, y, z & 0xF, value);
    }
    
    default int getSkyLight(final int x, final int y, final int z) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.getSkyLight(x & 0xF, y, z & 0xF);
    }
    
    default int getEmittedLight(final int x, final int y, final int z) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.getEmittedLight(x & 0xF, y, z & 0xF);
    }
    
    default int getBrightness(final int x, final int y, final int z) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.getBrightness(x & 0xF, y, z & 0xF);
    }
    
    default int getOpacity(final int x, final int y, final int z) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        return chunk.getOpacity(x & 0xF, y, z & 0xF);
    }
    
    default Entity createEntity(final Location location, final BaseEntity entity) {
        return this.createEntity(location, entity, UUID.randomUUID());
    }
    
    default Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        final IChunk chunk = this.getOrCreateChunk(location.getBlockX() >> 4, location.getBlockZ() >> 4);
        final Map<String, Tag> map = new HashMap<String, Tag>(entity.getNbtData().getValue());
        map.put("Id", new StringTag(entity.getType().getName()));
        final List<DoubleTag> posList = new ArrayList<DoubleTag>();
        posList.add(new DoubleTag(location.getX()));
        posList.add(new DoubleTag(location.getY()));
        posList.add(new DoubleTag(location.getZ()));
        map.put("Pos", new ListTag(DoubleTag.class, posList));
        NBTUtils.addUUIDToMap(map, uuid);
        chunk.setEntity(new CompoundTag(map));
        return new IChunkEntity(this, location, uuid, entity);
    }
    
    default void removeEntity(final int x, final int y, final int z, final UUID uuid) {
        final IChunk chunk = this.getOrCreateChunk(x >> 4, z >> 4);
        chunk.removeEntity(uuid);
    }
    
    record IChunkEntity(Extent extent, Location location, UUID uuid, BaseEntity base) implements Entity {
        @Override
        public BaseEntity getState() {
            return this.base;
        }
        
        @Override
        public boolean remove() {
            this.extent.removeEntity(this.location.getBlockX(), this.location.getBlockY(), this.location.getBlockZ(), this.uuid);
            return true;
        }
        
        @Override
        public <T> T getFacet(final Class<? extends T> cls) {
            return null;
        }
        
        @Override
        public Location getLocation() {
            return this.location;
        }
        
        @Override
        public boolean setLocation(final Location location) {
            return false;
        }
        
        @Override
        public Extent getExtent() {
            return this.extent;
        }
    }
}
