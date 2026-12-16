// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.List;
import com.sk89q.jnbt.EndTag;
import java.util.ArrayList;
import com.sk89q.jnbt.ListTag;
import java.util.Collection;
import com.sk89q.jnbt.Tag;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.jnbt.StringTag;
import com.sk89q.jnbt.LongArrayTag;
import com.sk89q.jnbt.IntArrayTag;
import com.sk89q.jnbt.ByteArrayTag;
import com.sk89q.jnbt.LongTag;
import com.sk89q.jnbt.FloatTag;
import com.sk89q.jnbt.ByteTag;
import com.sk89q.jnbt.DoubleTag;
import com.sk89q.jnbt.IntTag;
import com.sk89q.jnbt.ShortTag;
import java.util.HashMap;
import com.fastasyncworldedit.core.math.BitArrayUnstretched;
import com.fastasyncworldedit.core.math.BitArray;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.util.MathMan;
import java.util.function.LongFunction;
import java.util.function.Function;
import javax.annotation.Nonnull;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import java.util.Objects;
import com.fastasyncworldedit.core.queue.implementation.QueuePool;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Supplier;
import java.util.Arrays;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import java.util.concurrent.atomic.AtomicBoolean;
import com.fastasyncworldedit.core.util.collection.CleanableThreadLocal;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.fastasyncworldedit.core.internal.exception.FaweBlockBagException;
import com.fastasyncworldedit.core.queue.Pool;
import com.fastasyncworldedit.core.queue.IChunkSet;
import java.util.IdentityHashMap;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.queue.Trimable;

public enum FaweCache implements Trimable
{
    @Deprecated(forRemoval = true, since = "2.0.0")
    IMP, 
    INSTANCE;
    
    private static final Logger LOGGER;
    public final int BLOCKS_PER_LAYER = 4096;
    public final char[] EMPTY_CHAR_4096;
    private final IdentityHashMap<Class<? extends IChunkSet>, Pool<? extends IChunkSet>> REGISTERED_POOLS;
    public static final FaweBlockBagException BLOCK_BAG;
    public static final FaweException MANUAL;
    public static final FaweException NO_REGION;
    public static final FaweException OUTSIDE_REGION;
    public static final FaweException MAX_CHECKS;
    public static final FaweException MAX_CHANGES;
    public static final FaweException LOW_MEMORY;
    public static final FaweException MAX_ENTITIES;
    public static final FaweException MAX_TILES;
    public static final FaweException MAX_ITERATIONS;
    public static final FaweException PLAYER_ONLY;
    public static final FaweException ACTOR_REQUIRED;
    public final CleanableThreadLocal<AtomicBoolean> CHUNK_FLAG;
    public final CleanableThreadLocal<byte[]> BYTE_BUFFER_8192;
    public final CleanableThreadLocal<int[]> BLOCK_TO_PALETTE;
    public final CleanableThreadLocal<char[]> SECTION_BITS_TO_CHAR;
    public final CleanableThreadLocal<int[]> PALETTE_TO_BLOCK;
    public final CleanableThreadLocal<char[]> PALETTE_TO_BLOCK_CHAR;
    public final CleanableThreadLocal<long[]> BLOCK_STATES;
    public final CleanableThreadLocal<int[]> SECTION_BLOCKS;
    public final CleanableThreadLocal<int[]> INDEX_STORE;
    private final CleanableThreadLocal<Palette> PALETTE_CACHE;
    public CleanableThreadLocal<MutableBlockVector3> MUTABLE_BLOCKVECTOR3;
    public CleanableThreadLocal<MutableVector3> MUTABLE_VECTOR3;
    
