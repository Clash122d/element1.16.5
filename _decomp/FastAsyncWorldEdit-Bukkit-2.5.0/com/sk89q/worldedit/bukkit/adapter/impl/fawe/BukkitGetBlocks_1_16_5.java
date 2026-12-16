// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import com.fastasyncworldedit.bukkit.adapter.IDelegateBukkitImplAdapter;
import net.minecraft.server.v1_16_R3.LightEngine;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import net.minecraft.server.v1_16_R3.DataPaletteBlock;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.DataPaletteHash;
import net.minecraft.server.v1_16_R3.DataPaletteLinear;
import net.minecraft.server.v1_16_R3.DataPalette;
import net.minecraft.server.v1_16_R3.DataBits;
import com.fastasyncworldedit.core.FaweCache;
import java.util.concurrent.Callable;
import com.fastasyncworldedit.core.queue.implementation.QueueHandler;
import com.fastasyncworldedit.bukkit.adapter.DelegateLock;
import com.fastasyncworldedit.core.Fawe;
import net.minecraft.server.v1_16_R3.NBTTagInt;
import org.bukkit.event.entity.CreatureSpawnEvent;
import com.sk89q.worldedit.internal.Constants;
import net.minecraft.server.v1_16_R3.EntityTypes;
import com.sk89q.jnbt.ListTag;
import com.sk89q.jnbt.StringTag;
import java.util.Collection;
import java.util.HashSet;
import org.bukkit.block.Block;
import io.papermc.paper.event.block.BeaconDeactivatedEvent;
import org.bukkit.craftbukkit.v1_16_R3.block.CraftBlock;
import net.minecraft.server.v1_16_R3.SoundEffects;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.IRegistry;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.TileEntityBeacon;
import java.util.HashMap;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.concurrent.Future;
import com.fastasyncworldedit.core.queue.IChunkSet;
import javax.annotation.Nonnull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.server.v1_16_R3.NBTBase;
import com.sk89q.jnbt.Tag;
import java.util.stream.StreamSupport;
import com.google.common.collect.Iterables;
import java.util.AbstractSet;
import java.util.Set;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.v1_16_R3.Entity;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import java.util.UUID;
import com.fastasyncworldedit.core.util.collection.AdaptedMap;
import java.util.Collections;
import java.util.Map;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import java.util.function.Supplier;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.nbt.LazyCompoundTag_1_16_5;
import com.google.common.base.Suppliers;
import java.util.Arrays;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import net.minecraft.server.v1_16_R3.SectionPosition;
import net.minecraft.server.v1_16_R3.BiomeBase;
import net.minecraft.server.v1_16_R3.BiomeStorage;
import net.minecraft.server.v1_16_R3.GeneratorAccess;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.server.v1_16_R3.HeightMap;
import com.fastasyncworldedit.core.math.BitArrayUnstretched;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import net.minecraft.server.v1_16_R3.EnumSkyBlock;
import com.fastasyncworldedit.core.queue.IChunkGet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.World;
import net.minecraft.server.v1_16_R3.NibbleArray;
import net.minecraft.server.v1_16_R3.Chunk;
import net.minecraft.server.v1_16_R3.ChunkSection;
import net.minecraft.server.v1_16_R3.WorldServer;
import java.util.concurrent.locks.ReadWriteLock;
import com.sk89q.jnbt.CompoundTag;
import net.minecraft.server.v1_16_R3.TileEntity;
import com.sk89q.worldedit.math.BlockVector3;
import net.minecraft.server.v1_16_R3.BlockPosition;
import java.util.function.Function;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.bukkit.adapter.BukkitGetBlocks;
import com.fastasyncworldedit.core.queue.implementation.blocks.CharGetBlocks;

