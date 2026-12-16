// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2;

import java.lang.reflect.Method;
import net.minecraft.core.BlockPosition;
import java.lang.invoke.MethodHandles;
import com.sk89q.worldedit.bukkit.adapter.Refraction;
import net.minecraft.world.entity.Entity;
import java.util.List;
import net.minecraft.world.level.gameevent.GameEventDispatcher;
import net.minecraft.world.level.gameevent.GameEventListener;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.SectionPosition;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.ITileEntity;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.resources.MinecraftKey;
import java.util.Locale;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import net.minecraft.core.IRegistry;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.world.level.GeneratorAccess;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.world.level.chunk.BiomeStorage;
import com.sk89q.worldedit.world.block.BlockState;
import net.minecraft.world.level.chunk.DataPalette;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import net.minecraft.world.level.chunk.DataPaletteHash;
import net.minecraft.world.level.chunk.DataPaletteExpandable;
import net.minecraft.world.level.chunk.DataPaletteLinear;
import net.minecraft.nbt.GameProfileSerializer;
import net.minecraft.util.DataBits;
import java.util.Arrays;
import com.fastasyncworldedit.core.math.BitArrayUnstretched;
import net.minecraft.world.level.block.Block;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.FaweCache;
import java.util.function.Function;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;
import net.minecraft.server.level.EntityPlayer;
import java.util.stream.Stream;
import java.util.BitSet;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.network.protocol.game.PacketPlayOutLightUpdate;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutMapChunk;
import java.util.Optional;
import com.mojang.datafixers.util.Either;
import net.minecraft.server.level.PlayerChunkMap;
import net.minecraft.world.level.ChunkCoordIntPair;
import net.minecraft.server.level.PlayerChunk;
import java.util.concurrent.CompletableFuture;
import com.fastasyncworldedit.core.util.TaskManager;
import org.bukkit.craftbukkit.v1_17_R1.CraftChunk;
import com.fastasyncworldedit.core.Fawe;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.DataPaletteBlock;
import sun.misc.Unsafe;
import java.util.concurrent.Semaphore;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import net.minecraft.world.level.chunk.ChunkSection;
import com.fastasyncworldedit.bukkit.adapter.DelegateSemaphore;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import com.fastasyncworldedit.bukkit.adapter.NMSAdapter;