    private FaweCache() {
        this.EMPTY_CHAR_4096 = new char[4096];
        this.REGISTERED_POOLS = new IdentityHashMap<Class<? extends IChunkSet>, Pool<? extends IChunkSet>>();
        this.CHUNK_FLAG = new CleanableThreadLocal<AtomicBoolean>(AtomicBoolean::new);
        this.BYTE_BUFFER_8192 = new CleanableThreadLocal<byte[]>(() -> new byte[8192]);
        this.BLOCK_TO_PALETTE = new CleanableThreadLocal<int[]>(() -> {
            final int[] result = new int[BlockTypesCache.states.length];
            Arrays.fill(result, Integer.MAX_VALUE);
            return result;
        });
        this.SECTION_BITS_TO_CHAR = new CleanableThreadLocal<char[]>(() -> new char[4096]);
        this.PALETTE_TO_BLOCK = new CleanableThreadLocal<int[]>(() -> new int[65536]);
        this.PALETTE_TO_BLOCK_CHAR = new CleanableThreadLocal<char[]>(() -> new char[65536], a -> Arrays.fill(a, '\uffff'));
        this.BLOCK_STATES = new CleanableThreadLocal<long[]>(() -> new long[2048]);
        this.SECTION_BLOCKS = new CleanableThreadLocal<int[]>(() -> new int[4096]);
        this.INDEX_STORE = new CleanableThreadLocal<int[]>(() -> new int[256]);
        this.PALETTE_CACHE = new CleanableThreadLocal<Palette>(Palette::new);
        this.MUTABLE_BLOCKVECTOR3 = new CleanableThreadLocal<MutableBlockVector3>(MutableBlockVector3::new);
        this.MUTABLE_VECTOR3 = new CleanableThreadLocal<MutableVector3>((Supplier)MutableVector3::new) {
            @Override
            public MutableVector3 init() {
                return new MutableVector3();
            }
        };
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        this.CHUNK_FLAG.clean();
        this.BYTE_BUFFER_8192.clean();
        this.BLOCK_TO_PALETTE.clean();
        this.PALETTE_TO_BLOCK.clean();
        this.BLOCK_STATES.clean();
        this.SECTION_BLOCKS.clean();
        this.PALETTE_CACHE.clean();
        this.PALETTE_TO_BLOCK_CHAR.clean();
        this.INDEX_STORE.clean();
        this.MUTABLE_VECTOR3.clean();
        this.MUTABLE_BLOCKVECTOR3.clean();
        this.SECTION_BITS_TO_CHAR.clean();
        for (final Map.Entry<Class<? extends IChunkSet>, Pool<? extends IChunkSet>> entry : this.REGISTERED_POOLS.entrySet()) {
            final Pool<? extends IChunkSet> pool = entry.getValue();
            pool.clear();
        }
        return false;
    }
    
    public synchronized <T extends IChunkSet> Pool<T> registerPool(final Class<T> clazz, final Supplier<T> cache, final boolean buffer) {
        Preconditions.checkNotNull((Object)cache);
        Pool<T> pool;
        if (buffer) {
            pool = new QueuePool<T>(cache);
        }
        else {
            Objects.requireNonNull(cache);
            pool = cache::get;
        }
        final Pool<? extends IChunkSet> previous = this.REGISTERED_POOLS.putIfAbsent(clazz, pool);
        if (previous != null) {
            throw new IllegalStateException("Previous key");
        }
        return pool;
    }
    
    public <T, V> LoadingCache<T, V> createCache(final Supplier<V> withInitial) {
        return (LoadingCache<T, V>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<T, V>() {
            public V load(@Nonnull final T key) {
                return withInitial.get();
            }
        });
    }
    
    public <T, V> LoadingCache<T, V> createCache(final Function<T, V> withInitial) {
        return (LoadingCache<T, V>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<T, V>() {
            public V load(@Nonnull final T key) {
                return withInitial.apply(key);
            }
        });
    }
    
    public <V> LongFunction<V> createMainThreadSafeCache(final Supplier<V> withInitial) {
        return new LongFunction<V>() {
            private final LoadingCache<Long, V> loadingCache = Fawe.isMainThread() ? null : FaweCache.INSTANCE.createCache(withInitial);
            
            @Override
            public V apply(final long input) {
                return (V)((this.loadingCache != null) ? this.loadingCache.getUnchecked((Object)input) : withInitial.get());
            }
        };
    }
    
    public Palette toPalette(final int layerOffset, final char[] blocks) {
        return this.toPalette(layerOffset, null, blocks);
    }
    
    public Palette toPalette(final int layerOffset, final int[] blocks) {
        return this.toPalette(layerOffset, blocks, null);
    }
    