public class BukkitGetBlocks_1_16_5 extends CharGetBlocks implements BukkitGetBlocks
{
    private static final Logger LOGGER;
    private static final Function<BlockPosition, BlockVector3> posNms2We;
    private static final Function<TileEntity, CompoundTag> nmsTile2We;
    private final FAWE_Spigot_v1_16_R3 adapter;
    private final ReadWriteLock sectionLock;
    private final WorldServer world;
    private final int chunkX;
    private final int chunkZ;
    private ChunkSection[] sections;
    private Chunk nmsChunk;
    private NibbleArray[] blockLight;
    private NibbleArray[] skyLight;
    private boolean createCopy;
    private BukkitGetBlocks_1_16_5_Copy copy;
    private boolean forceLoadSections;
    private boolean lightUpdate;
    
    public BukkitGetBlocks_1_16_5(final World world, final int chunkX, final int chunkZ) {
        this(((CraftWorld)world).getHandle(), chunkX, chunkZ);
    }
    
    public BukkitGetBlocks_1_16_5(final WorldServer world, final int chunkX, final int chunkZ) {
        super(0, 15);
        this.adapter = (FAWE_Spigot_v1_16_R3)WorldEditPlugin.getInstance().getBukkitImplAdapter();
        this.sectionLock = new ReentrantReadWriteLock();
        this.blockLight = new NibbleArray[16];
        this.skyLight = new NibbleArray[16];
        this.createCopy = false;
        this.copy = null;
        this.forceLoadSections = true;
        this.lightUpdate = false;
        this.world = world;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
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
                this.fillLightNibble(light, EnumSkyBlock.BLOCK);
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
                this.fillLightNibble(light, EnumSkyBlock.SKY);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void setHeightmapToGet(final HeightMapType type, final int[] data) {
        final BitArrayUnstretched bitArray = new BitArrayUnstretched(9, 256);
        bitArray.fromRaw(data);
        this.getChunk().heightMap.get(HeightMap.Type.valueOf(type.name())).a(bitArray.getData());
    }
    
    @Override
    public int getMaxY() {
        return 255;
    }
    
    @Override
    public int getMinY() {
        return 0;
    }
    
    @Override
    public BiomeType getBiomeType(final int x, int y, final int z) {
        final BiomeStorage index = this.getChunk().getBiomeIndex();
        BiomeBase base = null;
        if (y == -1) {
            for (y = 0; y < 256; y += 4) {
                base = index.getBiome(x >> 2, y >> 2, z >> 2);
                if (base != null) {
                    break;
                }
            }
        }
        else {
            base = index.getBiome(x >> 2, y >> 2, z >> 2);
        }
        return (base != null) ? BukkitAdapter_1_16_5.adapt(base, (GeneratorAccess)this.world) : null;
    }
    
    @Override
    public void removeSectionLighting(final int layer, final boolean sky) {
        final SectionPosition sectionPosition = SectionPosition.a(this.getChunk().getPos(), layer);
        final NibbleArray nibble = this.world.getChunkProvider().getLightEngine().a(EnumSkyBlock.BLOCK).a(sectionPosition);
        if (nibble != null) {
            this.lightUpdate = true;
            synchronized (nibble) {
                final byte[] bytes = PaperLib.isPaper() ? nibble.getIfSet() : nibble.asBytes();
                if (!PaperLib.isPaper() || bytes != NibbleArray.EMPTY_NIBBLE) {
                    Arrays.fill(bytes, (byte)0);
                }
            }
        }
        if (sky) {
            final SectionPosition sectionPositionSky = SectionPosition.a(this.getChunk().getPos(), layer);
            final NibbleArray nibbleSky = this.world.getChunkProvider().getLightEngine().a(EnumSkyBlock.SKY).a(sectionPositionSky);
            if (nibbleSky != null) {
                this.lightUpdate = true;
                synchronized (nibbleSky) {
                    final byte[] bytes2 = PaperLib.isPaper() ? nibbleSky.getIfSet() : nibbleSky.asBytes();
                    if (!PaperLib.isPaper() || bytes2 != NibbleArray.EMPTY_NIBBLE) {
                        Arrays.fill(bytes2, (byte)0);
                    }
                }
            }
        }
    }
    
    @Override
    public CompoundTag getTile(final int x, final int y, final int z) {
        final TileEntity tileEntity = this.getChunk().getTileEntity(new BlockPosition((x & 0xF) + (this.chunkX << 4), y, (z & 0xF) + (this.chunkZ << 4)));
        if (tileEntity == null) {
            return null;
        }
        return new LazyCompoundTag_1_16_5((Supplier<NBTTagCompound>)Suppliers.memoize(() -> tileEntity.save(new NBTTagCompound())));
    }
    
    @Override
    public Map<BlockVector3, CompoundTag> getTiles() {
        final Map<BlockPosition, TileEntity> nmsTiles = this.getChunk().getTileEntities();
        if (nmsTiles.isEmpty()) {
            return Collections.emptyMap();
        }
        return AdaptedMap.immutable(nmsTiles, BukkitGetBlocks_1_16_5.posNms2We, BukkitGetBlocks_1_16_5.nmsTile2We);
    }
    
    @Override
    public int getSkyLight(final int x, final int y, final int z) {
        final int layer = y >> 4;
        if (this.skyLight[layer] == null) {
            final SectionPosition sectionPosition = SectionPosition.a(this.getChunk().getPos(), layer);
            NibbleArray nibbleArray = this.world.getChunkProvider().getLightEngine().a(EnumSkyBlock.SKY).a(sectionPosition);
            if (nibbleArray == null) {
                final byte[] a = new byte[2048];
                Arrays.fill(a, (byte)15);
                nibbleArray = new NibbleArray(a);
                ((LightEngine)this.world.getChunkProvider().getLightEngine()).a(EnumSkyBlock.SKY, sectionPosition, nibbleArray, true);
            }
            this.skyLight[layer] = nibbleArray;
        }
        return this.skyLight[layer].a(x & 0xF, y & 0xF, z & 0xF);
    }
    
    @Override
    public int getEmittedLight(final int x, final int y, final int z) {
        final int layer = y >> 4;
        if (this.blockLight[layer] == null) {
            final SectionPosition sectionPosition = SectionPosition.a(this.getChunk().getPos(), layer);
            NibbleArray nibbleArray = this.world.getChunkProvider().getLightEngine().a(EnumSkyBlock.BLOCK).a(sectionPosition);
            if (nibbleArray == null) {
                final byte[] a = new byte[2048];
                Arrays.fill(a, (byte)15);
                nibbleArray = new NibbleArray(a);
                ((LightEngine)this.world.getChunkProvider().getLightEngine()).a(EnumSkyBlock.BLOCK, sectionPosition, nibbleArray, true);
            }
            this.blockLight[layer] = nibbleArray;
        }
        return this.blockLight[layer].a(x & 0xF, y & 0xF, z & 0xF);
    }
    
    @Override
    public int[] getHeightMap(final HeightMapType type) {
        final long[] longArray = this.getChunk().heightMap.get(HeightMap.Type.valueOf(type.name())).a();
        final BitArrayUnstretched bitArray = new BitArrayUnstretched(9, 256, longArray);
        return bitArray.toRaw(new int[256]);
    }
    
    @Override
    public CompoundTag getEntity(final UUID uuid) {
        final Entity entity = this.world.getEntity(uuid);
        if (entity != null) {
            final org.bukkit.entity.Entity bukkitEnt = (org.bukkit.entity.Entity)entity.getBukkitEntity();
            return BukkitAdapter.adapt(bukkitEnt).getState().getNbtData();
        }
        for (final List<Entity> entry : this.getChunk().getEntitySlices()) {
            if (entry != null) {
                for (final Entity ent : entry) {
                    if (uuid.equals(ent.getUniqueID())) {
                        final org.bukkit.entity.Entity bukkitEnt2 = (org.bukkit.entity.Entity)ent.getBukkitEntity();
                        return BukkitAdapter.adapt(bukkitEnt2).getState().getNbtData();
                    }
                }
            }
        }
        return null;
    }
    
    @Override
    public Set<CompoundTag> getEntities() {
        final List<Entity>[] slices = this.getChunk().getEntitySlices();
        int size = 0;
        for (final List<Entity> slice : slices) {
            if (slice != null) {
                size += slice.size();
            }
        }
        if (slices.length == 0) {
            return Collections.emptySet();
        }
        final int finalSize = size;
        return new AbstractSet<CompoundTag>() {
            @Override
            public int size() {
                return finalSize;
            }
            
            @Override
            public boolean isEmpty() {
                return false;
            }
            
            @Override
            public boolean contains(final Object get) {
                if (get instanceof final CompoundTag getTag) {
                    final UUID getUUID = getTag.getUUID();
                    for (final List<Entity> slice : slices) {
                        if (slice != null) {
                            for (final Entity entity : slice) {
                                final UUID uuid = entity.getUniqueID();
                                if (uuid.equals(getUUID)) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                }
                return false;
            }
            
            @Nonnull
            @Override
            public Iterator<CompoundTag> iterator() {
                final Iterable<CompoundTag> result = StreamSupport.stream(Iterables.concat((Iterable[])slices).spliterator(), false).map(input -> {
                    final NBTTagCompound tag = new NBTTagCompound();
                    return (Tag)BukkitGetBlocks_1_16_5.this.adapter.toNative((NBTBase)input.save(tag));
                }).collect((Collector<? super Object, ?, Iterable<CompoundTag>>)Collectors.toList());
                return result.iterator();
            }
        };
    }
    
    private void removeEntity(final Entity entity) {
        entity.die();
    }
    
    public Chunk ensureLoaded(final WorldServer nmsWorld, final int chunkX, final int chunkZ) {
        return BukkitAdapter_1_16_5.ensureLoaded(nmsWorld, chunkX, chunkZ);
    }
    
    @Override
    public synchronized <T extends Future<T>> T call(final IChunkSet set, final Runnable finalizer) {
        this.forceLoadSections = false;
        this.copy = (this.createCopy ? new BukkitGetBlocks_1_16_5_Copy(this.world) : null);
        try {
            final WorldServer nmsWorld = this.world;
            final Chunk nmsChunk = this.ensureLoaded(nmsWorld, this.chunkX, this.chunkZ);
            final boolean fastmode = set.isFastMode() && Settings.settings().QUEUE.NO_TICK_FASTMODE;
            final Map<BlockPosition, TileEntity> chunkTiles = new HashMap<BlockPosition, TileEntity>(nmsChunk.getTileEntities());
            List<TileEntity> beacons = null;
            if (!chunkTiles.isEmpty()) {
                for (final Map.Entry<BlockPosition, TileEntity> entry : chunkTiles.entrySet()) {
                    final BlockPosition pos = entry.getKey();
                    final int lx = pos.getX() & 0xF;
                    final int ly = pos.getY();
                    final int lz = pos.getZ() & 0xF;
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
                        BukkitAdapter_1_16_5.removeBeacon(tile, nmsChunk);
                    }
                    else {
                        nmsChunk.removeTileEntity(tile.getPosition());
                        if (!this.createCopy) {
                            continue;
                        }
                        this.copy.storeTile(tile);
                    }
                }
            }
            int bitMask = 0;
            synchronized (nmsChunk) {
                final ChunkSection[] sections = nmsChunk.getSections();
                for (int layer2 = 0; layer2 < 16; ++layer2) {
                    if (set.hasSection(layer2)) {
                        bitMask |= 1 << layer2;
                        final char[] tmp = set.load(layer2);
                        final char[] setArr = new char[4096];
                        System.arraycopy(tmp, 0, setArr, 0, 4096);
                        synchronized (super.sectionLocks[layer2]) {
                            if (this.createCopy) {
                                final char[] tmpLoad = this.loadPrivately(layer2);
                                final char[] copyArr = new char[4096];
                                System.arraycopy(tmpLoad, 0, copyArr, 0, 4096);
                                this.copy.storeSection(layer2, copyArr);
                            }
                            ChunkSection existingSection = sections[layer2];
                            if (existingSection != null) {
                                BukkitAdapter_1_16_5.clearCounts(existingSection);
                            }
                            if (existingSection == null) {
                                final ChunkSection newSection = BukkitAdapter_1_16_5.newChunkSection(layer2, setArr, fastmode, this.adapter);
                                if (BukkitAdapter_1_16_5.setSectionAtomic(sections, null, newSection, layer2)) {
                                    this.updateGet(nmsChunk, sections, newSection, setArr, layer2);
                                    continue;
                                }
                                existingSection = sections[layer2];
                                if (existingSection == null) {
                                    BukkitGetBlocks_1_16_5.LOGGER.error("Skipping invalid null section. chunk:" + this.chunkX + "," + this.chunkZ + " layer: " + layer2);
                                    continue;
                                }
                            }
                            final DelegateLock lock = BukkitAdapter_1_16_5.applyLock(existingSection);
                            BukkitAdapter_1_16_5.clearCounts(existingSection);
                            synchronized (lock) {
                                lock.untilFree();
                                try {
                                    this.sectionLock.writeLock().lock();
                                    if (this.getChunk() != nmsChunk) {
                                        this.nmsChunk = nmsChunk;
                                        this.sections = null;
                                        this.reset();
                                    }
                                    else if (existingSection != this.getSections(false)[layer2]) {
                                        this.sections[layer2] = existingSection;
                                        this.reset();
                                    }
                                    else if (!Arrays.equals(this.update(layer2, new char[4096], true), this.loadPrivately(layer2))) {
                                        this.reset(layer2);
                                    }
                                    else if (lock.isModified()) {
                                        this.reset(layer2);
                                    }
                                }
                                finally {
                                    this.sectionLock.writeLock().unlock();
                                }
                                final ChunkSection newSection = BukkitAdapter_1_16_5.newChunkSection(layer2, this::loadPrivately, setArr, fastmode, this.adapter);
                                if (!BukkitAdapter_1_16_5.setSectionAtomic(sections, existingSection, newSection, layer2)) {
                                    BukkitGetBlocks_1_16_5.LOGGER.error("Failed to set chunk section:" + this.chunkX + "," + this.chunkZ + " layer: " + layer2);
                                }
                                else {
                                    this.updateGet(nmsChunk, sections, newSection, setArr, layer2);
                                }
                            }
                        }
                    }
                }
                final BiomeType[][] biomes = set.getBiomes();
                if (biomes != null) {
                    final BiomeStorage currentBiomes = nmsChunk.getBiomeIndex();
                    if (this.createCopy) {
                        this.copy.storeBiomes(currentBiomes);
                    }
                    for (int layer3 = 0; layer3 < 16; ++layer3) {
                        if (biomes[layer3] != null) {
                            int y = 0;
                            int i = 0;
                            while (y < 4) {
                                for (int z = 0; z < 4; ++z) {
                                    for (int x = 0; x < 4; ++x, ++i) {
                                        final BiomeType biome = biomes[layer3][i];
                                        if (biome != null) {
                                            final BiomeBase nmsBiome = (BiomeBase)nmsWorld.r().b(IRegistry.ay).get(MinecraftKey.a(biome.getId()));
                                            if (nmsBiome == null) {
                                                throw new NullPointerException("BiomeBase null for BiomeType " + biome.getId());
                                            }
                                            currentBiomes.setBiome(x, (layer3 << 2) + y, z, nmsBiome);
                                        }
                                    }
                                }
                                ++y;
                            }
                        }
                    }
                }
                final Map<HeightMapType, int[]> heightMaps = set.getHeightMaps();
                for (final Map.Entry<HeightMapType, int[]> entry2 : heightMaps.entrySet()) {
                    this.setHeightmapToGet(entry2.getKey(), entry2.getValue());
                }
                this.setLightingToGet(set.getLight(), 0, 15);
                this.setSkyLightingToGet(set.getSkyLight(), 0, 15);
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
                                ((TileEntityBeacon)beacon).a(SoundEffects.BLOCK_BEACON_DEACTIVATE);
                                new BeaconDeactivatedEvent((Block)CraftBlock.at((GeneratorAccess)beacon.getWorld(), beacon.getPosition())).callEvent();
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
                        final List[] entitySlices;
                        final List<Entity>[] entities2 = entitySlices = nmsChunk.getEntitySlices();
                        int j = 0;
                        for (int length = entitySlices.length; j < length; ++j) {
                            final Collection<Entity> ents = entitySlices[j];
                            if (!ents.isEmpty()) {
                                final Iterator<Entity> iter = ents.iterator();
                                while (iter.hasNext()) {
                                    final Entity entity = iter.next();
                                    final UUID uuid = entity.getUniqueID();
                                    if (entityRemoves.contains(uuid)) {
                                        if (this.createCopy) {
                                            this.copy.storeEntity(entity);
                                        }
                                        iter.remove();
                                        this.removeEntity(entity);
                                        entitiesRemoved.add(uuid);
                                        entityRemoves.remove(uuid);
                                    }
                                }
                            }
                        }
                        if (Settings.settings().EXPERIMENTAL.REMOVE_ENTITY_FROM_WORLD_ON_CHUNK_FAIL) {
                            entityRemoves.iterator();
                            final Iterator iterator4;
                            while (iterator4.hasNext()) {
                                final UUID uuid2 = iterator4.next();
                                final Entity entity2 = nmsWorld.getEntity(uuid2);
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
                        final Iterator<CompoundTag> iterator5 = entities.iterator();
                        while (iterator5.hasNext()) {
                            final CompoundTag nativeTag = iterator5.next();
                            final Map<String, Tag> entityTagMap = nativeTag.getValue();
                            final StringTag idTag = entityTagMap.get("Id");
                            final ListTag posTag = entityTagMap.get("Pos");
                            final ListTag rotTag = entityTagMap.get("Rotation");
                            if (idTag == null || posTag == null || rotTag == null) {
                                BukkitGetBlocks_1_16_5.LOGGER.debug("Unknown entity tag: " + nativeTag);
                            }
                            else {
                                final double x2 = posTag.getDouble(0);
                                final double y2 = posTag.getDouble(1);
                                final double z2 = posTag.getDouble(2);
                                final float yaw = rotTag.getFloat(0);
                                final float pitch = rotTag.getFloat(1);
                                final String id = idTag.getValue();
                                final EntityTypes<?> type = (EntityTypes<?>)EntityTypes.a(id).orElse(null);
                                if (type != null) {
                                    final Entity entity3 = type.a((net.minecraft.server.v1_16_R3.World)nmsWorld);
                                    if (entity3 != null) {
                                        final NBTTagCompound tag = ((IDelegateBukkitImplAdapter<NBTTagCompound>)this.adapter).fromNative(nativeTag);
                                        Constants.NO_COPY_ENTITY_NBT_FIELDS.iterator();
                                        final Iterator iterator6;
                                        while (iterator6.hasNext()) {
                                            final String name = iterator6.next();
                                            tag.remove(name);
                                        }
                                        entity3.load(tag);
                                        entity3.setLocation(x2, y2, z2, yaw, pitch);
                                        entity3.setUUID(nativeTag.getUUID());
                                        if (!nmsWorld.addEntity(entity3, CreatureSpawnEvent.SpawnReason.CUSTOM)) {
                                            BukkitGetBlocks_1_16_5.LOGGER.warn("Error creating entity of type `{}` in world `{}` at location `{},{},{}`", (Object)id, (Object)nmsWorld.getWorld().getName(), (Object)x2, (Object)y2, (Object)z2);
                                            iterator5.remove();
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
                        final Iterator iterator7;
                        while (iterator7.hasNext()) {
                            final Map.Entry<BlockVector3, CompoundTag> entry3 = iterator7.next();
                            final CompoundTag nativeTag2 = entry3.getValue();
                            final BlockVector3 blockHash = entry3.getKey();
                            final int x3 = blockHash.getX() + bx;
                            final int y3 = blockHash.getY();
                            final int z3 = blockHash.getZ() + bz;
                            final BlockPosition pos2 = new BlockPosition(x3, y3, z3);
                            synchronized (nmsWorld) {
                                TileEntity tileEntity = nmsWorld.getTileEntity(pos2);
                                if (tileEntity == null || tileEntity.isRemoved()) {
                                    nmsWorld.removeTileEntity(pos2);
                                    tileEntity = nmsWorld.getTileEntity(pos2);
                                }
                                if (tileEntity != null) {
                                    final NBTTagCompound tag2 = ((IDelegateBukkitImplAdapter<NBTTagCompound>)this.adapter).fromNative(nativeTag2);
                                    tag2.set("x", (NBTBase)NBTTagInt.a(x3));
                                    tag2.set("y", (NBTBase)NBTTagInt.a(y3));
                                    tag2.set("z", (NBTBase)NBTTagInt.a(z3));
                                    tileEntity.load(tileEntity.getBlock(), tag2);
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
                        nmsChunk.d(true);
                        nmsChunk.mustNotSave = false;
                        nmsChunk.markDirty();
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
                            int k = 0;
                            for (int length2 = finalSyncTasks.length; k < length2; ++k) {
                                final Runnable task = finalSyncTasks[k];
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
                this.nmsChunk = nmsChunk;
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
    
    private char[] loadPrivately(final int layer) {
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
        BukkitAdapter_1_16_5.sendChunk(this.world, this.chunkX, this.chunkZ, lighting);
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
        final DelegateLock lock = BukkitAdapter_1_16_5.applyLock(section);
        synchronized (lock) {
            lock.untilFree();
            lock.setModified(false);
            try {
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.getBlocks();
                final DataBits bits = (DataBits)BukkitAdapter_1_16_5.fieldBits.get(blocks);
                final DataPalette<IBlockData> palette = (DataPalette<IBlockData>)BukkitAdapter_1_16_5.fieldPalette.get(blocks);
                final int bitsPerEntry = (int)BukkitAdapter_1_16_5.fieldBitsPerEntry.get(bits);
                final long[] blockStates = bits.a();
                new BitArrayUnstretched(bitsPerEntry, 4096, blockStates).toRaw(data);
                int num_palette;
                if (palette instanceof final DataPaletteLinear dataPaletteLinear) {
                    num_palette = dataPaletteLinear.b();
                }
                else {
                    if (!(palette instanceof DataPaletteHash)) {
                        for (int i = 0; i < 4096; ++i) {
                            final char paletteVal = data[i];
                            final char ordinal = this.adapter.ibdIDToOrdinal(paletteVal);
                            data[i] = ordinal;
                        }
                        return data;
                    }
                    num_palette = ((DataPaletteHash)palette).b();
                }
                final char[] paletteToOrdinal = FaweCache.INSTANCE.PALETTE_TO_BLOCK_CHAR.get();
                try {
                    if (num_palette != 1) {
                        for (int j = 0; j < num_palette; ++j) {
                            final char ordinal = this.ordinal((IBlockData)palette.a(j), this.adapter);
                            paletteToOrdinal[j] = ordinal;
                        }
                        for (int j = 0; j < 4096; ++j) {
                            final char paletteVal2 = data[j];
                            char val = paletteToOrdinal[paletteVal2];
                            if (val == '\uffff') {
                                val = this.ordinal((IBlockData)palette.a(j), this.adapter);
                                paletteToOrdinal[j] = val;
                            }
                            data[j] = val;
                        }
                    }
                    else {
                        final char ordinal2 = this.ordinal((IBlockData)palette.a(0), this.adapter);
                        Arrays.fill(data, ordinal2);
                    }
                }
                finally {
                    for (int k = 0; k < num_palette; ++k) {
                        paletteToOrdinal[k] = '\uffff';
                    }
                }
                return data;
            }
            catch (final IllegalAccessException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }
    
    private char ordinal(final IBlockData ibd, final FAWE_Spigot_v1_16_R3 adapter) {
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
                final ChunkSection[] chunkSections = this.getChunk().getSections();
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
        Chunk tmp = this.nmsChunk;
        if (tmp == null) {
            synchronized (this) {
                tmp = this.nmsChunk;
                if (tmp == null) {
                    tmp = (this.nmsChunk = this.ensureLoaded(this.world, this.chunkX, this.chunkZ));
                }
            }
        }
        return tmp;
    }
    
    private void fillLightNibble(final char[][] light, final EnumSkyBlock skyBlock) {
        for (int Y = 0; Y < 16; ++Y) {
            if (light[Y] != null) {
                final SectionPosition sectionPosition = SectionPosition.a(this.nmsChunk.getPos(), Y);
                NibbleArray nibble = this.world.getChunkProvider().getLightEngine().a(skyBlock).a(sectionPosition);
                if (nibble == null) {
                    final byte[] a = new byte[2048];
                    Arrays.fill(a, (byte)((skyBlock == EnumSkyBlock.SKY) ? 15 : 0));
                    nibble = new NibbleArray(a);
                    ((LightEngine)this.world.getChunkProvider().getLightEngine()).a(skyBlock, sectionPosition, nibble, true);
                }
                synchronized (nibble) {
                    for (int i = 0; i < 4096; ++i) {
                        if (light[Y][i] < '\u0010') {
                            nibble.a(i, (int)light[Y][i]);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public boolean hasSection(final int layer) {
        return this.getSections(false)[layer] != null;
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        this.skyLight = new NibbleArray[16];
        this.blockLight = new NibbleArray[16];
        if (aggressive) {
            this.sectionLock.writeLock().lock();
            this.sections = null;
            this.nmsChunk = null;
            this.sectionLock.writeLock().unlock();
            return super.trim(true);
        }
        if (this.sections == null) {
            return true;
        }
        for (int i = 0; i < 16; ++i) {
            if (this.hasSection(i)) {
                if (super.sections[i].isFull()) {
                    final ChunkSection existing = this.getSections(true)[i];
                    try {
                        final DataPaletteBlock<IBlockData> blocksExisting = (DataPaletteBlock<IBlockData>)existing.getBlocks();
                        final DataPalette<IBlockData> palette = (DataPalette<IBlockData>)BukkitAdapter_1_16_5.fieldPalette.get(blocksExisting);
                        int paletteSize;
                        if (palette instanceof final DataPaletteLinear dataPaletteLinear) {
                            paletteSize = dataPaletteLinear.b();
                        }
                        else {
                            if (!(palette instanceof DataPaletteHash)) {
                                super.trim(false, i);
                                continue;
                            }
                            paletteSize = ((DataPaletteHash)palette).b();
                        }
                        if (paletteSize != 1) {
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
        posNms2We = (v -> BlockVector3.at(v.getX(), v.getY(), v.getZ()));
        nmsTile2We = (tileEntity -> new LazyCompoundTag_1_16_5((Supplier<NBTTagCompound>)Suppliers.memoize(() -> tileEntity.save(new NBTTagCompound()))));
    }
}
