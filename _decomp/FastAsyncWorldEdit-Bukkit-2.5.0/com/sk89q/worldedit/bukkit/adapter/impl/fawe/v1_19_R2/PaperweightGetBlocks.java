// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2;

import net.minecraft.world.level.lighting.LightEngine;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.concurrent.Semaphore;
import net.minecraft.world.level.chunk.DataPaletteHash;
import net.minecraft.world.level.chunk.DataPaletteLinear;
import net.minecraft.world.level.chunk.DataPalette;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.util.ZeroBitStorage;
import net.minecraft.util.DataBits;
import com.fastasyncworldedit.core.FaweCache;
import java.util.concurrent.Callable;
import com.fastasyncworldedit.core.queue.implementation.QueueHandler;
import com.fastasyncworldedit.bukkit.adapter.DelegateSemaphore;
import com.fastasyncworldedit.core.Fawe;
import net.minecraft.nbt.NBTTagInt;
import org.bukkit.event.entity.CreatureSpawnEvent;
import com.sk89q.worldedit.internal.Constants;
import net.minecraft.world.entity.EntityTypes;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.StringTag;
import java.util.Collection;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.HashSet;
import org.bukkit.block.Block;
import io.papermc.paper.event.block.BeaconDeactivatedEvent;
import org.bukkit.craftbukkit.v1_19_R2.block.CraftBlock;
import net.minecraft.sounds.SoundEffects;
import net.minecraft.world.level.chunk.DataPaletteBlock;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import java.util.ArrayList;
import net.minecraft.world.level.block.entity.TileEntityBeacon;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import java.util.HashMap;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import javax.annotation.Nonnull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.nbt.NBTBase;
import com.sk89q.jnbt.Tag;
import java.util.List;
import java.util.AbstractSet;
import java.util.Set;
import java.util.Iterator;
import net.minecraft.world.entity.Entity;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import java.util.UUID;
import com.fastasyncworldedit.core.util.collection.AdaptedMap;
import java.util.Collections;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2.nbt.PaperweightLazyCompoundTag;
import com.google.common.base.Suppliers;
import java.util.Objects;
import java.util.Arrays;
import net.minecraft.core.SectionPosition;
import net.minecraft.world.level.GeneratorAccess;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.world.level.chunk.IChunkAccess;
import net.minecraft.world.level.levelgen.HeightMap;
import com.fastasyncworldedit.core.math.BitArrayUnstretched;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import net.minecraft.world.level.EnumSkyBlock;
import com.fastasyncworldedit.core.queue.IChunkGet;
import net.minecraft.core.registries.Registries;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import org.bukkit.World;
import net.minecraft.world.level.chunk.NibbleArray;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.world.level.chunk.ChunkSection;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.core.IRegistry;
import net.minecraft.server.level.WorldServer;
import java.util.concurrent.locks.ReadWriteLock;
import com.sk89q.jnbt.CompoundTag;
import net.minecraft.world.level.block.entity.TileEntity;
import com.sk89q.worldedit.math.BlockVector3;
import net.minecraft.core.BlockPosition;
import java.util.function.Function;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.bukkit.adapter.BukkitGetBlocks;
import com.fastasyncworldedit.core.queue.implementation.blocks.CharGetBlocks;

public class PaperweightGetBlocks extends CharGetBlocks implements BukkitGetBlocks
{
    private static final Logger LOGGER;
    private static final Function<BlockPosition, BlockVector3> posNms2We;
    private static final Function<TileEntity, CompoundTag> nmsTile2We;
    private final PaperweightFaweAdapter adapter;
    private final ReadWriteLock sectionLock;
    private final WorldServer serverLevel;
    private final int chunkX;
    private final int chunkZ;
    private final int minHeight;
    private final int maxHeight;
    private final int minSectionPosition;
    private final int maxSectionPosition;
    private final IRegistry<BiomeBase> biomeRegistry;
    private final Registry<Holder<BiomeBase>> biomeHolderIdMap;
    private ChunkSection[] sections;
    private Chunk levelChunk;
    private NibbleArray[] blockLight;
    private NibbleArray[] skyLight;
    private boolean createCopy;
    private PaperweightGetBlocks_Copy copy;
    private boolean forceLoadSections;
    private boolean lightUpdate;
    
    public PaperweightGetBlocks(final World world, final int chunkX, final int chunkZ) {
        this(((CraftWorld)world).getHandle(), chunkX, chunkZ);
    }
    
    public PaperweightGetBlocks(final WorldServer serverLevel, final int chunkX, final int chunkZ) {
        super(serverLevel.v_() >> 4, serverLevel.ai() - 1 >> 4);
        this.adapter = (PaperweightFaweAdapter)WorldEditPlugin.getInstance().getBukkitImplAdapter();
        this.sectionLock = new ReentrantReadWriteLock();
        this.createCopy = false;
        this.copy = null;
        this.forceLoadSections = true;
        this.lightUpdate = false;
        this.serverLevel = serverLevel;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.minHeight = serverLevel.v_();
        this.maxHeight = serverLevel.ai() - 1;
        this.minSectionPosition = this.minHeight >> 4;
        this.maxSectionPosition = this.maxHeight >> 4;
        this.skyLight = new NibbleArray[this.getSectionCount()];
        this.blockLight = new NibbleArray[this.getSectionCount()];
        this.biomeRegistry = (IRegistry<BiomeBase>)serverLevel.s().d(Registries.al);
        this.biomeHolderIdMap = (Registry<Holder<BiomeBase>>)this.biomeRegistry.t();
    }
    
