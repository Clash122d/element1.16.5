// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.TileEntity;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import java.util.Locale;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import net.minecraft.server.v1_16_R3.IRegistry;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.server.v1_16_R3.GeneratorAccess;
import net.minecraft.server.v1_16_R3.BiomeBase;
import net.minecraft.server.v1_16_R3.BiomeStorage;
import com.sk89q.worldedit.world.block.BlockState;
import net.minecraft.server.v1_16_R3.DataPalette;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import net.minecraft.server.v1_16_R3.DataPaletteHash;
import net.minecraft.server.v1_16_R3.DataPaletteExpandable;
import net.minecraft.server.v1_16_R3.DataPaletteLinear;
import net.minecraft.server.v1_16_R3.GameProfileSerializer;
import net.minecraft.server.v1_16_R3.DataBits;
import java.util.Arrays;
import com.fastasyncworldedit.core.math.BitArrayUnstretched;
import net.minecraft.server.v1_16_R3.Block;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.FaweCache;
import java.util.function.Function;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;
import net.minecraft.server.v1_16_R3.LightEngine;
import net.minecraft.server.v1_16_R3.PacketPlayOutLightUpdate;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutMapChunk;
import java.util.Optional;
import com.mojang.datafixers.util.Either;
import net.minecraft.server.v1_16_R3.PlayerChunkMap;
import net.minecraft.server.v1_16_R3.ChunkCoordIntPair;
import net.minecraft.server.v1_16_R3.PlayerChunk;
import java.util.concurrent.CompletableFuture;
import com.fastasyncworldedit.core.util.TaskManager;
import org.bukkit.craftbukkit.v1_16_R3.CraftChunk;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import net.minecraft.server.v1_16_R3.Chunk;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.DataPaletteBlock;
import sun.misc.Unsafe;
import java.util.concurrent.locks.ReentrantLock;
import com.fastasyncworldedit.bukkit.adapter.DelegateLock;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import net.minecraft.server.v1_16_R3.ChunkSection;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import com.fastasyncworldedit.bukkit.adapter.NMSAdapter;

public final class BukkitAdapter_1_16_5 extends NMSAdapter
{
    public static final Field fieldBits;
    public static final Field fieldPalette;
    public static final Field fieldSize;
    public static final Field fieldBitsPerEntry;
    private static final Field fieldFluidCount;
    private static final Field fieldTickingBlockCount;
    private static final Field fieldNonEmptyBlockCount;
    private static final Field fieldBiomeArray;
    private static final MethodHandle methodGetVisibleChunk;
    private static final int CHUNKSECTION_BASE;
    private static final int CHUNKSECTION_SHIFT;
    private static final Field fieldLock;
    private static final long fieldLockOffset;
    private static final Field fieldTileEntityRemoved;
    
    static boolean setSectionAtomic(final ChunkSection[] sections, final ChunkSection expected, final ChunkSection value, final int layer) {
        final long offset = ((long)layer << BukkitAdapter_1_16_5.CHUNKSECTION_SHIFT) + BukkitAdapter_1_16_5.CHUNKSECTION_BASE;
        return layer >= 0 && layer < sections.length && ReflectionUtils.getUnsafe().compareAndSwapObject(sections, offset, expected, value);
    }
    