    private Palette toPalette(final int layerOffset, final int[] blocksInts, final char[] blocksChars) {
        final int[] blockToPalette = this.BLOCK_TO_PALETTE.get();
        final int[] paletteToBlock = this.PALETTE_TO_BLOCK.get();
        final long[] blockStates = this.BLOCK_STATES.get();
        final int[] blocksCopy = this.SECTION_BLOCKS.get();
        try {
            int num_palette = 0;
            final int blockIndexStart = layerOffset << 12;
            final int blockIndexEnd = blockIndexStart + 4096;
            if (blocksChars != null) {
                for (int i = blockIndexStart, j = 0; i < blockIndexEnd; ++i, ++j) {
                    final int ordinal = blocksChars[i];
                    int palette = blockToPalette[ordinal];
                    if (palette == Integer.MAX_VALUE) {
                        palette = (blockToPalette[ordinal] = num_palette);
                        paletteToBlock[num_palette] = ordinal;
                        ++num_palette;
                    }
                    blocksCopy[j] = palette;
                }
            }
            else {
                if (blocksInts == null) {
                    throw new IllegalArgumentException();
                }
                for (int i = blockIndexStart, j = 0; i < blockIndexEnd; ++i, ++j) {
                    final int ordinal = blocksInts[i];
                    int palette = blockToPalette[ordinal];
                    if (palette == Integer.MAX_VALUE) {
                        palette = (blockToPalette[ordinal] = num_palette);
                        paletteToBlock[num_palette] = ordinal;
                        ++num_palette;
                    }
                    blocksCopy[j] = palette;
                }
            }
            for (int i = 0; i < num_palette; ++i) {
                blockToPalette[paletteToBlock[i]] = Integer.MAX_VALUE;
            }
            int bitsPerEntry = MathMan.log2nlz(num_palette - 1);
            if (Settings.settings().PROTOCOL_SUPPORT_FIX || num_palette != 1) {
                bitsPerEntry = Math.max(bitsPerEntry, 4);
            }
            else {
                bitsPerEntry = Math.max(bitsPerEntry, 1);
            }
            int blockBitArrayEnd = bitsPerEntry * 4096 >> 6;
            if (num_palette == 1) {
                blockStates[0] = 0L;
                blockBitArrayEnd = 1;
            }
            else {
                final BitArray bitArray = new BitArray(bitsPerEntry, 4096, blockStates);
                bitArray.fromRaw(blocksCopy);
            }
            final Palette palette2 = this.PALETTE_CACHE.get();
            palette2.bitsPerEntry = bitsPerEntry;
            palette2.paletteToBlockLength = num_palette;
            palette2.paletteToBlock = paletteToBlock;
            palette2.blockStatesLength = blockBitArrayEnd;
            palette2.blockStates = blockStates;
            return palette2;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            Arrays.fill(blockToPalette, Integer.MAX_VALUE);
            throw e;
        }
    }
    
    public Palette toPaletteUnstretched(final int layerOffset, final char[] blocks) {
        return this.toPaletteUnstretched(layerOffset, null, blocks);
    }
    
    private Palette toPaletteUnstretched(final int layerOffset, final int[] blocksInts, final char[] blocksChars) {
        final int[] blockToPalette = this.BLOCK_TO_PALETTE.get();
        final int[] paletteToBlock = this.PALETTE_TO_BLOCK.get();
        final long[] blockStates = this.BLOCK_STATES.get();
        final int[] blocksCopy = this.SECTION_BLOCKS.get();
        try {
            int num_palette = 0;
            final int blockIndexStart = layerOffset << 12;
            final int blockIndexEnd = blockIndexStart + 4096;
            if (blocksChars != null) {
                for (int i = blockIndexStart, j = 0; i < blockIndexEnd; ++i, ++j) {
                    final int ordinal = blocksChars[i];
                    int palette = blockToPalette[ordinal];
                    if (palette == Integer.MAX_VALUE) {
                        palette = (blockToPalette[ordinal] = num_palette);
                        paletteToBlock[num_palette] = ordinal;
                        ++num_palette;
                    }
                    blocksCopy[j] = palette;
                }
            }
            else {
                if (blocksInts == null) {
                    throw new IllegalArgumentException();
                }
                for (int i = blockIndexStart, j = 0; i < blockIndexEnd; ++i, ++j) {
                    final int ordinal = blocksInts[i];
                    int palette = blockToPalette[ordinal];
                    if (palette == Integer.MAX_VALUE) {
                        palette = (blockToPalette[ordinal] = num_palette);
                        paletteToBlock[num_palette] = ordinal;
                        ++num_palette;
                    }
                    blocksCopy[j] = palette;
                }
            }
            for (int i = 0; i < num_palette; ++i) {
                blockToPalette[paletteToBlock[i]] = Integer.MAX_VALUE;
            }
            int bitsPerEntry = MathMan.log2nlz(num_palette - 1);
            if (Settings.settings().PROTOCOL_SUPPORT_FIX || num_palette != 1) {
                bitsPerEntry = Math.max(bitsPerEntry, 4);
            }
            else {
                bitsPerEntry = Math.max(bitsPerEntry, 1);
            }
            final int blocksPerLong = MathMan.floorZero(64.0 / bitsPerEntry);
            int blockBitArrayEnd = MathMan.ceilZero(4096.0f / blocksPerLong);
            if (num_palette == 1) {
                blockStates[0] = 0L;
                blockBitArrayEnd = 1;
            }
            else {
                final BitArrayUnstretched bitArray = new BitArrayUnstretched(bitsPerEntry, 4096, blockStates);
                bitArray.fromRaw(blocksCopy);
            }
            final Palette palette2 = this.PALETTE_CACHE.get();
            palette2.bitsPerEntry = bitsPerEntry;
            palette2.paletteToBlockLength = num_palette;
            palette2.paletteToBlock = paletteToBlock;
            palette2.blockStatesLength = blockBitArrayEnd;
            palette2.blockStates = blockStates;
            return palette2;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            Arrays.fill(blockToPalette, Integer.MAX_VALUE);
            throw e;
        }
    }
    
