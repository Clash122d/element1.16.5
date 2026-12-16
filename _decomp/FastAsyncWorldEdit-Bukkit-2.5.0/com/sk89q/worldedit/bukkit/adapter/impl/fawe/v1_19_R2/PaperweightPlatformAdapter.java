// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2;

import javax.annotation.Nonnull;
import java.util.Collections;
import io.papermc.paper.world.ChunkEntitySlices;
import net.minecraft.core.BlockPosition;
import java.lang.invoke.MethodHandles;
import com.sk89q.worldedit.bukkit.adapter.Refraction;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import com.destroystokyo.paper.util.maplist.EntityList;
import net.minecraft.util.ExceptionSuppressor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.GeneratorAccess;
import net.minecraft.world.level.chunk.DataPalette;
import java.util.Iterator;
import java.util.Map;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.world.level.chunk.DataPaletteGlobal;
import net.minecraft.world.level.chunk.DataPaletteHash;
import net.minecraft.world.level.chunk.DataPaletteLinear;
import net.minecraft.world.level.chunk.DataPaletteExpandable;
import net.minecraft.world.level.chunk.SingleValuePalette;
import java.util.Collection;
import java.util.LinkedList;
import java.util.HashMap;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.world.level.block.Blocks;
import com.sk89q.worldedit.world.block.BlockState;
import net.minecraft.util.DataBits;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import net.minecraft.core.Registry;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import java.util.ArrayList;
import net.minecraft.util.SimpleBitStorage;
import net.minecraft.util.ZeroBitStorage;
import java.util.Arrays;
import com.fastasyncworldedit.core.math.BitArrayUnstretched;
import net.minecraft.world.level.block.Block;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.FaweCache;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.core.IRegistry;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;
import net.minecraft.server.level.EntityPlayer;
import java.util.List;
import net.minecraft.network.protocol.Packet;
import java.util.BitSet;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import com.mojang.datafixers.util.Either;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.world.level.ChunkCoordIntPair;
import net.minecraft.server.level.PlayerChunk;
import java.util.concurrent.CompletableFuture;
import com.fastasyncworldedit.core.util.TaskManager;
import org.bukkit.craftbukkit.v1_19_R2.CraftChunk;
import com.fastasyncworldedit.core.Fawe;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.DataPaletteBlock;
import sun.misc.Unsafe;
import java.util.concurrent.Semaphore;
import net.minecraft.util.ThreadingDetector;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import net.minecraft.world.level.chunk.ChunkSection;
import com.fastasyncworldedit.bukkit.adapter.DelegateSemaphore;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import com.fastasyncworldedit.bukkit.adapter.NMSAdapter;

public final class PaperweightPlatformAdapter extends NMSAdapter
{
    public static final Field fieldData;
    public static final Constructor<?> dataConstructor;
    public static final Field fieldStorage;
    public static final Field fieldPalette;
    private static final Field fieldTickingFluidCount;
    private static final Field fieldTickingBlockCount;
    private static final Field fieldNonEmptyBlockCount;
    private static final MethodHandle methodGetVisibleChunk;
    private static final int CHUNKSECTION_BASE;
    private static final int CHUNKSECTION_SHIFT;
    private static final Field fieldThreadingDetector;
    private static final long fieldThreadingDetectorOffset;
    private static final Field fieldLock;
    private static final long fieldLockOffset;
    private static final MethodHandle methodRemoveGameEventListener;
    private static final MethodHandle methodremoveTickingBlockEntity;
    private static final Field fieldRemove;
    static final boolean POST_CHUNK_REWRITE;
    private static Method PAPER_CHUNK_GEN_ALL_ENTITIES;
    private static Field LEVEL_CHUNK_ENTITIES;
    private static Field SERVER_LEVEL_ENTITY_MANAGER;
    private static final ThreadLocal<DelegateSemaphore> SEMAPHORE_THREAD_LOCAL;
    
    static boolean setSectionAtomic(final ChunkSection[] sections, final ChunkSection expected, final ChunkSection value, final int layer) {
        final long offset = ((long)layer << PaperweightPlatformAdapter.CHUNKSECTION_SHIFT) + PaperweightPlatformAdapter.CHUNKSECTION_BASE;
        return layer >= 0 && layer < sections.length && ReflectionUtils.getUnsafe().compareAndSwapObject(sections, offset, expected, value);
    }
    