    static DelegateLock applyLock(final ChunkSection section) {
        try {
            synchronized (section) {
                final Unsafe unsafe = ReflectionUtils.getUnsafe();
                final DataPaletteBlock<IBlockData> blocks = (DataPaletteBlock<IBlockData>)section.getBlocks();
                final ReentrantLock currentLock = (ReentrantLock)unsafe.getObject(blocks, BukkitAdapter_1_16_5.fieldLockOffset);
                if (currentLock instanceof final DelegateLock delegateLock) {
                    return delegateLock;
                }
                final DelegateLock newLock = new DelegateLock(currentLock);
                unsafe.putObject(blocks, BukkitAdapter_1_16_5.fieldLockOffset, newLock);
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
        final PlayerChunkMap chunkMap = nmsWorld.getChunkProvider().playerChunkMap;
        try {
            return BukkitAdapter_1_16_5.methodGetVisibleChunk.invoke(chunkMap, ChunkCoordIntPair.pair(chunkX, chunkZ));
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
        Optional<Chunk> optional = playerChunk.a().getNow(PlayerChunk.UNLOADED_CHUNK).left();
        if (PaperLib.isPaper()) {
            optional = optional.or(() -> Optional.ofNullable(nmsWorld.getChunkProvider().getChunkAtIfLoadedImmediately(chunkX, chunkZ)));
        }
        if (optional.isEmpty()) {
            return;
        }
        final Chunk chunk = optional.get();
        TaskManager.taskManager().task(() -> {
            final PacketPlayOutMapChunk chunkPacket = new PacketPlayOutMapChunk(chunk, 65535);
            playerChunk.players.a(chunkCoordIntPair, false).forEach(p -> p.playerConnection.sendPacket((Packet)chunkPacket));
            if (lighting) {
                final boolean trustEdges = true;
                final PacketPlayOutLightUpdate packet = new PacketPlayOutLightUpdate(chunkCoordIntPair, (LightEngine)nmsWorld.getChunkProvider().getLightEngine(), trustEdges);
                playerChunk.players.a(chunkCoordIntPair, false).forEach(p -> p.playerConnection.sendPacket((Packet)packet));
            }
        });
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
                bitsPerEntry = MathMan.log2nlz(Block.REGISTRY_ID.a() - 1);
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
                palette = (DataPalette<IBlockData>)new DataPaletteLinear(Block.REGISTRY_ID, bitsPerEntry, (DataPaletteExpandable)dataPaletteBlocks, (Function)GameProfileSerializer::c);
            }
            else if (bitsPerEntry < 9) {
                palette = (DataPalette<IBlockData>)new DataPaletteHash(Block.REGISTRY_ID, bitsPerEntry, (DataPaletteExpandable)dataPaletteBlocks, (Function)GameProfileSerializer::c, (Function)GameProfileSerializer::a);
            }
            else {
                palette = (DataPalette<IBlockData>)ChunkSection.GLOBAL_PALETTE;
            }
            if (bitsPerEntry < 9) {
                for (final int ordinal : paletteToBlock) {
                    blockToPalette[ordinal] = Integer.MAX_VALUE;
                    final BlockState state = BlockTypesCache.states[ordinal];
                    final IBlockData ibd = ((BlockMaterial_1_16_5)state.getMaterial()).getState();
                    palette.a((Object)ibd);
                }
            }
            try {
                BukkitAdapter_1_16_5.fieldBits.set(dataPaletteBlocks, nmsBits);
                BukkitAdapter_1_16_5.fieldPalette.set(dataPaletteBlocks, palette);
                BukkitAdapter_1_16_5.fieldSize.set(dataPaletteBlocks, bitsPerEntry);
            }
            catch (final IllegalAccessException e) {
                throw new RuntimeException(e);
            }
            if (!fastmode) {
                section.recalcBlockCounts();
            }
            else {
                try {
                    BukkitAdapter_1_16_5.fieldNonEmptyBlockCount.set(section, nonEmptyBlockCount[0]);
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
        return new ChunkSection(layer << 4);
    }
    
    public static void clearCounts(final ChunkSection section) throws IllegalAccessException {
        BukkitAdapter_1_16_5.fieldFluidCount.setShort(section, (short)0);
        BukkitAdapter_1_16_5.fieldTickingBlockCount.setShort(section, (short)0);
        BukkitAdapter_1_16_5.fieldNonEmptyBlockCount.setShort(section, (short)0);
        if (PaperLib.isPaper()) {
            section.tickingList.clear();
        }
    }
    
    public static BiomeBase[] getBiomeArray(final BiomeStorage storage) {
        try {
            return (BiomeBase[])BukkitAdapter_1_16_5.fieldBiomeArray.get(storage);
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static BiomeType adapt(final BiomeBase base, final GeneratorAccess world) {
        final MinecraftKey key = world.r().b(IRegistry.ay).getKey((Object)base);
        if (key == null) {
            return (world.r().b(IRegistry.ay).a((Object)base) == -1) ? BiomeTypes.OCEAN : null;
        }
        return BiomeTypes.get(key.toString().toLowerCase(Locale.ROOT));
    }
    
    static void removeBeacon(final TileEntity beacon, final Chunk nmsChunk) {
        try {
            if (nmsChunk.loaded || nmsChunk.world.s_()) {
                nmsChunk.tileEntities.remove(beacon.getPosition());
            }
            BukkitAdapter_1_16_5.fieldTileEntityRemoved.set(beacon, true);
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    static {
        try {
            (fieldSize = DataPaletteBlock.class.getDeclaredField("i")).setAccessible(true);
            (fieldBits = DataPaletteBlock.class.getDeclaredField("a")).setAccessible(true);
            (fieldPalette = DataPaletteBlock.class.getDeclaredField("h")).setAccessible(true);
            (fieldBitsPerEntry = DataBits.class.getDeclaredField("c")).setAccessible(true);
            (fieldFluidCount = ChunkSection.class.getDeclaredField("e")).setAccessible(true);
            (fieldTickingBlockCount = ChunkSection.class.getDeclaredField("tickingBlockCount")).setAccessible(true);
            (fieldNonEmptyBlockCount = ChunkSection.class.getDeclaredField("nonEmptyBlockCount")).setAccessible(true);
            (fieldBiomeArray = BiomeStorage.class.getDeclaredField("h")).setAccessible(true);
            final Method declaredGetVisibleChunk = PlayerChunkMap.class.getDeclaredMethod("getVisibleChunk", Long.TYPE);
            declaredGetVisibleChunk.setAccessible(true);
            methodGetVisibleChunk = MethodHandles.lookup().unreflect(declaredGetVisibleChunk);
            final Unsafe unsafe = ReflectionUtils.getUnsafe();
            fieldLock = DataPaletteBlock.class.getDeclaredField("j");
            fieldLockOffset = unsafe.objectFieldOffset(BukkitAdapter_1_16_5.fieldLock);
            (fieldTileEntityRemoved = TileEntity.class.getDeclaredField("f")).setAccessible(true);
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