    public Map<String, Object> asMap(final Object... pairs) {
        final HashMap<String, Object> map = new HashMap<String, Object>(pairs.length >> 1);
        for (int i = 0; i < pairs.length; i += 2) {
            final String key = (String)pairs[i];
            final Object value = pairs[i + 1];
            map.put(key, value);
        }
        return map;
    }
    
    public ShortTag asTag(final short value) {
        return new ShortTag(value);
    }
    
    public IntTag asTag(final int value) {
        return new IntTag(value);
    }
    
    public DoubleTag asTag(final double value) {
        return new DoubleTag(value);
    }
    
    public ByteTag asTag(final byte value) {
        return new ByteTag(value);
    }
    
    public FloatTag asTag(final float value) {
        return new FloatTag(value);
    }
    
    public LongTag asTag(final long value) {
        return new LongTag(value);
    }
    
    public ByteArrayTag asTag(final byte[] value) {
        return new ByteArrayTag(value);
    }
    
    public IntArrayTag asTag(final int[] value) {
        return new IntArrayTag(value);
    }
    
    public LongArrayTag asTag(final long[] value) {
        return new LongArrayTag(value);
    }
    
    public StringTag asTag(final String value) {
        return new StringTag(value);
    }
    
    public CompoundTag asTag(final Map<String, Object> value) {
        final HashMap<String, Tag> map = new HashMap<String, Tag>();
        for (final Map.Entry<String, Object> entry : value.entrySet()) {
            final Object child = entry.getValue();
            final Tag tag = this.asTag(child);
            map.put(entry.getKey(), tag);
        }
        return new CompoundTag(map);
    }
    
    public Tag asTag(final Object value) {
        if (value instanceof Integer) {
            return this.asTag((int)value);
        }
        if (value instanceof Short) {
            return this.asTag((short)value);
        }
        if (value instanceof Double) {
            return this.asTag((double)value);
        }
        if (value instanceof Byte) {
            return this.asTag((byte)value);
        }
        if (value instanceof Float) {
            return this.asTag((float)value);
        }
        if (value instanceof Long) {
            return this.asTag((long)value);
        }
        if (value instanceof final String s) {
            return this.asTag(s);
        }
        if (value instanceof Map) {
            return this.asTag((Map<String, Object>)value);
        }
        if (value instanceof final Collection collection) {
            return this.asTag(collection);
        }
        if (value instanceof final Object[]array) {
            return this.asTag(array);
        }
        if (value instanceof final byte[]array2) {
            return this.asTag(array2);
        }
        if (value instanceof final int[]array3) {
            return this.asTag(array3);
        }
        if (value instanceof final long[]array4) {
            return this.asTag(array4);
        }
        if (value instanceof final Tag tag) {
            return tag;
        }
        if (value instanceof Boolean) {
            return this.asTag((byte)(((boolean)value) ? 1 : 0));
        }
        FaweCache.LOGGER.error("Invalid nbt: {}", value);
        return null;
    }
    
    public ListTag asTag(final Object... values) {
        Class<? extends Tag> clazz = null;
        final List<Tag> list = new ArrayList<Tag>(values.length);
        for (final Object value : values) {
            final Tag tag = this.asTag(value);
            if (clazz == null) {
                clazz = tag.getClass();
            }
            list.add(tag);
        }
        if (clazz == null) {
            clazz = EndTag.class;
        }
        return new ListTag(clazz, list);
    }
    
    public ListTag asTag(final Collection values) {
        Class<? extends Tag> clazz = null;
        final List<Tag> list = new ArrayList<Tag>(values.size());
        for (final Object value : values) {
            final Tag tag = this.asTag(value);
            if (clazz == null) {
                clazz = tag.getClass();
            }
            list.add(tag);
        }
        if (clazz == null) {
            clazz = EndTag.class;
        }
        return new ListTag(clazz, list);
    }
    