    public int getChunkX() {
        return this.chunkX;
    }
    
    public int getChunkZ() {
        return this.chunkZ;
    }
    
    @Override
    public boolean isCreateCopy() {
        return this.createCopy;
    }
    
    @Override
    public void setCreateCopy(final boolean createCopy) {
        this.createCopy = createCopy;
    }
    
    @Override
    public IChunkGet getCopy() {
        return this.copy;
    }
    
    @Override
    public void setLightingToGet(final char[][] light, final int minSectionPosition, final int maxSectionPosition) {
        if (light != null) {
            this.lightUpdate = true;
            try {
                this.fillLightNibble(light, EnumSkyBlock.b, minSectionPosition, maxSectionPosition);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void setSkyLightingToGet(final char[][] light, final int minSectionPosition, final int maxSectionPosition) {
        if (light != null) {
            this.lightUpdate = true;
            try {
                this.fillLightNibble(light, EnumSkyBlock.a, minSectionPosition, maxSectionPosition);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void setHeightmapToGet(final HeightMapType type, final int[] data) {
        final BitArrayUnstretched bitArray = new BitArrayUnstretched(MathMan.log2nlz(this.getChunk().w_() + 1), 256);
        bitArray.fromRaw(data);
        final HeightMap.Type nativeType = HeightMap.Type.valueOf(type.name());
        final HeightMap heightMap = this.getChunk().g.get(nativeType);
        heightMap.a((IChunkAccess)this.getChunk(), nativeType, bitArray.getData());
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
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        final ChunkSection section = this.getSections(false)[(y >> 4) - this.getMinSectionPosition()];
        final Holder<BiomeBase> biomes = (Holder<BiomeBase>)section.c(x >> 2, (y & 0xF) >> 2, z >> 2);
        return PaperweightPlatformAdapter.adapt(biomes, (GeneratorAccess)this.serverLevel);
    }
    
    @Override
    public void removeSectionLighting(final int layer, final boolean sky) {
        final SectionPosition sectionPos = SectionPosition.a(this.getChunk().f(), layer);
        final NibbleArray dataLayer = this.serverLevel.k().a().a(EnumSkyBlock.b).a(sectionPos);
        if (dataLayer != null) {
            this.lightUpdate = true;
            synchronized (dataLayer) {
                final byte[] bytes = dataLayer.a();
                Arrays.fill(bytes, (byte)0);
            }
        }
        if (sky) {
            final SectionPosition sectionPos2 = SectionPosition.a(this.getChunk().f(), layer);
            final NibbleArray dataLayer2 = this.serverLevel.k().a().a(EnumSkyBlock.a).a(sectionPos2);
            if (dataLayer2 != null) {
                this.lightUpdate = true;
                synchronized (dataLayer2) {
                    final byte[] bytes2 = dataLayer2.a();
                    Arrays.fill(bytes2, (byte)0);
                }
            }
        }
    }
    
    @Override
    public CompoundTag getTile(final int x, final int y, final int z) {
        final TileEntity blockEntity = this.getChunk().c_(new BlockPosition((x & 0xF) + (this.chunkX << 4), y, (z & 0xF) + (this.chunkZ << 4)));
        if (blockEntity == null) {
            return null;
        }
        final TileEntity obj = blockEntity;
        Objects.requireNonNull(obj);
        return new PaperweightLazyCompoundTag((Supplier<NBTTagCompound>)Suppliers.memoize(obj::n));
    }
    
    @Override
    public Map<BlockVector3, CompoundTag> getTiles() {
        final Map<BlockPosition, TileEntity> nmsTiles = this.getChunk().E();
        if (nmsTiles.isEmpty()) {
            return Collections.emptyMap();
        }
        return AdaptedMap.immutable(nmsTiles, PaperweightGetBlocks.posNms2We, PaperweightGetBlocks.nmsTile2We);
    }
    
    @Override
    public int getSkyLight(final int x, final int y, final int z) {
        final int layer = y >> 4;
        final int alayer = layer - this.getMinSectionPosition();
        if (this.skyLight[alayer] == null) {
            final SectionPosition sectionPos = SectionPosition.a(this.getChunk().f(), layer);
            NibbleArray dataLayer = this.serverLevel.k().a().a(EnumSkyBlock.a).a(sectionPos);
            if (dataLayer == null) {
                final byte[] LAYER_COUNT = new byte[2048];
                Arrays.fill(LAYER_COUNT, (byte)15);
                dataLayer = new NibbleArray(LAYER_COUNT);
                ((LightEngine)this.serverLevel.k().a()).a(EnumSkyBlock.b, sectionPos, dataLayer, true);
            }
            this.skyLight[alayer] = dataLayer;
        }
        return this.skyLight[alayer].a(x & 0xF, y & 0xF, z & 0xF);
    }
    
    @Override
    public int getEmittedLight(final int x, final int y, final int z) {
        final int layer = y >> 4;
        final int alayer = layer - this.getMinSectionPosition();
        if (this.blockLight[alayer] == null) {
            this.serverLevel.b(new BlockPosition(1, 1, 1), 5);
            final SectionPosition sectionPos = SectionPosition.a(this.getChunk().f(), layer);
            NibbleArray dataLayer = this.serverLevel.k().a().a(EnumSkyBlock.b).a(sectionPos);
            if (dataLayer == null) {
                final byte[] LAYER_COUNT = new byte[2048];
                Arrays.fill(LAYER_COUNT, (byte)15);
                dataLayer = new NibbleArray(LAYER_COUNT);
                ((LightEngine)this.serverLevel.k().a()).a(EnumSkyBlock.b, sectionPos, dataLayer, true);
            }
            this.blockLight[alayer] = dataLayer;
        }
        return this.blockLight[alayer].a(x & 0xF, y & 0xF, z & 0xF);
    }
    
    @Override
    public int[] getHeightMap(final HeightMapType type) {
        final long[] longArray = this.getChunk().g.get(HeightMap.Type.valueOf(type.name())).a();
        final BitArrayUnstretched bitArray = new BitArrayUnstretched(9, 256, longArray);
        return bitArray.toRaw(new int[256]);
    }
    
    @Override
    public CompoundTag getEntity(final UUID uuid) {
        final Entity entity = this.serverLevel.a(uuid);
        if (entity != null) {
            final org.bukkit.entity.Entity bukkitEnt = (org.bukkit.entity.Entity)entity.getBukkitEntity();
            return BukkitAdapter.adapt(bukkitEnt).getState().getNbtData();
        }
        for (final CompoundTag tag : this.getEntities()) {
            if (uuid.equals(tag.getUUID())) {
                return tag;
            }
        }
        return null;
    }
    
    @Override
    public Set<CompoundTag> getEntities() {
        final List<Entity> entities = PaperweightPlatformAdapter.getEntities(this.getChunk());
        if (entities.isEmpty()) {
            return Collections.emptySet();
        }
        final int size = entities.size();
        return new AbstractSet<CompoundTag>() {
            @Override
            public int size() {
                return size;
            }
            
            @Override
            public boolean isEmpty() {
                return false;
            }
            
            @Override
            public boolean contains(final Object get) {
                if (get instanceof final CompoundTag getTag) {
                    final UUID getUUID = getTag.getUUID();
                    for (final Entity entity : entities) {
                        final UUID uuid = entity.cs();
                        if (uuid.equals(getUUID)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }
            
            @Nonnull
            @Override
            public Iterator<CompoundTag> iterator() {
                final Iterable<CompoundTag> result = (Iterable<CompoundTag>)entities.stream().map(input -> {
                    final NBTTagCompound tag = new NBTTagCompound();
                    input.e(tag);
                    return (Tag)PaperweightGetBlocks.this.adapter.toNative((NBTBase)tag);
                }).collect(Collectors.toList());
                return result.iterator();
            }
        };
    }
    
    private void removeEntity(final Entity entity) {
        entity.ak();
    }
    
    public Chunk ensureLoaded(final WorldServer nmsWorld, final int chunkX, final int chunkZ) {
        return PaperweightPlatformAdapter.ensureLoaded(nmsWorld, chunkX, chunkZ);
    }
    
    @Override
    public synchronized <T extends Future<T>> T call(final IChunkSet set, final Runnable finalizer) {
        this.forceLoadSections = false;
        this.copy = (this.createCopy ? new PaperweightGetBlocks_Copy(this.levelChunk) : null);
        try {
            final WorldServer nmsWorld = this.serverLevel;
            final Chunk nmsChunk = this.ensureLoaded(nmsWorld, this.chunkX, this.chunkZ);
            final Map<BlockPosition, TileEntity> chunkTiles = new HashMap<BlockPosition, TileEntity>(nmsChunk.E());
            List<TileEntity> beacons = null;
            if (!chunkTiles.isEmpty()) {
                for (final Map.Entry<BlockPosition, TileEntity> entry : chunkTiles.entrySet()) {
                    final BlockPosition pos = entry.getKey();
                    final int lx = pos.u() & 0xF;
                    final int ly = pos.v();
                    final int lz = pos.w() & 0xF;
                    final int layer = ly >> 4;
                    if (!set.hasSection(layer)) {
                        continue;
                    }
                    final int ordinal = set.getBlock(lx, ly, lz).getOrdinal();
                    if (ordinal == 0) {
                        continue;
                    }
                    final TileEntity tile = entry.getValue();
                    if (PaperLib.isPaper() && tile instanceof TileEntityBeacon) {
                        if (beacons == null) {
                            beacons = new ArrayList<TileEntity>();
                        }
                        beacons.add(tile);
                        PaperweightPlatformAdapter.removeBeacon(tile, nmsChunk);
                    }
                    else {
                        nmsChunk.d(tile.p());
                        if (!this.createCopy) {
                            continue;
                        }
                        this.copy.storeTile(tile);
                    }
                }
            }
            final BiomeType[][] biomes = set.getBiomes();
            int bitMask = 0;
            synchronized (nmsChunk) {
                final ChunkSection[] levelChunkSections = nmsChunk.d();
                for (int layerNo = this.getMinSectionPosition(); layerNo <= this.getMaxSectionPosition(); ++layerNo) {
                    final int getSectionIndex = layerNo - this.getMinSectionPosition();
                    final int setSectionIndex = layerNo - set.getMinSectionPosition();
                    if (!set.hasSection(layerNo)) {
                        if (biomes != null) {
                            if (layerNo >= set.getMinSectionPosition()) {
                                if (layerNo <= set.getMaxSectionPosition()) {
                                    if (biomes[setSectionIndex] != null) {
                                        synchronized (super.sectionLocks[getSectionIndex]) {
                                            ChunkSection existingSection = levelChunkSections[getSectionIndex];
                                            if (this.createCopy && existingSection != null) {
                                                this.copy.storeBiomes(getSectionIndex, (PalettedContainerRO<Holder<BiomeBase>>)existingSection.j());
                                            }
                                            if (existingSection == null) {
                                                final DataPaletteBlock<Holder<BiomeBase>> biomeData = PaperweightPlatformAdapter.getBiomePalettedContainer(biomes[setSectionIndex], this.biomeHolderIdMap);
                                                final ChunkSection newSection = PaperweightPlatformAdapter.newChunkSection(layerNo, new char[4096], this.adapter, this.biomeRegistry, biomeData);
                                                if (PaperweightPlatformAdapter.setSectionAtomic(levelChunkSections, null, newSection, getSectionIndex)) {
                                                    this.updateGet(nmsChunk, levelChunkSections, newSection, new char[4096], getSectionIndex);
                                                }
                                                else {
                                                    existingSection = levelChunkSections[getSectionIndex];
                                                    if (existingSection == null) {
                                                        PaperweightGetBlocks.LOGGER.error("Skipping invalid null section. chunk: {}, {} layer: {}", (Object)this.chunkX, (Object)this.chunkZ, (Object)getSectionIndex);
                                                    }
                                                }
                                            }
                                            else {
                                                this.setBiomesToPalettedContainer(biomes, setSectionIndex, (PalettedContainerRO<Holder<BiomeBase>>)existingSection.j());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else {
                        bitMask |= 1 << getSectionIndex;
                        final char[] tmp = set.load(layerNo);
                        final char[] setArr = new char[4096];
                        System.arraycopy(tmp, 0, setArr, 0, 4096);
                        synchronized (super.sectionLocks[getSectionIndex]) {
                            ChunkSection existingSection2 = levelChunkSections[getSectionIndex];
                            if (existingSection2 != null) {
                                PaperweightPlatformAdapter.clearCounts(existingSection2);
                                if (PaperLib.isPaper()) {
                                    existingSection2.tickingList.clear();
                                }
                            }
                            if (this.createCopy) {
                                final char[] tmpLoad = this.loadPrivately(layerNo);
                                final char[] copyArr = new char[4096];
                                System.arraycopy(tmpLoad, 0, copyArr, 0, 4096);
                                this.copy.storeSection(getSectionIndex, copyArr);
                                if (biomes != null && existingSection2 != null) {
                                    this.copy.storeBiomes(getSectionIndex, (PalettedContainerRO<Holder<BiomeBase>>)existingSection2.j());
                                }
                            }
                            if (existingSection2 == null) {
                                final DataPaletteBlock<Holder<BiomeBase>> biomeData2 = (DataPaletteBlock<Holder<BiomeBase>>)((biomes == null) ? new DataPaletteBlock((Registry)this.biomeHolderIdMap, (Object)this.biomeHolderIdMap.b(WorldEditPlugin.getInstance().getBukkitImplAdapter().getInternalBiomeId(BiomeTypes.PLAINS)), DataPaletteBlock.d.e, (Object[])null) : PaperweightPlatformAdapter.getBiomePalettedContainer(biomes[setSectionIndex], this.biomeHolderIdMap));
                                final ChunkSection newSection = PaperweightPlatformAdapter.newChunkSection(layerNo, setArr, this.adapter, this.biomeRegistry, biomeData2);
                                if (PaperweightPlatformAdapter.setSectionAtomic(levelChunkSections, null, newSection, getSectionIndex)) {
                                    this.updateGet(nmsChunk, levelChunkSections, newSection, setArr, getSectionIndex);
                                    continue;
                                }
                                existingSection2 = levelChunkSections[getSectionIndex];
                                if (existingSection2 == null) {
                                    PaperweightGetBlocks.LOGGER.error("Skipping invalid null section. chunk: {}, {} layer: {}", (Object)this.chunkX, (Object)this.chunkZ, (Object)getSectionIndex);
                                    continue;
                                }
                            }
                            PaperweightPlatformAdapter.clearCounts(existingSection2);
                            if (PaperLib.isPaper()) {
                                existingSection2.tickingList.clear();
                            }
                            final DelegateSemaphore lock = PaperweightPlatformAdapter.applyLock(existingSection2);
                            synchronized (lock) {
                                lock.acquire();
                                lock.release();
                                try {
                                    this.sectionLock.writeLock().lock();
                                    if (this.getChunk() != nmsChunk) {
                                        this.levelChunk = nmsChunk;
                                        this.sections = null;
                                        this.reset();
                                    }
                                    else if (existingSection2 != this.getSections(false)[getSectionIndex]) {
                                        this.sections[getSectionIndex] = existingSection2;
                                        this.reset();
                                    }
                                    else if (!Arrays.equals(this.update(getSectionIndex, new char[4096], true), this.loadPrivately(layerNo))) {
                                        this.reset(layerNo);
                                    }
                                }
                                finally {
                                    this.sectionLock.writeLock().unlock();
                                }
                                final DataPaletteBlock<Holder<BiomeBase>> biomeData3 = this.setBiomesToPalettedContainer(biomes, setSectionIndex, (PalettedContainerRO<Holder<BiomeBase>>)existingSection2.j());
                                final ChunkSection newSection = PaperweightPlatformAdapter.newChunkSection(layerNo, this::loadPrivately, setArr, this.adapter, this.biomeRegistry, biomeData3);
                                if (!PaperweightPlatformAdapter.setSectionAtomic(levelChunkSections, existingSection2, newSection, getSectionIndex)) {
                                    PaperweightGetBlocks.LOGGER.error("Skipping invalid null section. chunk: {}, {} layer: {}", (Object)this.chunkX, (Object)this.chunkZ, (Object)getSectionIndex);
                                }
                                else {
                                    this.updateGet(nmsChunk, levelChunkSections, newSection, setArr, getSectionIndex);
                                }
                            }
                        }
                    }
                }
                final Map<HeightMapType, int[]> heightMaps = set.getHeightMaps();
                for (final Map.Entry<HeightMapType, int[]> entry2 : heightMaps.entrySet()) {
                    this.setHeightmapToGet(entry2.getKey(), entry2.getValue());
                }
                this.setLightingToGet(set.getLight(), set.getMinSectionPosition(), set.getMaxSectionPosition());
                this.setSkyLightingToGet(set.getSkyLight(), set.getMinSectionPosition(), set.getMaxSectionPosition());
                Runnable[] syncTasks = null;
                final int bx = this.chunkX << 4;
                final int bz = this.chunkZ << 4;
                if (beacons != null && !beacons.isEmpty()) {
                    final List<TileEntity> finalBeacons = beacons;
                    syncTasks = new Runnable[] { null, null, null, () -> {
                            finalBeacons.iterator();
                            final Iterator iterator3;
                            while (iterator3.hasNext()) {
                                final TileEntity beacon = iterator3.next();
                                TileEntityBeacon.a(beacon.k(), beacon.p(), SoundEffects.bw);
                                new BeaconDeactivatedEvent((Block)CraftBlock.at((GeneratorAccess)beacon.k(), beacon.p())).callEvent();
                            }
                            return;
                        } };
                }
                final Set<UUID> entityRemoves = set.getEntityRemoves();
                if (entityRemoves != null && !entityRemoves.isEmpty()) {
                    if (syncTasks == null) {
                        syncTasks = new Runnable[3];
                    }
                    syncTasks[2] = (() -> {
                        final Set<UUID> entitiesRemoved = new HashSet<UUID>();
                        final List<Entity> entities2 = PaperweightPlatformAdapter.getEntities(nmsChunk);
                        entities2.iterator();
                        final Iterator iterator4;
                        while (iterator4.hasNext()) {
                            final Entity entity = iterator4.next();
                            final UUID uuid = entity.cs();
                            if (entityRemoves.contains(uuid)) {
                                if (this.createCopy) {
                                    this.copy.storeEntity(entity);
                                }
                                this.removeEntity(entity);
                                entitiesRemoved.add(uuid);
                                entityRemoves.remove(uuid);
                            }
                        }
                        if (Settings.settings().EXPERIMENTAL.REMOVE_ENTITY_FROM_WORLD_ON_CHUNK_FAIL) {
                            entityRemoves.iterator();
                            final Iterator iterator5;
                            while (iterator5.hasNext()) {
                                final UUID uuid2 = iterator5.next();
                                final Entity entity2 = (Entity)nmsWorld.F().a(uuid2);
                                if (entity2 != null) {
                                    this.removeEntity(entity2);
                                }
                            }
                        }
                        set.getEntityRemoves().clear();
                        set.getEntityRemoves().addAll(entitiesRemoved);
                        return;
                    });
                }
                final Set<CompoundTag> entities = set.getEntities();
                if (entities != null && !entities.isEmpty()) {
                    if (syncTasks == null) {
                        syncTasks = new Runnable[2];
                    }
                    syncTasks[1] = (() -> {
                        final Iterator<CompoundTag> iterator6 = entities.iterator();
                        while (iterator6.hasNext()) {
                            final CompoundTag nativeTag = iterator6.next();
                            final Map<String, Tag> entityTagMap = nativeTag.getValue();
                            final StringTag idTag = entityTagMap.get("Id");
                            final ListTag posTag = entityTagMap.get("Pos");
                            final ListTag rotTag = entityTagMap.get("Rotation");
                            if (idTag == null || posTag == null || rotTag == null) {
                                PaperweightGetBlocks.LOGGER.error("Unknown entity tag: {}", (Object)nativeTag);
                            }
                            else {
                                final double x = posTag.getDouble(0);
                                final double y = posTag.getDouble(1);
                                final double z = posTag.getDouble(2);
                                final float yaw = rotTag.getFloat(0);
                                final float pitch = rotTag.getFloat(1);
                                final String id = idTag.getValue();
                                final EntityTypes<?> type = (EntityTypes<?>)EntityTypes.a(id).orElse(null);
                                if (type != null) {
                                    final Entity entity3 = type.a((net.minecraft.world.level.World)nmsWorld);
                                    if (entity3 != null) {
                                        final NBTTagCompound tag = (NBTTagCompound)this.adapter.fromNative(nativeTag);
                                        Constants.NO_COPY_ENTITY_NBT_FIELDS.iterator();
                                        final Iterator iterator7;
                                        while (iterator7.hasNext()) {
                                            final String name = iterator7.next();
                                            tag.r(name);
                                        }
                                        entity3.g(tag);
                                        entity3.a(x, y, z, yaw, pitch);
                                        entity3.a_(nativeTag.getUUID());
                                        if (!nmsWorld.addFreshEntity(entity3, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
                                            PaperweightGetBlocks.LOGGER.warn("Error creating entity of type `{}` in world `{}` at location `{},{},{}`", (Object)id, (Object)nmsWorld.getWorld().getName(), (Object)x, (Object)y, (Object)z);
                                            iterator6.remove();
                                        }
                                        else {
                                            continue;
                                        }
                                    }
                                    else {
                                        continue;
                                    }
                                }
                                else {
                                    continue;
                                }
                            }
                        }
                        return;
                    });
                }
                final Map<BlockVector3, CompoundTag> tiles = set.getTiles();
                if (tiles != null && !tiles.isEmpty()) {
                    if (syncTasks == null) {
                        syncTasks = new Runnable[] { null };
                    }
                    syncTasks[0] = (() -> {
                        tiles.entrySet().iterator();
                        final Iterator iterator8;
                        while (iterator8.hasNext()) {
                            final Map.Entry<BlockVector3, CompoundTag> entry3 = iterator8.next();
                            final CompoundTag nativeTag2 = entry3.getValue();
                            final BlockVector3 blockHash = entry3.getKey();
                            final int x2 = blockHash.getX() + bx;
                            final int y2 = blockHash.getY();
                            final int z2 = blockHash.getZ() + bz;
                            final BlockPosition pos2 = new BlockPosition(x2, y2, z2);
                            synchronized (nmsWorld) {
                                TileEntity tileEntity = nmsWorld.c_(pos2);
                                if (tileEntity == null || tileEntity.r()) {
                                    nmsWorld.n(pos2);
                                    tileEntity = nmsWorld.c_(pos2);
                                }
                                if (tileEntity != null) {
                                    final NBTTagCompound tag2 = (NBTTagCompound)this.adapter.fromNative(nativeTag2);
                                    tag2.a("x", (NBTBase)NBTTagInt.a(x2));
                                    tag2.a("y", (NBTBase)NBTTagInt.a(y2));
                                    tag2.a("z", (NBTBase)NBTTagInt.a(z2));
                                    tileEntity.a(tag2);
                                }
                                else {
                                    continue;
                                }
                            }
                        }
                        return;
                    });
                }
                Runnable callback;
                if (bitMask == 0 && biomes == null && !this.lightUpdate) {
                    callback = null;
                }
                else {
                    final int finalMask = (bitMask != 0) ? bitMask : (this.lightUpdate ? set.getBitMask() : 0);
                    final boolean finalLightUpdate = this.lightUpdate;
                    callback = (() -> {
                        nmsChunk.b(true);
                        nmsChunk.mustNotSave = false;
                        nmsChunk.a(true);
                        if (Settings.settings().LIGHTING.MODE == 0 || !Settings.settings().LIGHTING.DELAY_PACKET_SENDING) {
                            this.send(finalMask, finalLightUpdate);
                        }
                        if (finalizer != null) {
                            finalizer.run();
                        }
                        return;
                    });
                }
                if (syncTasks != null) {
                    final QueueHandler queueHandler = Fawe.instance().getQueueHandler();
                    final Runnable[] finalSyncTasks = syncTasks;
                    final Callable<Future> chain = () -> {
                        try {
                            int i = 0;
                            for (int length = finalSyncTasks.length; i < length; ++i) {
                                final Runnable task = finalSyncTasks[i];
                                if (task != null) {
                                    task.run();
                                }
                            }
                            if (callback == null) {
                                if (finalizer != null) {
                                    finalizer.run();
                                }
                                return null;
                            }
                            else {
                                return queueHandler.async(callback, (Object)null);
                            }
                        }
                        catch (final Throwable e2) {
                            e2.printStackTrace();
                            throw e2;
                        }
                    };
                    return (T)queueHandler.sync(chain);
                }
                if (callback == null) {
                    if (finalizer != null) {
                        finalizer.run();
                    }
                }
                else {
                    callback.run();
                }
            }
            return null;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
        finally {
            this.forceLoadSections = true;
        }
    }
    
    private void updateGet(final Chunk nmsChunk, final ChunkSection[] chunkSections, final ChunkSection section, final char[] arr, final int layer) {
        try {
            this.sectionLock.writeLock().lock();
            if (this.getChunk() != nmsChunk) {
                this.levelChunk = nmsChunk;
                System.arraycopy(chunkSections, 0, this.sections = new ChunkSection[chunkSections.length], 0, chunkSections.length);
                this.reset();
            }
            if (this.sections == null) {
                System.arraycopy(chunkSections, 0, this.sections = new ChunkSection[chunkSections.length], 0, chunkSections.length);
            }
            if (this.sections[layer] != section) {
                this.sections[layer] = new ChunkSection[] { section }.clone()[0];
            }
        }
        finally {
            this.sectionLock.writeLock().unlock();
        }
        this.blocks[layer] = arr;
    }
    
    private char[] loadPrivately(int layer) {
        layer -= this.getMinSectionPosition();
        if (super.sections[layer] != null) {
            synchronized (super.sectionLocks[layer]) {
                if (super.sections[layer].isFull() && super.blocks[layer] != null) {
                    final char[] blocks = new char[4096];
                    System.arraycopy(super.blocks[layer], 0, blocks, 0, 4096);
                    return blocks;
                }
            }
        }
        return this.update(layer, null, true);
    }
    
    @Override
    public synchronized void send(final int mask, final boolean lighting) {
        PaperweightPlatformAdapter.sendChunk(this.serverLevel, this.chunkX, this.chunkZ, lighting);
    }
    
    @Override
    public char[] update(final int layer, char[] data, final boolean aggressive) {
        final ChunkSection section = this.getSections(aggressive)[layer];
        if (section == null) {
            data = new char[4096];
            Arrays.fill(data, '\u0001');
            return data;
        }
        if (data != null && data.length != 4096) {
            data = new char[4096];
            Arrays.fill(data, '\u0001');
        }
        if (data == null || data == FaweCache.INSTANCE.EMPTY_CHAR_4096) {
            data = new char[4096];
            Arrays.fill(data, '\u0001');
        }
        final Semaphore lock = PaperweightPlatformAdapter.applyLock(section);
        synchronized (lock) {
            try {
                lock.acquire();
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.i();
                final Object dataObject = PaperweightPlatformAdapter.fieldData.get(blocks);
                final DataBits bits = (DataBits)PaperweightPlatformAdapter.fieldStorage.get(dataObject);
                if (bits instanceof ZeroBitStorage) {
                    Arrays.fill(data, this.adapter.adaptToChar((IBlockData)blocks.a(0, 0, 0)));
                    return data;
                }
                final DataPalette<IBlockData> palette = (DataPalette<IBlockData>)PaperweightPlatformAdapter.fieldPalette.get(dataObject);
                final int bitsPerEntry = bits.c();
                final long[] blockStates = bits.a();
                new BitArrayUnstretched(bitsPerEntry, 4096, blockStates).toRaw(data);
                if (palette instanceof DataPaletteLinear || palette instanceof DataPaletteHash) {
                    final int num_palette = palette.b();
                    final char[] paletteToOrdinal = FaweCache.INSTANCE.PALETTE_TO_BLOCK_CHAR.get();
                    try {
                        if (num_palette != 1) {
                            for (int i = 0; i < num_palette; ++i) {
                                final char ordinal = this.ordinal((IBlockData)palette.a(i), this.adapter);
                                paletteToOrdinal[i] = ordinal;
                            }
                            for (int i = 0; i < 4096; ++i) {
                                final char paletteVal = data[i];
                                char val = paletteToOrdinal[paletteVal];
                                if (val == '\uffff') {
                                    val = this.ordinal((IBlockData)palette.a(i), this.adapter);
                                    paletteToOrdinal[i] = val;
                                }
                                data[i] = val;
                            }
                        }
                        else {
                            final char ordinal2 = this.ordinal((IBlockData)palette.a(0), this.adapter);
                            Arrays.fill(data, ordinal2);
                        }
                    }
                    finally {
                        for (int j = 0; j < num_palette; ++j) {
                            paletteToOrdinal[j] = '\uffff';
                        }
                    }
                    return data;
                }
                for (int k = 0; k < 4096; ++k) {
                    final char paletteVal2 = data[k];
                    final char ordinal = this.adapter.ibdIDToOrdinal(paletteVal2);
                    data[k] = ordinal;
                }
                return data;
            }
            catch (final IllegalAccessException | InterruptedException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
            finally {
                lock.release();
            }
        }
    }
    
    private char ordinal(final IBlockData ibd, final PaperweightFaweAdapter adapter) {
        if (ibd == null) {
            return '\u0001';
        }
        return adapter.adaptToChar(ibd);
    }
    
    public ChunkSection[] getSections(boolean force) {
        force &= this.forceLoadSections;
        this.sectionLock.readLock().lock();
        ChunkSection[] tmp = this.sections;
        this.sectionLock.readLock().unlock();
        if (tmp != null) {
            if (!force) {
                return tmp;
            }
        }
        try {
            this.sectionLock.writeLock().lock();
            tmp = this.sections;
            if (tmp == null || force) {
                final ChunkSection[] chunkSections = this.getChunk().d();
                tmp = new ChunkSection[chunkSections.length];
                System.arraycopy(chunkSections, 0, tmp, 0, chunkSections.length);
                this.sections = tmp;
            }
        }
        finally {
            this.sectionLock.writeLock().unlock();
        }
        return tmp;
    }
    
    public Chunk getChunk() {
        Chunk levelChunk = this.levelChunk;
        if (levelChunk == null) {
            synchronized (this) {
                levelChunk = this.levelChunk;
                if (levelChunk == null) {
                    levelChunk = (this.levelChunk = this.ensureLoaded(this.serverLevel, this.chunkX, this.chunkZ));
                }
            }
        }
        return levelChunk;
    }
    
    private void fillLightNibble(final char[][] light, final EnumSkyBlock lightLayer, final int minSectionPosition, final int maxSectionPosition) {
        for (int Y = 0; Y <= maxSectionPosition - minSectionPosition; ++Y) {
            if (light[Y] != null) {
                final SectionPosition sectionPos = SectionPosition.a(this.levelChunk.f(), Y + minSectionPosition);
                NibbleArray dataLayer = this.serverLevel.k().a().a(lightLayer).a(sectionPos);
                if (dataLayer == null) {
                    final byte[] LAYER_COUNT = new byte[2048];
                    Arrays.fill(LAYER_COUNT, (byte)((lightLayer == EnumSkyBlock.a) ? 15 : 0));
                    dataLayer = new NibbleArray(LAYER_COUNT);
                    ((LightEngine)this.serverLevel.k().a()).a(lightLayer, sectionPos, dataLayer, true);
                }
                synchronized (dataLayer) {
                    for (int x = 0; x < 16; ++x) {
                        for (int y = 0; y < 16; ++y) {
                            for (int z = 0; z < 16; ++z) {
                                final int i = y << 8 | z << 4 | x;
                                if (light[Y][i] < '\u0010') {
                                    dataLayer.a(x, y, z, (int)light[Y][i]);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private DataPaletteBlock<Holder<BiomeBase>> setBiomesToPalettedContainer(final BiomeType[][] biomes, final int sectionIndex, final PalettedContainerRO<Holder<BiomeBase>> data) {
        DataPaletteBlock<Holder<BiomeBase>> biomeData;
        if (data instanceof DataPaletteBlock) {
            final DataPaletteBlock<Holder<BiomeBase>> palettedContainer = biomeData = (DataPaletteBlock<Holder<BiomeBase>>)data;
        }
        else {
            PaperweightGetBlocks.LOGGER.warn("Cannot correctly set biomes to world, existing biomes may be lost. Expected class type {} but got {}", (Object)DataPaletteBlock.class.getSimpleName(), (Object)data.getClass().getSimpleName());
            biomeData = (DataPaletteBlock<Holder<BiomeBase>>)data.e();
        }
        final BiomeType[] sectionBiomes;
        if (biomes == null || (sectionBiomes = biomes[sectionIndex]) == null) {
            return biomeData;
        }
        int y = 0;
        int index = 0;
        while (y < 4) {
            for (int z = 0; z < 4; ++z) {
                for (int x = 0; x < 4; ++x, ++index) {
                    final BiomeType biomeType = sectionBiomes[index];
                    if (biomeType != null) {
                        biomeData.c(x, y, z, (Object)this.biomeHolderIdMap.b(WorldEditPlugin.getInstance().getBukkitImplAdapter().getInternalBiomeId(biomeType)));
                    }
                }
            }
            ++y;
        }
        return biomeData;
    }
    
    @Override
    public boolean hasSection(int layer) {
        layer -= this.getMinSectionPosition();
        return this.getSections(false)[layer] != null;
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        this.skyLight = new NibbleArray[this.getSectionCount()];
        this.blockLight = new NibbleArray[this.getSectionCount()];
        if (aggressive) {
            this.sectionLock.writeLock().lock();
            this.sections = null;
            this.levelChunk = null;
            this.sectionLock.writeLock().unlock();
            return super.trim(true);
        }
        if (this.sections == null) {
            return true;
        }
        for (int i = this.getMinSectionPosition(); i <= this.getMaxSectionPosition(); ++i) {
            final int layer = i - this.getMinSectionPosition();
            if (this.hasSection(i)) {
                if (super.sections[layer].isFull()) {
                    final ChunkSection existing = this.getSections(true)[layer];
                    try {
                        final DataPaletteBlock<IBlockData> blocksExisting = (DataPaletteBlock<IBlockData>)existing.i();
                        final Object dataObject = PaperweightPlatformAdapter.fieldData.get(blocksExisting);
                        final DataPalette<IBlockData> palette = (DataPalette<IBlockData>)PaperweightPlatformAdapter.fieldPalette.get(dataObject);
                        if (palette instanceof DataPaletteLinear || palette instanceof DataPaletteHash) {
                            final int paletteSize = palette.b();
                            if (paletteSize != 1) {
                                super.trim(false, i);
                            }
                        }
                        else {
                            super.trim(false, i);
                        }
                    }
                    catch (final IllegalAccessException ignored) {
                        super.trim(false, i);
                    }
                }
            }
        }
        return true;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        posNms2We = (v -> BlockVector3.at(v.u(), v.v(), v.w()));
        nmsTile2We = (tileEntity -> {
            new(com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2.nbt.PaperweightLazyCompoundTag.class)();
            Objects.requireNonNull(tileEntity);
            new PaperweightLazyCompoundTag((Supplier<NBTTagCompound>)Suppliers.memoize(tileEntity::n));
            return;
        });
    }
}
