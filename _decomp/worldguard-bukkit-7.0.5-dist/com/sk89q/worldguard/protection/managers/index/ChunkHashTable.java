// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.index;

import java.util.function.Function;
import java.util.Collections;
import com.sk89q.worldguard.protection.util.RegionCollectionConsumer;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import java.util.Arrays;
import com.sk89q.worldguard.protection.managers.RegionDifference;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.function.Predicate;
import java.util.Set;
import com.sk89q.worldguard.protection.managers.RemovalStrategy;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector2;
import com.google.common.util.concurrent.MoreExecutors;
import com.sk89q.worldguard.util.concurrent.EvenMoreExecutors;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldguard.util.collect.LongHashTable;
import com.google.common.util.concurrent.ListeningExecutorService;

public class ChunkHashTable implements ConcurrentRegionIndex
{
    private final String name;
    private ListeningExecutorService executor;
    private LongHashTable<ChunkState> states;
    private final RegionIndex index;
    private final Object lock;
    @Nullable
    private ChunkState lastState;
    
    public ChunkHashTable(final RegionIndex index, final String name) {
        this.executor = this.createExecutor();
        this.states = new LongHashTable<ChunkState>();
        this.lock = new Object();
        Preconditions.checkNotNull((Object)index);
        this.index = index;
        this.name = name;
    }
    
    private ListeningExecutorService createExecutor() {
        return MoreExecutors.listeningDecorator(EvenMoreExecutors.newBoundedCachedThreadPool(0, 4, Integer.MAX_VALUE, "WorldGuard Region Chunk Table - " + this.name));
    }
    
    @Nullable
    private ChunkState get(final BlockVector2 position, final boolean create) {
        ChunkState state;
        synchronized (this.lock) {
            state = this.states.get(position.getBlockX(), position.getBlockZ());
            if (state == null && create) {
                state = new ChunkState(position);
                this.states.put(position.getBlockX(), position.getBlockZ(), state);
                this.executor.submit((Runnable)new EnumerateRegions(position));
            }
        }
        return state;
    }
    
    private ChunkState getOrCreate(final BlockVector2 position) {
        return this.get(position, true);
    }
    
    private void rebuild() {
        synchronized (this.lock) {
            final ListeningExecutorService previousExecutor = this.executor;
            final LongHashTable<ChunkState> previousStates = this.states;
            previousExecutor.shutdownNow();
            this.states = new LongHashTable<ChunkState>();
            this.executor = this.createExecutor();
            final List<BlockVector2> positions = new ArrayList<BlockVector2>();
            for (final ChunkState state : previousStates.values()) {
                final BlockVector2 position = state.getPosition();
                positions.add(position);
                this.states.put(position.getBlockX(), position.getBlockZ(), new ChunkState(position));
            }
            if (!positions.isEmpty()) {
                this.executor.submit((Runnable)new EnumerateRegions((List)positions));
            }
            this.lastState = null;
        }
    }
    
    public boolean awaitCompletion(final long timeout, final TimeUnit unit) throws InterruptedException {
        final ListeningExecutorService previousExecutor;
        synchronized (this.lock) {
            previousExecutor = this.executor;
            this.executor = this.createExecutor();
        }
        previousExecutor.shutdown();
        return previousExecutor.awaitTermination(timeout, unit);
    }
    
    @Override
    public void bias(final BlockVector2 chunkPosition) {
        Preconditions.checkNotNull((Object)chunkPosition);
        this.getOrCreate(chunkPosition);
    }
    
    @Override
    public void biasAll(final Collection<BlockVector2> chunkPositions) {
        synchronized (this.lock) {
            for (final BlockVector2 position : chunkPositions) {
                this.bias(position);
            }
        }
    }
    
    @Override
    public void forget(final BlockVector2 chunkPosition) {
        Preconditions.checkNotNull((Object)chunkPosition);
        synchronized (this.lock) {
            this.states.remove(chunkPosition.getBlockX(), chunkPosition.getBlockZ());
            final ChunkState state = this.lastState;
            if (state != null && state.getPosition().getBlockX() == chunkPosition.getBlockX() && state.getPosition().getBlockZ() == chunkPosition.getBlockZ()) {
                this.lastState = null;
            }
        }
    }
    
    @Override
    public void forgetAll() {
        synchronized (this.lock) {
            this.executor.shutdownNow();
            this.states = new LongHashTable<ChunkState>();
            this.executor = this.createExecutor();
            this.lastState = null;
        }
    }
    
    @Override
    public void add(final ProtectedRegion region) {
        this.index.add(region);
        this.rebuild();
    }
    
    @Override
    public void addAll(final Collection<ProtectedRegion> regions) {
        this.index.addAll(regions);
        this.rebuild();
    }
    
