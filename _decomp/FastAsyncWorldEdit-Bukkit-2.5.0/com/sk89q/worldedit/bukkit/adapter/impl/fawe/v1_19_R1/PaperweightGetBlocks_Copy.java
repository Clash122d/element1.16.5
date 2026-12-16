// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R1;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.queue.ITileInput;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BaseBlock;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import com.fastasyncworldedit.core.queue.IBlocks;
import net.minecraft.world.level.GeneratorAccess;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import java.util.Iterator;
import java.util.UUID;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import net.minecraft.world.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R1.nbt.PaperweightLazyCompoundTag;
import com.google.common.base.Suppliers;
import java.util.Objects;
import net.minecraft.world.level.block.entity.TileEntity;
import java.util.HashSet;
import java.util.HashMap;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.core.Holder;
import net.minecraft.world.level.chunk.DataPaletteBlock;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.server.level.WorldServer;
import java.util.Set;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.queue.IChunkGet;

public class PaperweightGetBlocks_Copy implements IChunkGet
{
    private static final Logger LOGGER;
    private final Map<BlockVector3, CompoundTag> tiles;
    private final Set<CompoundTag> entities;
    private final char[][] blocks;
    private final int minHeight;
    private final int maxHeight;
    final WorldServer serverLevel;
    final Chunk levelChunk;
    private DataPaletteBlock<Holder<BiomeBase>>[] biomes;
    
    protected PaperweightGetBlocks_Copy(final Chunk levelChunk) {
        this.tiles = new HashMap<BlockVector3, CompoundTag>();
        this.entities = new HashSet<CompoundTag>();
        this.biomes = null;
        this.levelChunk = levelChunk;
        this.serverLevel = levelChunk.q;
        this.minHeight = this.serverLevel.u_();
        this.maxHeight = this.serverLevel.ah() - 1;
        this.blocks = new char[this.getSectionCount()][];
    }
    
    protected void storeTile(final TileEntity blockEntity) {
        final Map<BlockVector3, CompoundTag> tiles = this.tiles;
        final BlockVector3 at = BlockVector3.at(blockEntity.p().u(), blockEntity.p().v(), blockEntity.p().w());
        Objects.requireNonNull(blockEntity);
        tiles.put(at, new PaperweightLazyCompoundTag((Supplier<NBTTagCompound>)Suppliers.memoize(blockEntity::n)));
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
        final NBTTagCompound compoundTag = new NBTTagCompound();
        entity.e(compoundTag);
        this.entities.add((CompoundTag)adapter.toNative(compoundTag));
    }
    
    @Override
    public Set<CompoundTag> getEntities() {
        return this.entities;
    }
    
    @Override
    public CompoundTag getEntity(final UUID uuid) {
        for (final CompoundTag tag : this.entities) {
            if (uuid.equals(tag.getUUID())) {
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
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        final Holder<BiomeBase> biome = (Holder<BiomeBase>)this.biomes[(y >> 4) - this.getMinSectionPosition()].a(x >> 2, (y & 0xF) >> 2, z >> 2);
        return PaperweightPlatformAdapter.adapt(biome, (GeneratorAccess)this.serverLevel);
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
        return this.serverLevel.ai();
    }
    
    protected void storeSection(final int layer, final char[] data) {
        this.blocks[layer] = data;
    }
    
    protected void storeBiomes(final int layer, final PalettedContainerRO<Holder<BiomeBase>> biomeData) {
        if (this.biomes == null) {
            this.biomes = (DataPaletteBlock<Holder<BiomeBase>>[])new DataPaletteBlock[this.getSectionCount()];
        }
        if (biomeData instanceof DataPaletteBlock) {
            final DataPaletteBlock<Holder<BiomeBase>> palettedContainer = (DataPaletteBlock<Holder<BiomeBase>>)biomeData;
            this.biomes[layer] = (DataPaletteBlock<Holder<BiomeBase>>)palettedContainer.d();
        }
        else {
            PaperweightGetBlocks_Copy.LOGGER.error("Cannot correctly save biomes to history. Expected class type {} but got {}", (Object)DataPaletteBlock.class.getSimpleName(), (Object)biomeData.getClass().getSimpleName());
        }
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
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
