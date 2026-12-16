// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import java.util.Collections;
import org.bukkit.generator.WorldInfo;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.block.Biome;
import java.util.concurrent.CompletableFuture;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.bukkit.generator.BiomeProvider;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Comparator;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.function.pattern.Pattern;
import org.bukkit.generator.BlockPopulator;
import java.util.Iterator;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkCache;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import java.util.Arrays;
import java.util.concurrent.Future;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.List;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.concurrent.Executors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.util.MathMan;
import java.util.Random;
import java.util.LinkedHashMap;
import com.fastasyncworldedit.core.queue.implementation.SingleThreadQueueExtent;
import java.util.concurrent.ExecutorService;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectOpenHashMap;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.util.Map;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.World;
import org.apache.logging.log4j.Logger;

public abstract class Regenerator<IChunkAccess, ProtoChunk extends IChunkAccess, Chunk extends IChunkAccess, ChunkStatus extends ChunkStatusWrapper<IChunkAccess>>
{
    private static final Logger LOGGER;
    protected final World originalBukkitWorld;
    protected final Region region;
    protected final Extent target;
    protected final RegenOptions options;
    protected final Map<ChunkStatus, Concurrency> chunkStati;
    private final Long2ObjectLinkedOpenHashMap<ProtoChunk> protoChunks;
    private final Long2ObjectOpenHashMap<Chunk> chunks;
    protected boolean generateConcurrent;
    protected long seed;
    private ExecutorService executor;
    private SingleThreadQueueExtent source;
    
    public Regenerator(final World originalBukkitWorld, final Region region, final Extent target, final RegenOptions options) {
        this.chunkStati = new LinkedHashMap<ChunkStatus, Concurrency>();
        this.protoChunks = new Long2ObjectLinkedOpenHashMap<ProtoChunk>();
        this.chunks = new Long2ObjectOpenHashMap<Chunk>();
        this.generateConcurrent = true;
        this.originalBukkitWorld = originalBukkitWorld;
        this.region = region;
        this.target = target;
        this.options = options;
    }
    
    private static Random getChunkRandom(final long worldseed, final int x, final int z) {
        final Random random = new Random();
        random.setSeed(worldseed);
        final long xRand = random.nextLong() / 2L * 2L + 1L;
        final long zRand = random.nextLong() / 2L * 2L + 1L;
        random.setSeed(x * xRand + z * zRand ^ worldseed);
        return random;
    }
    
    public boolean regenerate() throws Exception {
        if (!this.prepare()) {
            return false;
        }
        try {
            if (!this.initNewWorld()) {
                this.cleanup0();
                return false;
            }
        }
        catch (final Exception e) {
            this.cleanup0();
            throw e;
        }
        try {
            if (!this.generate()) {
                this.cleanup0();
                return false;
            }
        }
        catch (final Exception e) {
            this.cleanup0();
            throw e;
        }
        try {
            this.copyToWorld();
        }
        catch (final Exception e) {
            this.cleanup0();
            throw e;
        }
        this.cleanup0();
        return true;
    }
    
    protected ProtoChunk getProtoChunkAt(final int x, final int z) {
        return this.protoChunks.get(MathMan.pairInt(x, z));
    }
    
    protected Chunk getChunkAt(final int x, final int z) {
        return this.chunks.get(MathMan.pairInt(x, z));
    }
    