    public ThreadPoolExecutor newBlockingExecutor() {
        final int nThreads = Settings.settings().QUEUE.PARALLEL_THREADS;
        final ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<Runnable>(nThreads, true);
        return new ThreadPoolExecutor(nThreads, nThreads, 0L, TimeUnit.MILLISECONDS, queue, Executors.defaultThreadFactory(), new ThreadPoolExecutor.CallerRunsPolicy()) {
            private final boolean[] faweExceptionReasonsUsed = new boolean[FaweException.Type.values().length];
            private int lastException = Integer.MIN_VALUE;
            private int count = 0;
            
            @Override
            protected synchronized void afterExecute(final Runnable runnable, Throwable throwable) {
                super.afterExecute(runnable, throwable);
                if (throwable == null && runnable instanceof Future) {
                    try {
                        final Future<?> future = (Future<?>)runnable;
                        if (future.isDone()) {
                            future.get();
                        }
                    }
                    catch (final CancellationException ce) {
                        throwable = ce;
                    }
                    catch (final ExecutionException ee) {
                        throwable = ee.getCause();
                    }
                    catch (final InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
                if (throwable != null) {
                    if (throwable instanceof final FaweException ex2) {
                        this.handleFaweException(ex2);
                    }
                    else if (throwable.getCause() instanceof final FaweException ex) {
                        this.handleFaweException(ex);
                    }
                    else {
                        final int hash = (throwable.getMessage() != null) ? throwable.getMessage().hashCode() : 0;
                        if (hash != this.lastException) {
                            this.lastException = hash;
                            FaweCache.LOGGER.catching(throwable);
                            this.count = 0;
                        }
                        else if (this.count < Settings.settings().QUEUE.PARALLEL_THREADS) {
                            FaweCache.LOGGER.warn(throwable.getMessage());
                            ++this.count;
                        }
                    }
                }
            }
            
            private void handleFaweException(final FaweException e) {
                final FaweException.Type type = e.getType();
                if (e.getType() == FaweException.Type.OTHER) {
                    FaweCache.LOGGER.catching((Throwable)e);
                }
                else if (!this.faweExceptionReasonsUsed[type.ordinal()]) {
                    this.faweExceptionReasonsUsed[type.ordinal()] = true;
                    FaweCache.LOGGER.warn("FaweException: " + e.getMessage());
                }
            }
        };
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        BLOCK_BAG = new FaweBlockBagException();
        MANUAL = new FaweException(Caption.of("fawe.cancel.reason.manual", new Object[0]), FaweException.Type.MANUAL);
        NO_REGION = new FaweException(Caption.of("fawe.cancel.reason.no.region", new Object[0]), FaweException.Type.NO_REGION);
        OUTSIDE_REGION = new FaweException(Caption.of("fawe.cancel.reason.outside.region", new Object[0]), FaweException.Type.OUTSIDE_REGION);
        MAX_CHECKS = new FaweException(Caption.of("fawe.cancel.reason.max.checks", new Object[0]), FaweException.Type.MAX_CHECKS);
        MAX_CHANGES = new FaweException(Caption.of("fawe.cancel.reason.max.changes", new Object[0]), FaweException.Type.MAX_CHANGES);
        LOW_MEMORY = new FaweException(Caption.of("fawe.cancel.reason.low.memory", new Object[0]), FaweException.Type.LOW_MEMORY);
        MAX_ENTITIES = new FaweException(Caption.of("fawe.cancel.reason.max.entities", new Object[0]), FaweException.Type.MAX_ENTITIES);
        MAX_TILES = new FaweException(Caption.of("fawe.cancel.reason.max.tiles", FaweException.Type.MAX_TILES));
        MAX_ITERATIONS = new FaweException(Caption.of("fawe.cancel.reason.max.iterations", new Object[0]), FaweException.Type.MAX_ITERATIONS);
        PLAYER_ONLY = new FaweException(Caption.of("fawe.cancel.reason.player-only", new Object[0]), FaweException.Type.PLAYER_ONLY);
        ACTOR_REQUIRED = new FaweException(Caption.of("fawe.cancel.reason.actor-required", new Object[0]), FaweException.Type.ACTOR_REQUIRED);
    }
    
    public static final class Palette
    {
        public int bitsPerEntry;
        public int paletteToBlockLength;
        public int[] paletteToBlock;
        public int blockStatesLength;
        public long[] blockStates;
    }
}
