// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import java.lang.reflect.Method;
import net.minecraft.core.BlockPosition;
import java.lang.invoke.MethodHandles;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.ArrayList;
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
import com.destroystokyo.paper.util.maplist.IBlockDataList;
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
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.chunk.DataPaletteBlock;
import sun.misc.Unsafe;
import java.util.concurrent.Semaphore;
import com.fastasyncworldedit.bukkit.adapter.DelegateSemaphore;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import net.minecraft.world.level.chunk.ChunkSection;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import com.fastasyncworldedit.bukkit.adapter.NMSAdapter;

public final class BukkitAdapter_1_17 extends NMSAdapter
{
    public static final Field fieldBits;
    public static final Field fieldPalette;
    public static final Field fieldSize;
    public static final Field fieldBitsPerEntry;
    private static final Field fieldFluidCount;
    private static final Field fieldTickingBlockCount;
    private static final Field fieldNonEmptyBlockCount;
    private static final Field fieldTickingList;
    private static final Field fieldBiomeArray;
    private static final MethodHandle methodGetVisibleChunk;
    private static final int CHUNKSECTION_BASE;
    private static final int CHUNKSECTION_SHIFT;
    private static final Field fieldLock;
    private static final long fieldLockOffset;
    private static final Field fieldEventDispatcherMap;
    private static final MethodHandle methodremoveTickingBlockEntity;
    private static final Field fieldTileEntityRemoved;
    
    static boolean setSectionAtomic(final ChunkSection[] sections, final ChunkSection expected, final ChunkSection value, final int layer) {
        final long offset = ((long)layer << BukkitAdapter_1_17.CHUNKSECTION_SHIFT) + BukkitAdapter_1_17.CHUNKSECTION_BASE;
        return layer >= 0 && layer < sections.length && ReflectionUtils.getUnsafe().compareAndSwapObject(sections, offset, expected, value);
    }
    