    private boolean generate() throws Exception {
        if (this.generateConcurrent) {
            this.executor = Executors.newFixedThreadPool(Settings.settings().QUEUE.PARALLEL_THREADS, new ThreadFactoryBuilder().setNameFormat("fawe-regen-%d").build());
        }
        final Int2ObjectOpenHashMap<List<Long>> chunkCoordsForRadius = new Int2ObjectOpenHashMap<List<Long>>();
        int radius = 0;
        this.chunkStati.keySet().stream().map((Function<? super Object, ?>)ChunkStatusWrapper::requiredNeighborChunkRadius0).distinct().forEach(radius -> {
            if (radius == -1) {
                return;
            }
            else {
                final int border = 10 - radius;
                chunkCoordsForRadius.put(radius, this.getChunkCoordsRegen(this.region, border));
                return;
            }
        });
        final Iterator iterator = chunkCoordsForRadius.get(0).iterator();
        Long xz = null;
        while (iterator.hasNext()) {
            xz = (Long)iterator.next();
            final ProtoChunk chunk = this.createProtoChunk(MathMan.unpairIntX(xz), MathMan.unpairIntY(xz));
            this.protoChunks.put(xz, chunk);
        }
        final Int2ObjectOpenHashMap<Long2ObjectOpenHashMap<List<IChunkAccess>>> worldlimits = new Int2ObjectOpenHashMap<Long2ObjectOpenHashMap<List<IChunkAccess>>>();
        this.chunkStati.keySet().stream().map((Function<? super Object, ?>)ChunkStatusWrapper::requiredNeighborChunkRadius0).distinct().forEach(radius -> {
            if (radius == -1) {
                return;
            }
            else {
                final Long2ObjectOpenHashMap<List<IChunkAccess>> map = new Long2ObjectOpenHashMap<List<IChunkAccess>>();
                ((List)chunkCoordsForRadius.get(radius)).iterator();
                final Iterator iterator12;
                while (iterator12.hasNext()) {
                    final Long xz7 = iterator12.next();
                    final int x2 = MathMan.unpairIntX(xz7);
                    final int z2 = MathMan.unpairIntY(xz7);
                    final List<IChunkAccess> l = new ArrayList<IChunkAccess>((radius + 1 + radius) * (radius + 1 + radius));
                    for (int zz = z2 - radius; zz <= z2 + radius; ++zz) {
                        for (int xx = x2 - radius; xx <= x2 + radius; ++xx) {
                            l.add(this.protoChunks.get(MathMan.pairInt(xx, zz)));
                        }
                    }
                    map.put(xz7, l);
                }
                worldlimits.put(radius, map);
                return;
            }
        });
        for (final Map.Entry<ChunkStatus, Concurrency> entry : this.chunkStati.entrySet()) {
            final ChunkStatus chunkStatus = entry.getKey();
            radius = chunkStatus.requiredNeighborChunkRadius0();
            final List<Long> coords = chunkCoordsForRadius.get(radius);
            if (this.generateConcurrent && entry.getValue() == Concurrency.RADIUS) {
                final SequentialTasks<ConcurrentTasks<SequentialTasks<Long>>> tasks = this.getChunkStatusTaskRows(coords, radius);
                for (final ConcurrentTasks<SequentialTasks<Long>> para : tasks) {
                    final List<Runnable> scheduled = new ArrayList<Runnable>(tasks.size());
                    for (final SequentialTasks<Long> row : para) {
                        scheduled.add(() -> {
                            row.iterator();
                            final Iterator iterator13;
                            while (iterator13.hasNext()) {
                                final Long xz8 = iterator13.next();
                                chunkStatus.processChunkSave(xz8, worldlimits.get(radius).get(xz8));
                            }
                            return;
                        });
                    }
                    try {
                        final List<Future<?>> futures = new ArrayList<Future<?>>();
                        scheduled.forEach(task -> futures.add(this.executor.submit(task)));
                        for (final Future<?> future : futures) {
                            future.get();
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            else if (this.generateConcurrent && entry.getValue() == Concurrency.FULL) {
                final List<Runnable> scheduled2 = new ArrayList<Runnable>(coords.size());
                for (final long xz2 : coords) {
                    scheduled2.add(() -> chunkStatus.processChunkSave(xz, worldlimits.get(radius).get(xz)));
                }
                try {
                    final List<Future<?>> futures2 = new ArrayList<Future<?>>();
                    final List<Future<?>> futures;
                    scheduled2.forEach(task -> futures.add(this.executor.submit(task)));
                    for (final Future<?> future2 : futures2) {
                        future2.get();
                    }
                }
                catch (final Exception e2) {
                    e2.printStackTrace();
                }
            }
            else {
                for (final long xz3 : coords) {
                    chunkStatus.processChunkSave(xz3, worldlimits.get(radius).get(xz3));
                }
            }
        }
        for (final Long xz4 : chunkCoordsForRadius.get(0)) {
            final ProtoChunk proto = this.protoChunks.get(xz4);
            this.chunks.put(xz4, this.createChunk(proto));
        }
        final ChunkStatus FULL = this.getFullChunkStatus();
        for (final Long xz5 : chunkCoordsForRadius.get(0)) {
            final Chunk chunk2 = this.chunks.get(xz5);
            FULL.processChunkSave(xz5, Arrays.asList(chunk2));
        }
        final List<BlockPopulator> populators = this.getBlockPopulators();
        for (final Long xz6 : chunkCoordsForRadius.get(0)) {
            final int x = MathMan.unpairIntX(xz6);
            final int z = MathMan.unpairIntY(xz6);
            final Random random = getChunkRandom(this.seed, x, z);
            final Chunk c = this.chunks.get(xz6);
            populators.forEach(pop -> this.populate(c, random, pop));
        }
        (this.source = new SingleThreadQueueExtent(BukkitWorld.HAS_MIN_Y ? this.originalBukkitWorld.getMinHeight() : 0, BukkitWorld.HAS_MIN_Y ? this.originalBukkitWorld.getMaxHeight() : 256)).init(this.target, this.initSourceQueueCache(), null);
        return true;
    }
    
    private void copyToWorld() {
        final boolean genbiomes = this.options.shouldRegenBiomes();
        final boolean hasBiome = this.options.hasBiomeType();
        final BiomeType biome = this.options.getBiomeType();
        if (!genbiomes && !hasBiome) {
            this.target.setBlocks(this.region, (Pattern)new PlacementPattern());
        }
        if (hasBiome) {
            this.target.setBlocks(this.region, (Pattern)new WithBiomePlacementPattern(ignored -> biome));
        }
        else if (genbiomes) {
            this.target.setBlocks(this.region, (Pattern)new WithBiomePlacementPattern(vec -> this.source.getBiome(vec)));
        }
    }
    
    private void cleanup0() {
        if (this.executor != null) {
            this.executor.shutdownNow();
        }
        this.cleanup();
    }
    
    protected abstract boolean prepare();
    
    protected abstract boolean initNewWorld() throws Exception;
    
    protected abstract void cleanup();
    
    protected abstract ProtoChunk createProtoChunk(final int x, final int z);
    
    protected abstract Chunk createChunk(final ProtoChunk protoChunk);
    
    protected abstract ChunkStatus getFullChunkStatus();
    
    protected abstract List<BlockPopulator> getBlockPopulators();
    
    protected abstract void populate(final Chunk chunk, final Random random, final BlockPopulator pop);
    
    protected abstract IChunkCache<IChunkGet> initSourceQueueCache();
    
    private List<Long> getChunkCoordsRegen(final Region region, final int border) {
        final BlockVector3 oldMin = region.getMinimumPoint();
        final BlockVector3 newMin = BlockVector3.at((oldMin.getX() >> 4 << 4) - border * 16, oldMin.getY(), (oldMin.getZ() >> 4 << 4) - border * 16);
        final BlockVector3 oldMax = region.getMaximumPoint();
        final BlockVector3 newMax = BlockVector3.at((oldMax.getX() >> 4 << 4) + (border + 1) * 16 - 1, oldMax.getY(), (oldMax.getZ() >> 4 << 4) + (border + 1) * 16 - 1);
        final Region adjustedRegion = new CuboidRegion(newMin, newMax);
        return adjustedRegion.getChunks().stream().sorted(Comparator.comparingInt(BlockVector2::getZ).thenComparingInt(BlockVector2::getX)).map(c -> MathMan.pairInt(c.getX(), c.getZ())).collect((Collector<? super Object, ?, List<Long>>)Collectors.toList());
    }
    
    private SequentialTasks<ConcurrentTasks<SequentialTasks<Long>>> getChunkStatusTaskRows(final List<Long> allcoords, final int requiredNeighborChunkRadius) {
        final int requiredneighbors = Math.max(0, requiredNeighborChunkRadius);
        final int minx = allcoords.isEmpty() ? 0 : MathMan.unpairIntX(allcoords.get(0));
        final int maxx = allcoords.isEmpty() ? 0 : MathMan.unpairIntX(allcoords.get(allcoords.size() - 1));
        final int minz = allcoords.isEmpty() ? 0 : MathMan.unpairIntY(allcoords.get(0));
        final int maxz = allcoords.isEmpty() ? 0 : MathMan.unpairIntY(allcoords.get(allcoords.size() - 1));
        SequentialTasks<ConcurrentTasks<SequentialTasks<Long>>> tasks;
        if (maxz - minz > maxx - minx) {
            final int numlists = Math.min(requiredneighbors * 2 + 1, maxx - minx + 1);
            final Int2ObjectOpenHashMap<SequentialTasks<Long>> byx = new Int2ObjectOpenHashMap<SequentialTasks<Long>>();
            final int expectedListLength = (allcoords.size() + 1) / (maxx - minx);
            for (int i = minx; i <= maxx; ++i) {
                byx.put(i, new SequentialTasks<Long>(expectedListLength));
            }
            for (final Long xz : allcoords) {
                byx.get(MathMan.unpairIntX(xz)).add(xz);
            }
            tasks = new SequentialTasks<ConcurrentTasks<SequentialTasks<Long>>>(numlists);
            for (int offset = 0; offset < numlists; ++offset) {
                final ConcurrentTasks<SequentialTasks<Long>> para = new ConcurrentTasks<SequentialTasks<Long>>((maxz - minz + 1) / numlists + 1);
                for (int j = 0; minx + j * numlists + offset <= maxx; ++j) {
                    para.add(byx.get(minx + j * numlists + offset));
                }
                tasks.add(para);
            }
        }
        else {
            final int numlists = Math.min(requiredneighbors * 2 + 1, maxz - minz + 1);
            final Int2ObjectOpenHashMap<SequentialTasks<Long>> byz = new Int2ObjectOpenHashMap<SequentialTasks<Long>>();
            final int expectedListLength = (allcoords.size() + 1) / (maxz - minz);
            for (int i = minz; i <= maxz; ++i) {
                byz.put(i, new SequentialTasks<Long>(expectedListLength));
            }
            for (final Long xz : allcoords) {
                byz.get(MathMan.unpairIntY(xz)).add(xz);
            }
            tasks = new SequentialTasks<ConcurrentTasks<SequentialTasks<Long>>>(numlists);
            for (int offset = 0; offset < numlists; ++offset) {
                final ConcurrentTasks<SequentialTasks<Long>> para = new ConcurrentTasks<SequentialTasks<Long>>((maxx - minx + 1) / numlists + 1);
                for (int j = 0; minz + j * numlists + offset <= maxz; ++j) {
                    para.add(byz.get(minz + j * numlists + offset));
                }
                tasks.add(para);
            }
        }
        return tasks;
    }
    
    protected BiomeProvider getBiomeProvider() {
        if (this.options.hasBiomeType()) {
            return new SingleBiomeProvider();
        }
        return this.originalBukkitWorld.getBiomeProvider();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
    
    private class PlacementPattern implements Pattern
    {
        @Override
        public BaseBlock applyBlock(final BlockVector3 position) {
            return Regenerator.this.source.getFullBlock(position);
        }
        
        @Override
        public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
            return extent.setBlock(set.getX(), set.getY(), set.getZ(), Regenerator.this.source.getFullBlock(get.getX(), get.getY(), get.getZ()));
        }
    }
    
    private class WithBiomePlacementPattern implements Pattern
    {
        private final Function<BlockVector3, BiomeType> biomeGetter;
        
        private WithBiomePlacementPattern(final Function<BlockVector3, BiomeType> biomeGetter) {
            this.biomeGetter = biomeGetter;
        }
        
        @Override
        public BaseBlock applyBlock(final BlockVector3 position) {
            return Regenerator.this.source.getFullBlock(position);
        }
        
        @Override
        public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
            return extent.setBlock(set.getX(), set.getY(), set.getZ(), Regenerator.this.source.getFullBlock(get.getX(), get.getY(), get.getZ())) && extent.setBiome(set.getX(), set.getY(), set.getZ(), this.biomeGetter.apply(get));
        }
    }
    
    public enum Concurrency
    {
        FULL, 
        RADIUS, 
        NONE;
    }
    
    public abstract static class ChunkStatusWrapper<IChunkAccess>
    {
        public abstract int requiredNeighborChunkRadius();
        
        int requiredNeighborChunkRadius0() {
            return Math.max(0, this.requiredNeighborChunkRadius());
        }
        
        public abstract String name();
        
        public abstract CompletableFuture<?> processChunk(final Long xz, final List<IChunkAccess> accessibleChunks);
        
        void processChunkSave(final Long xz, final List<IChunkAccess> accessibleChunks) {
            try {
                this.processChunk(xz, accessibleChunks).get();
            }
            catch (final Exception e) {
                Regenerator.LOGGER.error("Error while running " + this.name() + " on chunk " + MathMan.unpairIntX(xz) + "/" + MathMan.unpairIntY(xz), (Throwable)e);
            }
        }
    }
    
    public static class SequentialTasks<T> extends Tasks<T>
    {
        public SequentialTasks(final int expectedsize) {
            super(expectedsize);
        }
    }
    
    public static class ConcurrentTasks<T> extends Tasks<T>
    {
        public ConcurrentTasks(final int expectedsize) {
            super(expectedsize);
        }
    }
    
    public static class Tasks<T> implements Iterable<T>
    {
        private final List<T> tasks;
        
        public Tasks(final int expectedsize) {
            this.tasks = new ArrayList<T>(expectedsize);
        }
        
        public void add(final T task) {
            this.tasks.add(task);
        }
        
        public List<T> list() {
            return this.tasks;
        }
        
        public int size() {
            return this.tasks.size();
        }
        
        @Override
        public Iterator<T> iterator() {
            return this.tasks.iterator();
        }
        
        @Override
        public String toString() {
            return this.tasks.toString();
        }
    }
    
    public class SingleBiomeProvider extends BiomeProvider
    {
        private final Biome biome;
        
        public SingleBiomeProvider() {
            this.biome = BukkitAdapter.adapt(Regenerator.this.options.getBiomeType());
        }
        
        public Biome getBiome(final WorldInfo worldInfo, final int x, final int y, final int z) {
            return this.biome;
        }
        
        public List<Biome> getBiomes(final WorldInfo worldInfo) {
            return Collections.singletonList(this.biome);
        }
    }
}