public final class PaperweightPlatformAdapter extends NMSAdapter
{
    public static final Field fieldStorage;
    public static final Field fieldPalette;
    public static final Field fieldBits;
    public static final Field fieldBitsPerEntry;
    private static final Field fieldTickingFluidContent;
    private static final Field fieldTickingBlockCount;
    private static final Field fieldNonEmptyBlockCount;
    private static final Field fieldBiomes;
    private static final MethodHandle methodGetVisibleChunk;
    private static final int CHUNKSECTION_BASE;
    private static final int CHUNKSECTION_SHIFT;
    private static final Field fieldLock;
    private static final long fieldLockOffset;
    private static final Field fieldGameEventDispatcherSections;
    private static final MethodHandle methodremoveBlockEntityTicker;
    private static final Field fieldRemove;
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
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.getBlocks();
                final Semaphore currentLock = (Semaphore)unsafe.getObject(blocks, PaperweightPlatformAdapter.fieldLockOffset);
                if (currentLock instanceof final DelegateSemaphore delegateSemaphore) {
                    return delegateSemaphore;
                }
                final DelegateSemaphore newLock = new DelegateSemaphore(1, currentLock);
                unsafe.putObject(blocks, PaperweightPlatformAdapter.fieldLockOffset, newLock);
                return newLock;
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    public static Chunk ensureLoaded(final WorldServer serverLevel, final int chunkX, final int chunkZ) {
        if (!PaperLib.isPaper()) {
            final Chunk nmsChunk = serverLevel.getChunkProvider().getChunkAt(chunkX, chunkZ, false);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            if (Fawe.isMainThread()) {
                return serverLevel.getChunkAt(chunkX, chunkZ);
            }
        }
        else {
            Chunk nmsChunk = serverLevel.getChunkProvider().getChunkAtIfCachedImmediately(chunkX, chunkZ);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            nmsChunk = serverLevel.getChunkProvider().getChunkAtIfLoadedImmediately(chunkX, chunkZ);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            if (Fawe.isMainThread()) {
                return serverLevel.getChunkAt(chunkX, chunkZ);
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
        return TaskManager.taskManager().sync(() -> serverLevel.getChunkAt(chunkX, chunkZ));
    }
    
    public static PlayerChunk getPlayerChunk(final WorldServer nmsWorld, final int chunkX, final int chunkZ) {
        final PlayerChunkMap chunkMap = nmsWorld.getChunkProvider().a;
        try {
            return PaperweightPlatformAdapter.methodGetVisibleChunk.invoke(chunkMap, ChunkCoordIntPair.pair(chunkX, chunkZ));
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
        Optional<Chunk> optional = chunkHolder.a().getNow(PlayerChunk.c).left();
        if (PaperLib.isPaper()) {
            optional = optional.or(() -> Optional.ofNullable(nmsWorld.getChunkProvider().getChunkAtIfLoadedImmediately(chunkX, chunkZ)));
        }
        if (optional.isEmpty()) {
            return;
        }
        final Chunk levelChunk = optional.get();
        TaskManager.taskManager().task(() -> {
            final PacketPlayOutMapChunk chunkPacket = new PacketPlayOutMapChunk(levelChunk);
            nearbyPlayers(nmsWorld, coordIntPair).forEach(p -> p.b.sendPacket((Packet)chunkPacket));
            if (lighting) {
                final boolean trustEdges = true;
                final PacketPlayOutLightUpdate packet = new PacketPlayOutLightUpdate(coordIntPair, (LightEngine)nmsWorld.getChunkProvider().getLightEngine(), (BitSet)null, (BitSet)null, trustEdges);
                nearbyPlayers(nmsWorld, coordIntPair).forEach(p -> p.b.sendPacket((Packet)packet));
            }
        });
    }
    
    private static Stream<EntityPlayer> nearbyPlayers(final WorldServer serverLevel, final ChunkCoordIntPair coordIntPair) {
        return serverLevel.getChunkProvider().a.a(coordIntPair, false);
    }
    
    public static ChunkSection newChunkSection(final int layer, final char[] blocks, final boolean fastMode, final CachedBukkitAdapter adapter) {
        return newChunkSection(layer, null, blocks, fastMode, adapter);
    }
    
    public static ChunkSection newChunkSection(final int layer, final Function<Integer, char[]> get, final char[] set, final boolean fastMode, final CachedBukkitAdapter adapter) {
        if (set == null) {
            return newChunkSection(layer);
        }
        final int[] blockToPalette = FaweCache.INSTANCE.BLOCK_TO_PALETTE.get();
        final int[] paletteToBlock = FaweCache.INSTANCE.PALETTE_TO_BLOCK.get();
        final long[] blockStates = FaweCache.INSTANCE.BLOCK_STATES.get();
        final int[] blocksCopy = FaweCache.INSTANCE.SECTION_BLOCKS.get();
        try {
            final short[] nonEmptyBlockCount = (short[])(fastMode ? new short[1] : null);
            int num_palette;
            if (get == null) {
                num_palette = NMSAdapter.createPalette(blockToPalette, paletteToBlock, blocksCopy, set, adapter, nonEmptyBlockCount);
            }
            else {
                num_palette = NMSAdapter.createPalette(layer, blockToPalette, paletteToBlock, blocksCopy, get, set, adapter, nonEmptyBlockCount);
            }
            int bitsPerEntry = MathMan.log2nlz(num_palette - 1);
            if (Settings.settings().PROTOCOL_SUPPORT_FIX || num_palette != 1) {
                bitsPerEntry = Math.max(bitsPerEntry, 4);
            }
            else {
                bitsPerEntry = Math.max(bitsPerEntry, 1);
            }
            if (bitsPerEntry > 8) {
                bitsPerEntry = MathMan.log2nlz(Block.p.a() - 1);
            }
            final int blocksPerLong = MathMan.floorZero(64.0 / bitsPerEntry);
            final int blockBitArrayEnd = MathMan.ceilZero(4096.0f / blocksPerLong);
            if (num_palette == 1) {
                for (int i = 0; i < blockBitArrayEnd; ++i) {
                    blockStates[i] = 0L;
                }
            }
            else {
                final BitArrayUnstretched bitArray = new BitArrayUnstretched(bitsPerEntry, 4096, blockStates);
                bitArray.fromRaw(blocksCopy);
            }
            final ChunkSection levelChunkSection = newChunkSection(layer);
            final DataPaletteBlock<IBlockData> dataPaletteBlocks = (DataPaletteBlock<IBlockData>)levelChunkSection.getBlocks();
            final long[] bits = Arrays.copyOfRange(blockStates, 0, blockBitArrayEnd);
            final DataBits nmsBits = new DataBits(bitsPerEntry, 4096, bits);
            DataPalette<IBlockData> blockStatePalettedContainer;
            if (bitsPerEntry <= 4) {
                blockStatePalettedContainer = (DataPalette<IBlockData>)new DataPaletteLinear(Block.p, bitsPerEntry, (DataPaletteExpandable)dataPaletteBlocks, (Function)GameProfileSerializer::c);
            }
            else if (bitsPerEntry < 9) {
                blockStatePalettedContainer = (DataPalette<IBlockData>)new DataPaletteHash(Block.p, bitsPerEntry, (DataPaletteExpandable)dataPaletteBlocks, (Function)GameProfileSerializer::c, (Function)GameProfileSerializer::a);
            }
            else {
                blockStatePalettedContainer = (DataPalette<IBlockData>)ChunkSection.d;
            }
            if (bitsPerEntry < 9) {
                for (final int ordinal : paletteToBlock) {
                    blockToPalette[ordinal] = Integer.MAX_VALUE;
                    final BlockState state = BlockTypesCache.states[ordinal];
                    final IBlockData blockState = ((PaperweightBlockMaterial)state.getMaterial()).getState();
                    blockStatePalettedContainer.a((Object)blockState);
                }
            }
            try {
                PaperweightPlatformAdapter.fieldStorage.set(dataPaletteBlocks, nmsBits);
                PaperweightPlatformAdapter.fieldPalette.set(dataPaletteBlocks, blockStatePalettedContainer);
                PaperweightPlatformAdapter.fieldBits.set(dataPaletteBlocks, bitsPerEntry);
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            if (!fastMode) {
                levelChunkSection.recalcBlockCounts();
            }
            else {
                try {
                    PaperweightPlatformAdapter.fieldNonEmptyBlockCount.set(levelChunkSection, nonEmptyBlockCount[0]);
                }
                catch (final IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
            return levelChunkSection;
        }
        catch (final Throwable e2) {
            throw e2;
        }
        finally {
            Arrays.fill(blockToPalette, Integer.MAX_VALUE);
            Arrays.fill(paletteToBlock, Integer.MAX_VALUE);
            Arrays.fill(blockStates, 0L);
            Arrays.fill(blocksCopy, 0);
        }
    }
    
    private static ChunkSection newChunkSection(final int layer) {
        return new ChunkSection(layer);
    }
    
    public static void clearCounts(final ChunkSection section) throws IllegalAccessException {
        PaperweightPlatformAdapter.fieldTickingFluidContent.setShort(section, (short)0);
        PaperweightPlatformAdapter.fieldTickingBlockCount.setShort(section, (short)0);
    }
    
    public static BiomeBase[] getBiomeArray(final BiomeStorage chunkBiomeContainer) {
        try {
            return (BiomeBase[])PaperweightPlatformAdapter.fieldBiomes.get(chunkBiomeContainer);
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static BiomeType adapt(final BiomeBase biome, final GeneratorAccess levelAccessor) {
        final MinecraftKey resourceLocation = levelAccessor.t().b(IRegistry.aO).getKey((Object)biome);
        if (resourceLocation == null) {
            return (levelAccessor.t().b(IRegistry.aO).getId((Object)biome) == -1) ? BiomeTypes.OCEAN : null;
        }
        return BiomeTypes.get(resourceLocation.toString().toLowerCase(Locale.ROOT));
    }
    
    static void removeBeacon(final TileEntity beacon, final Chunk levelChunk) {
        try {
            if (levelChunk.h || levelChunk.i.isClientSide()) {
                final TileEntity blockEntity = levelChunk.l.remove(beacon.getPosition());
                if (blockEntity != null) {
                    if (!levelChunk.i.y) {
                        final Block block = beacon.getBlock().getBlock();
                        if (block instanceof final ITileEntity tileEntity) {
                            final GameEventListener gameEventListener = tileEntity.a((World)levelChunk.i, beacon);
                            if (gameEventListener != null) {
                                final int i = SectionPosition.a(beacon.getPosition().getY());
                                final GameEventDispatcher gameEventDispatcher = levelChunk.a(i);
                                gameEventDispatcher.b(gameEventListener);
                                if (gameEventDispatcher.a()) {
                                    try {
                                        ((Int2ObjectMap)PaperweightPlatformAdapter.fieldGameEventDispatcherSections.get(levelChunk)).remove(i);
                                    }
                                    catch (final IllegalAccessException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                    PaperweightPlatformAdapter.fieldRemove.set(beacon, true);
                }
            }
            PaperweightPlatformAdapter.methodremoveBlockEntityTicker.invoke(levelChunk, beacon.getPosition());
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    static List<Entity> getEntities(final Chunk chunk) {
        return chunk.i.G.getEntities(chunk.getPos());
    }
    
    static {
        try {
            (fieldBits = DataPaletteBlock.class.getDeclaredField(Refraction.pickName("bits", "l"))).setAccessible(true);
            (fieldStorage = DataPaletteBlock.class.getDeclaredField(Refraction.pickName("storage", "c"))).setAccessible(true);
            (fieldPalette = DataPaletteBlock.class.getDeclaredField(Refraction.pickName("palette", "k"))).setAccessible(true);
            (fieldBitsPerEntry = DataBits.class.getDeclaredField(Refraction.pickName("bits", "c"))).setAccessible(true);
            (fieldTickingFluidContent = ChunkSection.class.getDeclaredField(Refraction.pickName("tickingFluidCount", "h"))).setAccessible(true);
            (fieldTickingBlockCount = ChunkSection.class.getDeclaredField(Refraction.pickName("tickingBlockCount", "g"))).setAccessible(true);
            (fieldNonEmptyBlockCount = ChunkSection.class.getDeclaredField(Refraction.pickName("nonEmptyBlockCount", "f"))).setAccessible(true);
            (fieldBiomes = BiomeStorage.class.getDeclaredField(Refraction.pickName("biomes", "f"))).setAccessible(true);
            final Method getVisibleChunkIfPresent = PlayerChunkMap.class.getDeclaredMethod(Refraction.pickName("getVisibleChunkIfPresent", "getVisibleChunk"), Long.TYPE);
            getVisibleChunkIfPresent.setAccessible(true);
            methodGetVisibleChunk = MethodHandles.lookup().unreflect(getVisibleChunkIfPresent);
            final Unsafe unsafe = ReflectionUtils.getUnsafe();
            if (!PaperLib.isPaper()) {
                fieldLock = DataPaletteBlock.class.getDeclaredField(Refraction.pickName("lock", "m"));
                fieldLockOffset = unsafe.objectFieldOffset(PaperweightPlatformAdapter.fieldLock);
            }
            else {
                fieldLock = null;
                fieldLockOffset = -1L;
            }
            (fieldGameEventDispatcherSections = Chunk.class.getDeclaredField(Refraction.pickName("gameEventDispatcherSections", "x"))).setAccessible(true);
            final Method removeBlockEntityTicker = Chunk.class.getDeclaredMethod(Refraction.pickName("removeBlockEntityTicker", "l"), BlockPosition.class);
            removeBlockEntityTicker.setAccessible(true);
            methodremoveBlockEntityTicker = MethodHandles.lookup().unreflect(removeBlockEntityTicker);
            (fieldRemove = TileEntity.class.getDeclaredField(Refraction.pickName("remove", "p"))).setAccessible(true);
            CHUNKSECTION_BASE = unsafe.arrayBaseOffset(ChunkSection[].class);
            final int scale = unsafe.arrayIndexScale(ChunkSection[].class);
            if ((scale & scale - 1) != 0x0) {
                throw new Error("data type scale not a power of two");
            }
            CHUNKSECTION_SHIFT = 31 - Integer.numberOfLeadingZeros(scale);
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
}