    static DelegateSemaphore applyLock(final ChunkSection section) {
        try {
            synchronized (section) {
                final Unsafe unsafe = ReflectionUtils.getUnsafe();
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.getBlocks();
                final Semaphore currentLock = (Semaphore)unsafe.getObject(blocks, BukkitAdapter_1_17.fieldLockOffset);
                if (currentLock instanceof final DelegateSemaphore delegateSemaphore) {
                    return delegateSemaphore;
                }
                final DelegateSemaphore newLock = new DelegateSemaphore(1, currentLock);
                unsafe.putObject(blocks, BukkitAdapter_1_17.fieldLockOffset, newLock);
                return newLock;
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    public static Chunk ensureLoaded(final WorldServer world, final int chunkX, final int chunkZ) {
        if (!PaperLib.isPaper()) {
            final Chunk nmsChunk = world.getChunkProvider().getChunkAt(chunkX, chunkZ, false);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            if (Fawe.isMainThread()) {
                return world.getChunkAt(chunkX, chunkZ);
            }
        }
        else {
            Chunk nmsChunk = world.getChunkProvider().getChunkAtIfCachedImmediately(chunkX, chunkZ);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            nmsChunk = world.getChunkProvider().getChunkAtIfLoadedImmediately(chunkX, chunkZ);
            if (nmsChunk != null) {
                return nmsChunk;
            }
            if (Fawe.isMainThread()) {
                return world.getChunkAt(chunkX, chunkZ);
            }
            final CompletableFuture<org.bukkit.Chunk> future = world.getWorld().getChunkAtAsync(chunkX, chunkZ, true, true);
            try {
                final CraftChunk chunk = (CraftChunk)future.get();
                return chunk.getHandle();
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        return TaskManager.taskManager().sync(() -> world.getChunkAt(chunkX, chunkZ));
    }
    
    public static PlayerChunk getPlayerChunk(final WorldServer nmsWorld, final int chunkX, final int chunkZ) {
        final PlayerChunkMap chunkMap = nmsWorld.getChunkProvider().a;
        try {
            return BukkitAdapter_1_17.methodGetVisibleChunk.invoke(chunkMap, ChunkCoordIntPair.pair(chunkX, chunkZ));
        }
        catch (final Throwable thr) {
            throw new RuntimeException(thr);
        }
    }
    
    public static void sendChunk(final WorldServer nmsWorld, final int chunkX, final int chunkZ, final boolean lighting) {
        final PlayerChunk playerChunk = getPlayerChunk(nmsWorld, chunkX, chunkZ);
        if (playerChunk == null) {
            return;
        }
        final ChunkCoordIntPair chunkCoordIntPair = new ChunkCoordIntPair(chunkX, chunkZ);
        Optional<Chunk> optional = playerChunk.a().getNow(PlayerChunk.c).left();
        if (PaperLib.isPaper()) {
            optional = optional.or(() -> Optional.ofNullable(nmsWorld.getChunkProvider().getChunkAtIfLoadedImmediately(chunkX, chunkZ)));
        }
        if (optional.isEmpty()) {
            return;
        }
        final Chunk chunk = optional.get();
        TaskManager.taskManager().task(() -> {
            final PacketPlayOutMapChunk chunkPacket = new PacketPlayOutMapChunk(chunk);
            nearbyPlayers(nmsWorld, chunkCoordIntPair).forEach(p -> p.b.sendPacket((Packet)chunkPacket));
            if (lighting) {
                final boolean trustEdges = true;
                final PacketPlayOutLightUpdate packet = new PacketPlayOutLightUpdate(chunkCoordIntPair, (LightEngine)nmsWorld.getChunkProvider().getLightEngine(), (BitSet)null, (BitSet)null, trustEdges);
                nearbyPlayers(nmsWorld, chunkCoordIntPair).forEach(p -> p.b.sendPacket((Packet)packet));
            }
        });
    }
    
    private static Stream<EntityPlayer> nearbyPlayers(final WorldServer world, final ChunkCoordIntPair chunkCoordIntPair) {
        return world.getChunkProvider().a.a(chunkCoordIntPair, false);
    }
    
    public static ChunkSection newChunkSection(final int layer, final char[] blocks, final boolean fastmode, final CachedBukkitAdapter adapter) {
        return newChunkSection(layer, null, blocks, fastmode, adapter);
    }
    
    public static ChunkSection newChunkSection(final int layer, final Function<Integer, char[]> get, final char[] set, final boolean fastmode, final CachedBukkitAdapter adapter) {
        if (set == null) {
            return newChunkSection(layer);
        }
        final int[] blockToPalette = FaweCache.INSTANCE.BLOCK_TO_PALETTE.get();
        final int[] paletteToBlock = FaweCache.INSTANCE.PALETTE_TO_BLOCK.get();
        final long[] blockStates = FaweCache.INSTANCE.BLOCK_STATES.get();
        final int[] blocksCopy = FaweCache.INSTANCE.SECTION_BLOCKS.get();
        try {
            final short[] nonEmptyBlockCount = (short[])(fastmode ? new short[1] : null);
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
            final ChunkSection section = newChunkSection(layer);
            final DataPaletteBlock<IBlockData> dataPaletteBlocks = (DataPaletteBlock<IBlockData>)section.getBlocks();
            final long[] bits = Arrays.copyOfRange(blockStates, 0, blockBitArrayEnd);
            final DataBits nmsBits = new DataBits(bitsPerEntry, 4096, bits);
            DataPalette<IBlockData> palette;
            if (bitsPerEntry <= 4) {
                palette = (DataPalette<IBlockData>)new DataPaletteLinear(Block.p, bitsPerEntry, (DataPaletteExpandable)dataPaletteBlocks, (Function)GameProfileSerializer::c);
            }
            else if (bitsPerEntry < 9) {
                palette = (DataPalette<IBlockData>)new DataPaletteHash(Block.p, bitsPerEntry, (DataPaletteExpandable)dataPaletteBlocks, (Function)GameProfileSerializer::c, (Function)GameProfileSerializer::a);
            }
            else {
                palette = (DataPalette<IBlockData>)ChunkSection.d;
            }
            if (bitsPerEntry < 9) {
                for (final int ordinal : paletteToBlock) {
                    blockToPalette[ordinal] = Integer.MAX_VALUE;
                    final BlockState state = BlockTypesCache.states[ordinal];
                    final IBlockData ibd = ((BlockMaterial_1_17)state.getMaterial()).getState();
                    palette.a((Object)ibd);
                }
            }
            try {
                BukkitAdapter_1_17.fieldBits.set(dataPaletteBlocks, nmsBits);
                BukkitAdapter_1_17.fieldPalette.set(dataPaletteBlocks, palette);
                BukkitAdapter_1_17.fieldSize.set(dataPaletteBlocks, bitsPerEntry);
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            if (!fastmode) {
                section.recalcBlockCounts();
            }
            else {
                try {
                    BukkitAdapter_1_17.fieldNonEmptyBlockCount.set(section, nonEmptyBlockCount[0]);
                }
                catch (final IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
            return section;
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
        BukkitAdapter_1_17.fieldFluidCount.setShort(section, (short)0);
        BukkitAdapter_1_17.fieldTickingBlockCount.setShort(section, (short)0);
        BukkitAdapter_1_17.fieldNonEmptyBlockCount.setShort(section, (short)0);
        if (PaperLib.isPaper()) {
            ((IBlockDataList)BukkitAdapter_1_17.fieldTickingList.get(section)).clear();
        }
    }
    
    public static BiomeBase[] getBiomeArray(final BiomeStorage storage) {
        try {
            return (BiomeBase[])BukkitAdapter_1_17.fieldBiomeArray.get(storage);
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static BiomeType adapt(final BiomeBase base, final GeneratorAccess world) {
        final MinecraftKey key = world.t().b(IRegistry.aO).getKey((Object)base);
        if (key == null) {
            return (world.t().b(IRegistry.aO).getId((Object)base) == -1) ? BiomeTypes.OCEAN : null;
        }
        return BiomeTypes.get(key.toString().toLowerCase(Locale.ROOT));
    }
    
    static void removeBeacon(final TileEntity beacon, final Chunk nmsChunk) {
        try {
            if (nmsChunk.h || nmsChunk.level.isClientSide()) {
                final TileEntity tileentity = nmsChunk.l.remove(beacon.getPosition());
                if (tileentity != null) {
                    if (!nmsChunk.level.y) {
                        final Block block = beacon.getBlock().getBlock();
                        if (block instanceof final ITileEntity tileEntity) {
                            final GameEventListener gameeventlistener = tileEntity.a((World)nmsChunk.level, beacon);
                            if (gameeventlistener != null) {
                                final int i = SectionPosition.a(beacon.getPosition().getY());
                                final GameEventDispatcher gameeventdispatcher = nmsChunk.a(i);
                                gameeventdispatcher.b(gameeventlistener);
                                if (gameeventdispatcher.a()) {
                                    try {
                                        ((Int2ObjectMap)BukkitAdapter_1_17.fieldEventDispatcherMap.get(nmsChunk)).remove(i);
                                    }
                                    catch (final IllegalAccessException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                    BukkitAdapter_1_17.fieldTileEntityRemoved.set(beacon, true);
                }
            }
            BukkitAdapter_1_17.methodremoveTickingBlockEntity.invoke(nmsChunk, beacon.getPosition());
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    static List<Entity> getEntities(final Chunk chunk) {
        final List<Entity> entities = new ArrayList<Entity>();
        final PersistentEntitySectionManager g = chunk.level.G;
        final long pair = new ChunkCoordIntPair(chunk.locX, chunk.locZ).pair();
        final List<Entity> obj = entities;
        Objects.requireNonNull((ArrayList)obj);
        g.a(pair, (Consumer)obj::add);
        return entities;
    }
    
    static {
        try {
            (fieldSize = DataPaletteBlock.class.getDeclaredField("l")).setAccessible(true);
            (fieldBits = DataPaletteBlock.class.getDeclaredField("c")).setAccessible(true);
            (fieldPalette = DataPaletteBlock.class.getDeclaredField("k")).setAccessible(true);
            (fieldBitsPerEntry = DataBits.class.getDeclaredField("c")).setAccessible(true);
            (fieldFluidCount = ChunkSection.class.getDeclaredField("h")).setAccessible(true);
            (fieldTickingBlockCount = ChunkSection.class.getDeclaredField("g")).setAccessible(true);
            (fieldNonEmptyBlockCount = ChunkSection.class.getDeclaredField("f")).setAccessible(true);
            if (PaperLib.isPaper()) {
                (fieldTickingList = ChunkSection.class.getDeclaredField("i")).setAccessible(true);
            }
            else {
                fieldTickingList = null;
            }
            (fieldBiomeArray = BiomeStorage.class.getDeclaredField("f")).setAccessible(true);
            final Method declaredGetVisibleChunk = PlayerChunkMap.class.getDeclaredMethod("getVisibleChunk", Long.TYPE);
            declaredGetVisibleChunk.setAccessible(true);
            methodGetVisibleChunk = MethodHandles.lookup().unreflect(declaredGetVisibleChunk);
            final Unsafe unsafe = ReflectionUtils.getUnsafe();
            fieldLock = DataPaletteBlock.class.getDeclaredField("m");
            fieldLockOffset = unsafe.objectFieldOffset(BukkitAdapter_1_17.fieldLock);
            (fieldEventDispatcherMap = Chunk.class.getDeclaredField("x")).setAccessible(true);
            final Method removeTickingBlockEntity = Chunk.class.getDeclaredMethod("l", BlockPosition.class);
            removeTickingBlockEntity.setAccessible(true);
            methodremoveTickingBlockEntity = MethodHandles.lookup().unreflect(removeTickingBlockEntity);
            (fieldTileEntityRemoved = TileEntity.class.getDeclaredField("p")).setAccessible(true);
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
    }
}