    @Override
    public Set<ProtectedRegion> remove(final String id, final RemovalStrategy strategy) {
        final Set<ProtectedRegion> removed = this.index.remove(id, strategy);
        this.rebuild();
        return removed;
    }
    
    @Override
    public boolean contains(final String id) {
        return this.index.contains(id);
    }
    
    @Nullable
    @Override
    public ProtectedRegion get(final String id) {
        return this.index.get(id);
    }
    
    @Override
    public void apply(final Predicate<ProtectedRegion> consumer) {
        this.index.apply(consumer);
    }
    
    @Override
    public void applyContaining(final BlockVector3 position, final Predicate<ProtectedRegion> consumer) {
        Preconditions.checkNotNull((Object)position);
        Preconditions.checkNotNull((Object)consumer);
        ChunkState state = this.lastState;
        final int chunkX = position.getBlockX() >> 4;
        final int chunkZ = position.getBlockZ() >> 4;
        if (state == null || state.getPosition().getBlockX() != chunkX || state.getPosition().getBlockZ() != chunkZ) {
            state = this.get(BlockVector2.at(chunkX, chunkZ), false);
        }
        if (state != null && state.isLoaded()) {
            for (final ProtectedRegion region : state.getRegions()) {
                if (region.contains(position)) {
                    consumer.test(region);
                }
            }
        }
        else {
            this.index.applyContaining(position, consumer);
        }
    }
    
    @Override
    public void applyIntersecting(final ProtectedRegion region, final Predicate<ProtectedRegion> consumer) {
        this.index.applyIntersecting(region, consumer);
    }
    
    @Override
    public int size() {
        return this.index.size();
    }
    
    @Override
    public RegionDifference getAndClearDifference() {
        return this.index.getAndClearDifference();
    }
    
    @Override
    public void setDirty(final RegionDifference difference) {
        this.index.setDirty(difference);
    }
    
    @Override
    public Collection<ProtectedRegion> values() {
        return this.index.values();
    }
    
    @Override
    public boolean isDirty() {
        return this.index.isDirty();
    }
    
    @Override
    public void setDirty(final boolean dirty) {
        this.index.setDirty(dirty);
    }
    
    private class EnumerateRegions implements Runnable
    {
        private final List<BlockVector2> positions;
        
        private EnumerateRegions(final ChunkHashTable chunkHashTable, final BlockVector2 position) {
            this(Arrays.asList((BlockVector2)Preconditions.checkNotNull((Object)position)));
        }
        
        private EnumerateRegions(final List<BlockVector2> positions) {
            Preconditions.checkNotNull((Object)positions);
            Preconditions.checkArgument(!positions.isEmpty(), (Object)"List of positions can't be empty");
            this.positions = positions;
        }
        
        @Override
        public void run() {
            for (final BlockVector2 position : this.positions) {
                final ChunkState state = ChunkHashTable.this.get(position, false);
                if (state != null) {
                    final List<ProtectedRegion> regions = new ArrayList<ProtectedRegion>();
                    final ProtectedRegion chunkRegion = new ProtectedCuboidRegion("_", position.multiply(16).toBlockVector3(0), position.add(1, 1).multiply(16).toBlockVector3(Integer.MAX_VALUE));
                    ChunkHashTable.this.index.applyIntersecting(chunkRegion, (Predicate<ProtectedRegion>)new RegionCollectionConsumer(regions, false));
                    Collections.sort(regions);
                    state.setRegions(Collections.unmodifiableList((List<? extends ProtectedRegion>)regions));
                    if (Thread.currentThread().isInterrupted()) {
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    private class ChunkState
    {
        private final BlockVector2 position;
        private boolean loaded;
        private List<ProtectedRegion> regions;
        
        private ChunkState(final BlockVector2 position) {
            this.loaded = false;
            this.regions = Collections.emptyList();
            this.position = position;
        }
        
        public BlockVector2 getPosition() {
            return this.position;
        }
        
        public List<ProtectedRegion> getRegions() {
            return this.regions;
        }
        
        public void setRegions(final List<ProtectedRegion> regions) {
            this.regions = regions;
            this.loaded = true;
        }
        
        public boolean isLoaded() {
            return this.loaded;
        }
    }
    
    public static class Factory implements Function<String, ChunkHashTable>
    {
        private final Function<String, ? extends ConcurrentRegionIndex> supplier;
        
        public Factory(final Function<String, ? extends ConcurrentRegionIndex> supplier) {
            Preconditions.checkNotNull((Object)supplier);
            this.supplier = supplier;
        }
        
        @Override
        public ChunkHashTable apply(final String name) {
            return new ChunkHashTable((RegionIndex)this.supplier.apply(name), name);
        }
    }
}