    static DelegateSemaphore applyLock(final ChunkSection section) {
        if (PaperLib.isPaper()) {
            return PaperweightPlatformAdapter.SEMAPHORE_THREAD_LOCAL.get();
        }
        try {
            synchronized (section) {
                final Unsafe unsafe = ReflectionUtils.getUnsafe();
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.i();
                final ThreadingDetector currentThreadingDetector = (ThreadingDetector)unsafe.getObject(blocks, PaperweightPlatformAdapter.fieldThreadingDetectorOffset);
                synchronized (currentThreadingDetector) {
                    final Semaphore currentLock = (Semaphore)unsafe.getObject(currentThreadingDetector, PaperweightPlatformAdapter.fieldLockOffset);
                    if (currentLock instanceof final DelegateSemaphore delegateSemaphore) {
                        return delegateSemaphore;
                    }
                    final DelegateSemaphore newLock = new DelegateSemaphore(1, currentLock);
                    unsafe.putObject(currentThreadingDetector, PaperweightPlatformAdapter.fieldLockOffset, newLock);
                    return newLock;
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    public static Chunk ensureLoaded(final WorldServer serverLevel, final int chunkX, final int chunkZ) {
        if (!PaperLib.isPaper()) {
            final Chunk nmsChunk = serverLevel.k().a(chunkX, chunkZ, false);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            if (Fawe.isMainThread()) {
                return serverLevel.d(chunkX, chunkZ);
            }
        }
        else {
            Chunk nmsChunk = serverLevel.k().getChunkAtIfCachedImmediately(chunkX, chunkZ);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            nmsChunk = serverLevel.k().getChunkAtIfLoadedImmediately(chunkX, chunkZ);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            if (Fawe.isMainThread()) {
                return serverLevel.d(chunkX, chunkZ);
            }
            final CompletableFuture<org.bukkit.Chunk> future = serverLevel.getWorld().getChunkAtAsync(chunkX, chunkZ, true, true);
            try {
                final CraftChunk chunk = (CraftChunk)future.get();
                return chunk.getHandle();
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        return TaskManager.taskManager().sync(() -> serverLevel.d(chunkX, chunkZ));
    }
    
    public static PlayerChunk getPlayerChunk(final WorldServer nmsWorld, final int chunkX, final int chunkZ) {
        final PlayerChunkMap chunkMap = nmsWorld.k().a;
        try {
            return PaperweightPlatformAdapter.methodGetVisibleChunk.invoke(chunkMap, ChunkCoordIntPair.c(chunkX, chunkZ));
        }
        catch (final Throwable thr) {
            throw new RuntimeException(thr);
        }
    }
    
    public static void sendChunk(final WorldServer nmsWorld, final int chunkX, final int chunkZ, final boolean lighting) {
        final PlayerChunk chunkHolder = getPlayerChunk(nmsWorld, chunkX, chunkZ);
        if (chunkHolder == null) {
            return;
        }
        final ChunkCoordIntPair coordIntPair = new ChunkCoordIntPair(chunkX, chunkZ);
        Chunk levelChunk;
        if (PaperLib.isPaper()) {
            levelChunk = nmsWorld.k().getChunkAtIfLoadedImmediately(chunkX, chunkZ);
        }
        else {
            levelChunk = chunkHolder.a().getNow(PlayerChunk.c).left().orElse(null);
        }
        if (levelChunk == null) {
            return;
        }
        TaskManager.taskManager().task(() -> {
            ClientboundLevelChunkWithLightPacket packet;
            if (PaperLib.isPaper()) {
                packet = new ClientboundLevelChunkWithLightPacket(levelChunk, (LightEngine)nmsWorld.k().a(), (BitSet)null, (BitSet)null, true, false);
            }
            else {
                packet = new ClientboundLevelChunkWithLightPacket(levelChunk, (LightEngine)nmsWorld.k().a(), (BitSet)null, (BitSet)null, true);
            }
            nearbyPlayers(nmsWorld, coordIntPair).forEach(p -> p.b.a((Packet)packet));
        });
    }
    
    private static List<EntityPlayer> nearbyPlayers(final WorldServer serverLevel, final ChunkCoordIntPair coordIntPair) {
        return serverLevel.k().a.a(coordIntPair, false);
    }
    
    public static ChunkSection newChunkSection(final int layer, final char[] blocks, final CachedBukkitAdapter adapter, final IRegistry<BiomeBase> biomeRegistry, @Nullable final DataPaletteBlock<Holder<BiomeBase>> biomes) {
        return newChunkSection(layer, null, blocks, adapter, biomeRegistry, biomes);
    }
    
    public static ChunkSection newChunkSection(final int layer, final Function<Integer, char[]> get, final char[] set, final CachedBukkitAdapter adapter, final IRegistry<BiomeBase> biomeRegistry, @Nullable DataPaletteBlock<Holder<BiomeBase>> biomes) {
        if (set == null) {
            return newChunkSection(layer, biomeRegistry, biomes);
        }
        final int[] blockToPalette = FaweCache.INSTANCE.BLOCK_TO_PALETTE.get();
        final int[] paletteToBlock = FaweCache.INSTANCE.PALETTE_TO_BLOCK.get();
        final long[] blockStates = FaweCache.INSTANCE.BLOCK_STATES.get();
        final int[] blocksCopy = FaweCache.INSTANCE.SECTION_BLOCKS.get();
        try {
            int num_palette;
            if (get == null) {
                num_palette = NMSAdapter.createPalette(blockToPalette, paletteToBlock, blocksCopy, set, adapter, null);
            }
            else {
                num_palette = NMSAdapter.createPalette(layer, blockToPalette, paletteToBlock, blocksCopy, get, set, adapter, null);
            }
            int bitsPerEntry = MathMan.log2nlz(num_palette - 1);
            if (bitsPerEntry > 0 && bitsPerEntry < 5) {
                bitsPerEntry = 4;
            }
            else if (bitsPerEntry > 8) {
                bitsPerEntry = MathMan.log2nlz(Block.o.b() - 1);
            }
            final int bitsPerEntryNonZero = Math.max(bitsPerEntry, 1);
            final int blocksPerLong = MathMan.floorZero(64.0 / bitsPerEntryNonZero);
            final int blockBitArrayEnd = MathMan.ceilZero(4096.0f / blocksPerLong);
            if (num_palette == 1) {
                for (int i = 0; i < blockBitArrayEnd; ++i) {
                    blockStates[i] = 0L;
                }
            }
            else {
                final BitArrayUnstretched bitArray = new BitArrayUnstretched(bitsPerEntryNonZero, 4096, blockStates);
                bitArray.fromRaw(blocksCopy);
            }
            final long[] bits = Arrays.copyOfRange(blockStates, 0, blockBitArrayEnd);
            DataBits nmsBits;
            if (bitsPerEntry == 0) {
                nmsBits = (DataBits)new ZeroBitStorage(4096);
            }
            else {
                nmsBits = (DataBits)new SimpleBitStorage(bitsPerEntry, 4096, bits);
            }
            List<IBlockData> palette;
            if (bitsPerEntry < 9) {
                palette = new ArrayList<IBlockData>();
                for (final int ordinal : paletteToBlock) {
                    blockToPalette[ordinal] = Integer.MAX_VALUE;
                    final BlockState state = BlockTypesCache.states[ordinal];
                    palette.add(((PaperweightBlockMaterial)state.getMaterial()).getState());
                }
            }
            else {
                palette = List.of();
            }
            final DataPaletteBlock<IBlockData> blockStatePalettedContainer = (DataPaletteBlock<IBlockData>)new DataPaletteBlock((Registry)Block.o, DataPaletteBlock.d.d, DataPaletteBlock.d.d.a((Registry)Block.o, bitsPerEntry), nmsBits, (List)palette);
            if (biomes == null) {
                final Registry<Holder<BiomeBase>> biomeHolderIdMap = (Registry<Holder<BiomeBase>>)biomeRegistry.t();
                biomes = (DataPaletteBlock<Holder<BiomeBase>>)new DataPaletteBlock((Registry)biomeHolderIdMap, (Object)biomeHolderIdMap.b(WorldEditPlugin.getInstance().getBukkitImplAdapter().getInternalBiomeId(BiomeTypes.PLAINS)), DataPaletteBlock.d.e, (Object[])null);
            }
            return new ChunkSection(layer, (DataPaletteBlock)blockStatePalettedContainer, (DataPaletteBlock)biomes);
        }
        catch (final Throwable e) {
            throw e;
        }
        finally {
            Arrays.fill(blockToPalette, Integer.MAX_VALUE);
            Arrays.fill(paletteToBlock, Integer.MAX_VALUE);
            Arrays.fill(blockStates, 0L);
            Arrays.fill(blocksCopy, 0);
        }
    }
    
    private static ChunkSection newChunkSection(final int layer, final IRegistry<BiomeBase> biomeRegistry, @Nullable final DataPaletteBlock<Holder<BiomeBase>> biomes) {
        if (biomes == null) {
            return new ChunkSection(layer, (IRegistry)biomeRegistry);
        }
        final DataPaletteBlock<IBlockData> dataPaletteBlocks = (DataPaletteBlock<IBlockData>)new DataPaletteBlock((Registry)Block.o, (Object)Blocks.a.n(), DataPaletteBlock.d.d, (Object[])null);
        return new ChunkSection(layer, (DataPaletteBlock)dataPaletteBlocks, (DataPaletteBlock)biomes);
    }
    
    public static DataPaletteBlock<Holder<BiomeBase>> getBiomePalettedContainer(final BiomeType[] biomes, final Registry<Holder<BiomeBase>> biomeRegistry) {
        if (biomes == null) {
            return null;
        }
        final BukkitImplAdapter<?> adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        final Map<BiomeType, Holder<BiomeBase>> palette = new HashMap<BiomeType, Holder<BiomeBase>>();
        for (final BiomeType biomeType : new LinkedList(Arrays.asList(biomes))) {
            Holder<BiomeBase> biome;
            if (biomeType == null) {
                biome = (Holder<BiomeBase>)biomeRegistry.a(adapter.getInternalBiomeId(BiomeTypes.PLAINS));
            }
            else {
                biome = (Holder<BiomeBase>)biomeRegistry.a(adapter.getInternalBiomeId(biomeType));
            }
            palette.put(biomeType, biome);
        }
        final int biomeCount = palette.size();
        int bitsPerEntry = MathMan.log2nlz(biomeCount - 1);
        final Object configuration = DataPaletteBlock.d.d.a((Registry)new FakeIdMapBiome(biomeCount), bitsPerEntry);
        if (bitsPerEntry > 3) {
            bitsPerEntry = MathMan.log2nlz(biomeRegistry.b() - 1);
        }
        final DataPaletteBlock<Holder<BiomeBase>> biomePalettedContainer = (DataPaletteBlock<Holder<BiomeBase>>)new DataPaletteBlock((Registry)biomeRegistry, (Object)biomeRegistry.b(adapter.getInternalBiomeId(BiomeTypes.PLAINS)), DataPaletteBlock.d.e, (Object[])null);
        DataPalette<Holder<BiomeBase>> biomePalette;
        if (bitsPerEntry == 0) {
            biomePalette = (DataPalette<Holder<BiomeBase>>)new SingleValuePalette(biomePalettedContainer.c, (DataPaletteExpandable)biomePalettedContainer, (List)new ArrayList(palette.values()));
        }
        else if (bitsPerEntry == 4) {
            biomePalette = (DataPalette<Holder<BiomeBase>>)DataPaletteLinear.a(4, biomePalettedContainer.c, (DataPaletteExpandable)biomePalettedContainer, (List)new ArrayList(palette.values()));
        }
        else if (bitsPerEntry < 9) {
            biomePalette = (DataPalette<Holder<BiomeBase>>)DataPaletteHash.a(bitsPerEntry, biomePalettedContainer.c, (DataPaletteExpandable)biomePalettedContainer, (List)new ArrayList(palette.values()));
        }
        else {
            biomePalette = (DataPalette<Holder<BiomeBase>>)DataPaletteGlobal.a(bitsPerEntry, biomePalettedContainer.c, (DataPaletteExpandable)biomePalettedContainer, (List)null);
        }
        final int bitsPerEntryNonZero = Math.max(bitsPerEntry, 1);
        final int blocksPerLong = MathMan.floorZero(64.0 / bitsPerEntryNonZero);
        final int arrayLength = MathMan.ceilZero(64.0f / blocksPerLong);
        final DataBits bitStorage = (DataBits)((bitsPerEntry == 0) ? new ZeroBitStorage(64) : new SimpleBitStorage(bitsPerEntry, 64, new long[arrayLength]));
        try {
            final Object data = PaperweightPlatformAdapter.dataConstructor.newInstance(configuration, bitStorage, biomePalette);
            PaperweightPlatformAdapter.fieldData.set(biomePalettedContainer, data);
            int index = 0;
            for (int y = 0; y < 4; ++y) {
                for (int z = 0; z < 4; ++z) {
                    for (int x = 0; x < 4; ++x, ++index) {
                        final BiomeType biomeType2 = biomes[index];
                        if (biomeType2 != null) {
                            final Holder<BiomeBase> biome2 = (Holder<BiomeBase>)biomeRegistry.a(WorldEditPlugin.getInstance().getBukkitImplAdapter().getInternalBiomeId(biomeType2));
                            if (biome2 != null) {
                                biomePalettedContainer.c(x, y, z, (Object)biome2);
                            }
                        }
                    }
                }
            }
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        return biomePalettedContainer;
    }
    
    public static void clearCounts(final ChunkSection section) throws IllegalAccessException {
        PaperweightPlatformAdapter.fieldTickingFluidCount.setShort(section, (short)0);
        PaperweightPlatformAdapter.fieldTickingBlockCount.setShort(section, (short)0);
    }
    
    public static BiomeType adapt(final Holder<BiomeBase> biome, final GeneratorAccess levelAccessor) {
        final IRegistry<BiomeBase> biomeRegistry = (IRegistry<BiomeBase>)levelAccessor.s().d(Registries.al);
        if (biomeRegistry.b((Object)biome.a()) == null) {
            return (biomeRegistry.t().a((Object)biome) == -1) ? BiomeTypes.OCEAN : null;
        }
        return BiomeTypes.get(biome.e().orElseThrow().a().toString());
    }
    
    static void removeBeacon(final TileEntity beacon, final Chunk levelChunk) {
        try {
            if (levelChunk.o || levelChunk.q.l_()) {
                final TileEntity blockEntity = levelChunk.i.remove(beacon.p());
                if (blockEntity != null) {
                    if (!levelChunk.q.y) {
                        PaperweightPlatformAdapter.methodRemoveGameEventListener.invoke(levelChunk, beacon, levelChunk.q);
                    }
                    PaperweightPlatformAdapter.fieldRemove.set(beacon, true);
                }
            }
            PaperweightPlatformAdapter.methodremoveTickingBlockEntity.invoke(levelChunk, beacon.p());
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    static List<Entity> getEntities(final Chunk chunk) {
        final ExceptionSuppressor<RuntimeException> collector = (ExceptionSuppressor<RuntimeException>)new ExceptionSuppressor();
        if (PaperLib.isPaper()) {
            if (PaperweightPlatformAdapter.POST_CHUNK_REWRITE) {
                try {
                    return (List)PaperweightPlatformAdapter.PAPER_CHUNK_GEN_ALL_ENTITIES.invoke(chunk.q.getEntityLookup().getChunk(chunk.locX, chunk.locZ), new Object[0]);
                }
                catch (final IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException("Failed to lookup entities [POST_CHUNK_REWRITE=true]", e);
                }
            }
            try {
                final EntityList entityList = (EntityList)PaperweightPlatformAdapter.LEVEL_CHUNK_ENTITIES.get(chunk);
                return List.of(entityList.getRawData());
            }
            catch (final IllegalAccessException e2) {
                collector.a((Throwable)new RuntimeException("Failed to lookup entities [POST_CHUNK_REWRITE=false]", e2));
            }
        }
        try {
            return ((PersistentEntitySectionManager)PaperweightPlatformAdapter.SERVER_LEVEL_ENTITY_MANAGER.get(chunk.q)).getEntities(chunk.f());
        }
        catch (final IllegalAccessException e2) {
            collector.a((Throwable)new RuntimeException("Failed to lookup entities [PAPER=false]", e2));
            collector.a();
            return List.of();
        }
    }
    
    static {
        try {
            (fieldData = DataPaletteBlock.class.getDeclaredField(Refraction.pickName("data", "d"))).setAccessible(true);
            final Class<?> dataClazz = PaperweightPlatformAdapter.fieldData.getType();
            (dataConstructor = dataClazz.getDeclaredConstructors()[0]).setAccessible(true);
            (fieldStorage = dataClazz.getDeclaredField(Refraction.pickName("storage", "b"))).setAccessible(true);
            (fieldPalette = dataClazz.getDeclaredField(Refraction.pickName("palette", "c"))).setAccessible(true);
            (fieldTickingFluidCount = ChunkSection.class.getDeclaredField(Refraction.pickName("tickingFluidCount", "h"))).setAccessible(true);
            (fieldTickingBlockCount = ChunkSection.class.getDeclaredField(Refraction.pickName("tickingBlockCount", "g"))).setAccessible(true);
            (fieldNonEmptyBlockCount = ChunkSection.class.getDeclaredField(Refraction.pickName("nonEmptyBlockCount", "f"))).setAccessible(true);
            final Method getVisibleChunkIfPresent = PlayerChunkMap.class.getDeclaredMethod(Refraction.pickName("getVisibleChunkIfPresent", "b"), Long.TYPE);
            getVisibleChunkIfPresent.setAccessible(true);
            methodGetVisibleChunk = MethodHandles.lookup().unreflect(getVisibleChunkIfPresent);
            final Unsafe unsafe = ReflectionUtils.getUnsafe();
            if (!PaperLib.isPaper()) {
                fieldThreadingDetector = DataPaletteBlock.class.getDeclaredField(Refraction.pickName("threadingDetector", "f"));
                fieldThreadingDetectorOffset = unsafe.objectFieldOffset(PaperweightPlatformAdapter.fieldThreadingDetector);
                fieldLock = ThreadingDetector.class.getDeclaredField(Refraction.pickName("lock", "c"));
                fieldLockOffset = unsafe.objectFieldOffset(PaperweightPlatformAdapter.fieldLock);
            }
            else {
                fieldThreadingDetector = null;
                fieldThreadingDetectorOffset = -1L;
                fieldLock = null;
                fieldLockOffset = -1L;
            }
            final Method removeGameEventListener = Chunk.class.getDeclaredMethod(Refraction.pickName("removeGameEventListener", "a"), TileEntity.class, WorldServer.class);
            removeGameEventListener.setAccessible(true);
            methodRemoveGameEventListener = MethodHandles.lookup().unreflect(removeGameEventListener);
            final Method removeBlockEntityTicker = Chunk.class.getDeclaredMethod(Refraction.pickName("removeBlockEntityTicker", "l"), BlockPosition.class);
            removeBlockEntityTicker.setAccessible(true);
            methodremoveTickingBlockEntity = MethodHandles.lookup().unreflect(removeBlockEntityTicker);
            (fieldRemove = TileEntity.class.getDeclaredField(Refraction.pickName("remove", "p"))).setAccessible(true);
            CHUNKSECTION_BASE = unsafe.arrayBaseOffset(ChunkSection[].class);
            final int scale = unsafe.arrayIndexScale(ChunkSection[].class);
            if ((scale & scale - 1) != 0x0) {
                throw new Error("data type scale not a power of two");
            }
            CHUNKSECTION_SHIFT = 31 - Integer.numberOfLeadingZeros(scale);
            boolean chunkRewrite;
            try {
                WorldServer.class.getDeclaredMethod("getEntityLookup", (Class<?>[])new Class[0]);
                chunkRewrite = true;
                (PaperweightPlatformAdapter.PAPER_CHUNK_GEN_ALL_ENTITIES = ChunkEntitySlices.class.getDeclaredMethod("getAllEntities", (Class<?>[])new Class[0])).setAccessible(true);
            }
            catch (final NoSuchMethodException ignored) {
                chunkRewrite = false;
            }
            try {
                (PaperweightPlatformAdapter.LEVEL_CHUNK_ENTITIES = Chunk.class.getDeclaredField("entities")).setAccessible(true);
            }
            catch (final NoSuchFieldException ex) {}
            try {
                PaperweightPlatformAdapter.SERVER_LEVEL_ENTITY_MANAGER = WorldServer.class.getDeclaredField("entityManager");
                PaperweightPlatformAdapter.LEVEL_CHUNK_ENTITIES.setAccessible(true);
            }
            catch (final NoSuchFieldException ex2) {}
            POST_CHUNK_REWRITE = chunkRewrite;
        }
        catch (final RuntimeException e) {
            throw e;
        }
        catch (final Throwable rethrow) {
            rethrow.printStackTrace();
            throw new RuntimeException(rethrow);
        }
        SEMAPHORE_THREAD_LOCAL = ThreadLocal.withInitial(() -> new DelegateSemaphore(1, null));
    }
    
    record FakeIdMapBlock(int size) implements Registry<IBlockData> {
        public int getId(final IBlockData entry) {
            return 0;
        }
        
        @Nullable
        public IBlockData byId(final int index) {
            return null;
        }
        
        @Nonnull
        public Iterator<IBlockData> iterator() {
            return Collections.emptyIterator();
        }
        
        public int b() {
            return this.size;
        }
    }
    
    record FakeIdMapBiome(int size) implements Registry<BiomeBase> {
        public int getId(final BiomeBase entry) {
            return 0;
        }
        
        @Nullable
        public BiomeBase byId(final int index) {
            return null;
        }
        
        @Nonnull
        public Iterator<BiomeBase> iterator() {
            return Collections.emptyIterator();
        }
        
        public int b() {
            return this.size;
        }
    }
}
