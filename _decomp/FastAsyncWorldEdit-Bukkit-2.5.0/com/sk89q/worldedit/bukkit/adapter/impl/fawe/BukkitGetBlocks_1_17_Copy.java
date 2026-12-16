// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.queue.ITileInput;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.fastasyncworldedit.core.queue.IBlocks;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.world.level.GeneratorAccess;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.world.level.LevelHeightAccessor;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import java.util.Iterator;
import java.util.UUID;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import net.minecraft.world.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.nbt.LazyCompoundTag_1_17;
import com.google.common.base.Suppliers;
import net.minecraft.world.level.block.entity.TileEntity;
import java.util.HashSet;
import java.util.HashMap;
import net.minecraft.world.level.chunk.BiomeStorage;
import net.minecraft.server.level.WorldServer;
import java.util.Set;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.fastasyncworldedit.core.queue.IChunkGet;

public class BukkitGetBlocks_1_17_Copy implements IChunkGet
{
    private final Map<BlockVector3, CompoundTag> tiles;
    private final Set<CompoundTag> entities;
    private final char[][] blocks;
    final WorldServer world;
    private final int minHeight;
    private final int maxHeight;
    private BiomeStorage biomeStorage;
    
    protected BukkitGetBlocks_1_17_Copy(final WorldServer world) {
        this.tiles = new HashMap<BlockVector3, CompoundTag>();
        this.entities = new HashSet<CompoundTag>();
        this.world = world;
        this.minHeight = world.getMinBuildHeight();
        this.maxHeight = world.getMaxBuildHeight() - 1;
        this.blocks = new char[this.getSectionCount()][];
    }
    
    protected void storeTile(final TileEntity tile) {
        this.tiles.put(BlockVector3.at(tile.getPosition().getX(), tile.getPosition().getY(), tile.getPosition().getZ()), new LazyCompoundTag_1_17((Supplier<NBTTagCompound>)Suppliers.memoize(() -> tile.save(new NBTTagCompound()))));
    }
    
    @Override
    public Map<BlockVector3, CompoundTag> getTiles() {
        return this.tiles;
    }
    
    @Nullable
    @Override
    public CompoundTag getTile(final int x, final int y, final int z) {
        return this.tiles.get(BlockVector3.at(x, y, z));
    }
    
    protected void storeEntity(final Entity entity) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        final NBTTagCompound tag = new NBTTagCompound();
        this.entities.add((CompoundTag)adapter.toNative(entity.save(tag)));
    }
    
    @Override
    public Set<CompoundTag> getEntities() {
        return this.entities;
    }
    
    @Override
    public CompoundTag getEntity(final UUID uuid) {
        for (final CompoundTag tag : this.entities) {
            UUID tagUUID;
            if (tag.containsKey("UUID")) {
                final int[] arr = tag.getIntArray("UUID");
                tagUUID = new UUID((long)arr[0] << 32 | ((long)arr[1] & 0xFFFFFFFFL), (long)arr[2] << 32 | ((long)arr[3] & 0xFFFFFFFFL));
            }
            else if (tag.containsKey("UUIDMost")) {
                tagUUID = new UUID(tag.getLong("UUIDMost"), tag.getLong("UUIDLeast"));
            }
            else {
                if (!tag.containsKey("PersistentIDMSB")) {
                    return null;
                }
                tagUUID = new UUID(tag.getLong("PersistentIDMSB"), tag.getLong("PersistentIDLSB"));
            }
            if (uuid.equals(tagUUID)) {
                return tag;
            }
        }
        return null;
    }
    
    @Override
    public boolean isCreateCopy() {
        return false;
    }
    
    @Override
    public void setCreateCopy(final boolean createCopy) {
    }
    
    @Override
    public void setLightingToGet(final char[][] lighting, final int minSectionPosition, final int maxSectionPosition) {
    }
    
    @Override
    public void setSkyLightingToGet(final char[][] lighting, final int minSectionPosition, final int maxSectionPosition) {
    }
    
    @Override
    public void setHeightmapToGet(final HeightMapType type, final int[] data) {
    }
    
    @Override
    public int getMaxY() {
        return this.maxHeight;
    }
    
    @Override
    public int getMinY() {
        return this.minHeight;
    }
    
    @Override
    public int getMaxSectionPosition() {
        return this.maxHeight >> 4;
    }
    
    @Override
    public int getMinSectionPosition() {
        return this.minHeight >> 4;
    }
    
    protected void storeBiomes(final BiomeStorage biomeStorage) {
        this.biomeStorage = new BiomeStorage(biomeStorage.e, (LevelHeightAccessor)this.world, biomeStorage.a());
    }
    
    @Override
    public BiomeType getBiomeType(final int x, int y, final int z) {
        BiomeBase base = null;
        if (y == -1) {
            for (y = this.world.getMinBuildHeight(); y <= this.world.getMaxBuildHeight(); y += 4) {
                base = this.biomeStorage.getBiome(x >> 2, y >> 2, z >> 2);
                if (base != null) {
                    break;
                }
            }
        }
        else {
            base = this.biomeStorage.getBiome(x >> 2, y >> 2, z >> 2);
        }
        return (base != null) ? BukkitAdapter_1_17.adapt(base, (GeneratorAccess)this.world) : null;
    }
    
    @Override
    public void removeSectionLighting(final int layer, final boolean sky) {
    }
    
    @Override
    public boolean trim(final boolean aggressive, final int layer) {
        return false;
    }
    
    @Override
    public IBlocks reset() {
        return null;
    }
    
    @Override
    public int getSectionCount() {
        return this.world.getSectionsCount();
    }
    
    protected void storeSection(final int layer, final char[] data) {
        this.blocks[layer] = data;
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        final BlockState state = BlockTypesCache.states[this.get(x, y, z)];
        return state.toBaseBlock(this, x, y, z);
    }
    
    @Override
    public boolean hasSection(int layer) {
        layer -= this.getMinSectionPosition();
        return this.blocks[layer] != null;
    }
    
    @Override
    public char[] load(int layer) {
        layer -= this.getMinSectionPosition();
        return this.blocks[layer];
    }
    
    @Override
    public char[] loadIfPresent(int layer) {
        layer -= this.getMinSectionPosition();
        return this.blocks[layer];
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return BlockTypesCache.states[this.get(x, y, z)];
    }
    
    @Override
    public int getSkyLight(final int x, final int y, final int z) {
        return 0;
    }
    
    @Override
    public int getEmittedLight(final int x, final int y, final int z) {
        return 0;
    }
    
    @Override
    public int[] getHeightMap(final HeightMapType type) {
        return new int[0];
    }
    
    @Override
    public <T extends Future<T>> T call(final IChunkSet set, final Runnable finalize) {
        return null;
    }
    
    public char get(final int x, final int y, final int z) {
        final int layer = (y >> 4) - this.getMinSectionPosition();
        final int index = (y & 0xF) << 8 | z << 4 | x;
        return this.blocks[layer][index];
    }
    
    @Override
    public boolean trim(final boolean aggressive) {
        return false;
    }
}
