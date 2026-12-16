// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.chunk;

import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.fastasyncworldedit.core.extent.processor.EmptyBatchProcessor;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extent.filter.block.ChunkFilterBlock;
import com.fastasyncworldedit.core.queue.Filter;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightMapType;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Set;
import java.util.UUID;
import com.sk89q.jnbt.CompoundTag;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.concurrent.ReentrantWrappedStampedLock;
import com.fastasyncworldedit.core.queue.Pool;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import java.util.concurrent.Future;

public class ChunkHolder<T extends Future<T>> implements IQueueChunk<T>
{
    private static final Pool<ChunkHolder> POOL;
    private final ReentrantWrappedStampedLock calledLock;
    private IChunkGet chunkExisting;
    private IChunkSet chunkSet;
    private IBlockDelegate delegate;
    private IQueueExtent<? extends IChunk> extent;
    private int chunkX;
    private int chunkZ;
    private boolean fastmode;
    private int bitMask;
    private boolean isInit;
    private boolean createCopy;
    private static final IBlockDelegate BOTH;
    private static final IBlockDelegate GET;
    private static final IBlockDelegate SET;
    private static final IBlockDelegate NULL;
    
    public static ChunkHolder newInstance() {
        return ChunkHolder.POOL.poll();
    }
    
    private ChunkHolder() {
        this.calledLock = new ReentrantWrappedStampedLock();
        this.bitMask = -1;
        this.isInit = false;
        this.createCopy = false;
        this.delegate = ChunkHolder.NULL;
    }
    
    public void init(final IBlockDelegate delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public synchronized void recycle() {
        this.delegate = ChunkHolder.NULL;
        if (this.chunkSet != null) {
            this.chunkSet.recycle();
            this.chunkSet = null;
        }
        this.chunkExisting = null;
        this.extent = null;
        ChunkHolder.POOL.offer(this);
    }
    
    public synchronized IBlockDelegate getDelegate() {
        return this.delegate;
    }
    
    private void checkAndWaitOnCalledLock() {
        if (this.calledLock.isLocked()) {
            this.calledLock.lock();
            this.calledLock.unlock();
        }
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tag) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.set(this).setTile(x, y, z, tag);
    }
    
    @Override
    public CompoundTag getTile(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.set(this).getTile(x, y, z);
    }
    
    @Override
    public void setEntity(final CompoundTag tag) {
        this.checkAndWaitOnCalledLock();
        this.delegate.set(this).setEntity(tag);
    }
    
    @Override
    public void removeEntity(final UUID uuid) {
        this.checkAndWaitOnCalledLock();
        this.delegate.set(this).removeEntity(uuid);
    }
    
    @Override
    public Set<UUID> getEntityRemoves() {
        this.checkAndWaitOnCalledLock();
        return this.delegate.set(this).getEntityRemoves();
    }
    
    @Override
    public BiomeType[][] getBiomes() {
        this.checkAndWaitOnCalledLock();
        return this.delegate.set(this).getBiomes();
    }
    
    @Override
    public char[][] getLight() {
        this.checkAndWaitOnCalledLock();
        return this.delegate.set(this).getLight();
    }
    
    @Override
    public char[][] getSkyLight() {
        this.checkAndWaitOnCalledLock();
        return this.delegate.set(this).getSkyLight();
    }
    
    @Override
    public void setBlocks(final int layer, final char[] data) {
        this.checkAndWaitOnCalledLock();
        this.delegate.set(this).setBlocks(layer, data);
    }
    
    @Override
    public char[] load(final int layer) {
        return this.getOrCreateGet().load(layer);
    }
    
    @Nullable
    @Override
    public char[] loadIfPresent(final int layer) {
        if (this.chunkExisting == null) {
            return null;
        }
        return this.chunkExisting.loadIfPresent(layer);
    }
    
    @Override
    public boolean isFastMode() {
        return this.fastmode;
    }
    
    @Override
    public void setFastMode(final boolean fastmode) {
        this.checkAndWaitOnCalledLock();
        this.fastmode = fastmode;
    }
    
    @Override
    public void setBitMask(final int bitMask) {
        this.checkAndWaitOnCalledLock();
        this.bitMask = bitMask;
    }
    
    @Override
    public int getBitMask() {
        return this.bitMask;
    }
    
    @Override
    public boolean hasBiomes(final int layer) {
        this.checkAndWaitOnCalledLock();
        return this.chunkSet != null && this.chunkSet.hasBiomes(layer);
    }
    
    public boolean isInit() {
        return this.isInit;
    }
    
    @Override
    public CompoundTag getEntity(final UUID uuid) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.get((ChunkHolder<Future>)this).getEntity(uuid);
    }
    
    @Override
    public void setCreateCopy(final boolean createCopy) {
        this.checkAndWaitOnCalledLock();
        this.createCopy = createCopy;
    }
    
    @Override
    public boolean isCreateCopy() {
        return this.createCopy;
    }
    
    @Override
    public void setLightingToGet(final char[][] lighting, final int minSectionPosition, final int maxSectionPosition) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setLightingToGet(this, lighting);
    }
    
    @Override
    public void setSkyLightingToGet(final char[][] lighting, final int minSectionPosition, final int maxSectionPosition) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setSkyLightingToGet(this, lighting);
    }
    
    @Override
    public void setHeightmapToGet(final HeightMapType type, final int[] data) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setHeightmapToGet(this, type, data);
    }
    
    @Override
    public int getMaxY() {
        return this.getOrCreateGet().getMaxY();
    }
    
    @Override
    public int getMinY() {
        return this.getOrCreateGet().getMinY();
    }
    
    @Override
    public int getMaxSectionPosition() {
        return this.getOrCreateGet().getMaxSectionPosition();
    }
    
    @Override
    public int getMinSectionPosition() {
        return this.getOrCreateGet().getMinSectionPosition();
    }
    
    public void flushLightToGet() {
        this.checkAndWaitOnCalledLock();
        this.delegate.flushLightToGet(this);
    }
    
    @Override
    public Map<BlockVector3, CompoundTag> getTiles() {
        this.checkAndWaitOnCalledLock();
        return this.delegate.get((ChunkHolder<Future>)this).getTiles();
    }
    
    @Override
    public Set<CompoundTag> getEntities() {
        this.checkAndWaitOnCalledLock();
        return this.delegate.get((ChunkHolder<Future>)this).getEntities();
    }
    
    @Override
    public boolean hasSection(final int layer) {
        this.checkAndWaitOnCalledLock();
        return this.chunkExisting != null && this.chunkExisting.hasSection(layer);
    }
    
    @Override
    public synchronized void filterBlocks(final Filter filter, final ChunkFilterBlock block, @Nullable final Region region, final boolean full) {
        final IChunkGet get = this.getOrCreateGet();
        final IChunkSet set = this.getOrCreateSet();
        set.setFastMode(this.fastmode);
        try {
            block.filter(this, get, set, filter, region, full);
        }
        finally {
            filter.finishChunk(this);
        }
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive) {
        this.chunkExisting.trim(aggressive);
        if (this.chunkSet != null) {
            final boolean result = this.chunkSet.trim(aggressive);
            if (result) {
                this.delegate = ChunkHolder.NULL;
                this.chunkExisting = null;
                this.chunkSet = null;
                return true;
            }
        }
        if (aggressive) {
            this.chunkExisting = null;
            if (this.delegate == ChunkHolder.BOTH) {
                this.delegate = ChunkHolder.SET;
            }
            else if (this.delegate == ChunkHolder.GET) {
                this.delegate = ChunkHolder.NULL;
            }
        }
        return false;
    }
    
    @Override
    public synchronized boolean trim(final boolean aggressive, final int layer) {
        return this.trim(aggressive);
    }
    
    @Override
    public int getSectionCount() {
        return this.getOrCreateGet().getSectionCount();
    }
    
    @Override
    public boolean isEmpty() {
        this.checkAndWaitOnCalledLock();
        return this.chunkSet == null || this.chunkSet.isEmpty();
    }
    
    public final IChunkGet getOrCreateGet() {
        this.checkAndWaitOnCalledLock();
        if (this.chunkExisting == null) {
            (this.chunkExisting = this.newWrappedGet()).trim(false);
        }
        return this.chunkExisting;
    }
    
    public final IChunkSet getOrCreateSet() {
        this.checkAndWaitOnCalledLock();
        if (this.chunkSet == null) {
            this.chunkSet = this.newWrappedSet();
        }
        return this.chunkSet;
    }
    
    private IChunkSet newWrappedSet() {
        return this.extent.getCachedSet(this.chunkX, this.chunkZ);
    }
    
    private synchronized IChunkGet newWrappedGet() {
        return this.extent.getCachedGet(this.chunkX, this.chunkZ);
    }
    
    @Override
    public synchronized <V extends IChunk> void init(final IQueueExtent<V> extent, final int chunkX, final int chunkZ) {
        this.extent = extent;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        if (this.chunkSet != null) {
            this.chunkSet.reset();
            this.delegate = ChunkHolder.SET;
        }
        else {
            this.delegate = ChunkHolder.NULL;
        }
        this.chunkExisting = null;
        this.isInit = true;
    }
    
    @Override
    public synchronized T call() {
        this.calledLock.lock();
        final long stamp = this.calledLock.getStampChecked();
        if (this.chunkSet != null && !this.chunkSet.isEmpty()) {
            this.chunkSet.setBitMask(this.bitMask);
            try {
                return this.call(this.chunkSet, () -> {
                    this.delegate = ChunkHolder.NULL;
                    this.chunkSet = null;
                    this.calledLock.unlock(stamp);
                    return;
                });
            }
            catch (final Throwable t) {
                this.calledLock.unlock();
                throw t;
            }
        }
        return null;
    }
    
    @Override
    public synchronized T call(final IChunkSet set, final Runnable finalize) {
        if (set != null) {
            final IChunkGet get = this.getOrCreateGet();
            final boolean postProcess = !(this.getExtent().getPostProcessor() instanceof EmptyBatchProcessor);
            get.setCreateCopy(postProcess);
            final IChunkSet iChunkSet = this.getExtent().processSet(this, get, set);
            Runnable finalizer;
            if (postProcess) {
                finalizer = (() -> {
                    this.getExtent().postProcess(this, get.getCopy(), iChunkSet);
                    finalize.run();
                    return;
                });
            }
            else {
                finalizer = finalize;
            }
            return get.call(set, finalizer);
        }
        return null;
    }
    
    public IQueueExtent<? extends IChunk> getExtent() {
        return this.extent;
    }
    
    @Override
    public int getX() {
        return this.chunkX;
    }
    
    @Override
    public int getZ() {
        return this.chunkZ;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.setBiome(this, x, y, z, biome);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.setBlock(this, x, y, z, block);
    }
    
    @Override
    public BiomeType getBiomeType(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getBiome(this, x, y, z);
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getBlock(this, x, y, z);
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getFullBlock(this, x, y, z);
    }
    
    @Override
    public void setSkyLight(final int x, final int y, final int z, final int value) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setSkyLight(this, x, y, z, value);
    }
    
    @Override
    public void setHeightMap(final HeightMapType type, final int[] heightMap) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setHeightMap(this, type, heightMap);
    }
    
    @Override
    public void removeSectionLighting(final int layer, final boolean sky) {
        this.checkAndWaitOnCalledLock();
        this.delegate.removeSectionLighting(this, layer, sky);
    }
    
    @Override
    public void setFullBright(final int layer) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setFullBright(this, layer);
    }
    
    @Override
    public void setBlockLight(final int x, final int y, final int z, final int value) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setBlockLight(this, x, y, z, value);
    }
    
    @Override
    public void setLightLayer(final int layer, final char[] toSet) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setLightLayer(this, layer, toSet);
    }
    
    @Override
    public void setSkyLightLayer(final int layer, final char[] toSet) {
        this.checkAndWaitOnCalledLock();
        this.delegate.setSkyLightLayer(this, layer, toSet);
    }
    
    @Override
    public int getSkyLight(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getSkyLight(this, x, y, z);
    }
    
    @Override
    public int getEmittedLight(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getEmittedLight(this, x, y, z);
    }
    
    @Override
    public int getBrightness(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getBrightness(this, x, y, z);
    }
    
    @Override
    public int getOpacity(final int x, final int y, final int z) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getOpacity(this, x, y, z);
    }
    
    @Override
    public int[] getHeightMap(final HeightMapType type) {
        this.checkAndWaitOnCalledLock();
        return this.delegate.getHeightMap(this, type);
    }
    
    static {
        POOL = FaweCache.INSTANCE.registerPool(ChunkHolder.class, ChunkHolder::new, Settings.settings().QUEUE.POOL);
        BOTH = new IBlockDelegate() {
            @Override
            public IChunkGet get(final ChunkHolder chunk) {
                return chunk.chunkExisting;
            }
            
            @Override
            public IChunkSet set(final ChunkHolder chunk) {
                return chunk.chunkSet;
            }
            
            @Override
            public boolean setBiome(final ChunkHolder chunk, final int x, final int y, final int z, final BiomeType biome) {
                return chunk.chunkSet.setBiome(x, y, z, biome);
            }
            
            @Override
            public <B extends BlockStateHolder<B>> boolean setBlock(final ChunkHolder chunk, final int x, final int y, final int z, final B block) {
                return chunk.chunkSet.setBlock(x, y, z, block);
            }
            
            @Override
            public void setSkyLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.chunkSet.setSkyLight(x, y, z, value);
            }
            
            @Override
            public void setBlockLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.chunkSet.setBlockLight(x, y, z, value);
            }
            
            @Override
            public void removeSectionLighting(final ChunkHolder chunk, final int layer, final boolean sky) {
                chunk.chunkSet.removeSectionLighting(layer, sky);
                chunk.chunkExisting.removeSectionLighting(layer, sky);
            }
            
            @Override
            public void setFullBright(final ChunkHolder chunk, final int layer) {
                chunk.chunkSet.setFullBright(layer);
            }
            
            @Override
            public void setLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.chunkSet.setLightLayer(layer, toSet);
            }
            
            @Override
            public void setSkyLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.chunkSet.setSkyLightLayer(layer, toSet);
            }
            
            @Override
            public void setHeightMap(final ChunkHolder chunk, final HeightMapType type, final int[] heightMap) {
                chunk.chunkSet.setHeightMap(type, heightMap);
            }
            
            @Override
            public BiomeType getBiome(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getBiomeType(x, y, z);
            }
            
            @Override
            public BlockState getBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getBlock(x, y, z);
            }
            
            @Override
            public BaseBlock getFullBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getFullBlock(x, y, z);
            }
            
            @Override
            public int getSkyLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                if (chunk.chunkSet.getSkyLight() != null) {
                    int layer = y >> 4;
                    layer -= chunk.chunkSet.getMinSectionPosition();
                    if (layer >= 0 && layer < chunk.chunkSet.getSectionCount() && chunk.chunkSet.getSkyLight()[layer] != null) {
                        final int setLightValue = chunk.chunkSet.getSkyLight()[layer][(y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF)];
                        if (setLightValue < 16) {
                            return setLightValue;
                        }
                    }
                }
                return chunk.chunkExisting.getSkyLight(x, y, z);
            }
            
            @Override
            public int getEmittedLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                if (chunk.chunkSet.getLight() != null) {
                    int layer = y >> 4;
                    layer -= chunk.chunkSet.getMinSectionPosition();
                    if (layer >= 0 && layer < chunk.chunkSet.getSectionCount() && chunk.chunkSet.getLight()[layer] != null) {
                        final int setLightValue = chunk.chunkSet.getLight()[layer][(y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF)];
                        if (setLightValue < 16) {
                            return setLightValue;
                        }
                    }
                }
                return chunk.chunkExisting.getEmittedLight(x, y, z);
            }
            
            @Override
            public int getBrightness(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getBrightness(x, y, z);
            }
            
            @Override
            public int getOpacity(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getOpacity(x, y, z);
            }
            
            @Override
            public int[] getHeightMap(final ChunkHolder chunk, final HeightMapType type) {
                return chunk.chunkExisting.getHeightMap(type);
            }
            
            @Override
            public void flushLightToGet(final ChunkHolder chunk) {
                chunk.chunkExisting.setLightingToGet(chunk.chunkSet.getLight(), chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
                chunk.chunkExisting.setSkyLightingToGet(chunk.chunkSet.getSkyLight(), chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.chunkExisting.setLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setSkyLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.chunkExisting.setSkyLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setHeightmapToGet(final ChunkHolder chunk, final HeightMapType type, final int[] data) {
                chunk.chunkExisting.setHeightmapToGet(type, data);
            }
        };
        GET = new IBlockDelegate() {
            @Override
            public IChunkGet get(final ChunkHolder chunk) {
                return chunk.chunkExisting;
            }
            
            @Override
            public IChunkSet set(final ChunkHolder chunk) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.chunkSet;
            }
            
            @Override
            public boolean setBiome(final ChunkHolder chunk, final int x, final int y, final int z, final BiomeType biome) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.setBiome(x, y, z, biome);
            }
            
            @Override
            public <B extends BlockStateHolder<B>> boolean setBlock(final ChunkHolder chunk, final int x, final int y, final int z, final B block) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.setBlock(x, y, z, block);
            }
            
            @Override
            public void setSkyLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setSkyLight(x, y, z, value);
            }
            
            @Override
            public void setBlockLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setBlockLight(x, y, z, value);
            }
            
            @Override
            public void removeSectionLighting(final ChunkHolder chunk, final int layer, final boolean sky) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.removeSectionLighting(layer, sky);
            }
            
            @Override
            public void setFullBright(final ChunkHolder chunk, final int layer) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setFullBright(layer);
            }
            
            @Override
            public void setLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setLightLayer(layer, toSet);
            }
            
            @Override
            public void setSkyLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setSkyLightLayer(layer, toSet);
            }
            
            @Override
            public void setHeightMap(final ChunkHolder chunk, final HeightMapType type, final int[] heightMap) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setHeightMap(type, heightMap);
            }
            
            @Override
            public BiomeType getBiome(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getBiomeType(x, y, z);
            }
            
            @Override
            public BlockState getBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getBlock(x, y, z);
            }
            
            @Override
            public BaseBlock getFullBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getFullBlock(x, y, z);
            }
            
            @Override
            public int getSkyLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getSkyLight(x, y, z);
            }
            
            @Override
            public int getEmittedLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getEmittedLight(x, y, z);
            }
            
            @Override
            public int getBrightness(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getBrightness(x, y, z);
            }
            
            @Override
            public int getOpacity(final ChunkHolder chunk, final int x, final int y, final int z) {
                return chunk.chunkExisting.getOpacity(x, y, z);
            }
            
            @Override
            public int[] getHeightMap(final ChunkHolder chunk, final HeightMapType type) {
                return chunk.chunkExisting.getHeightMap(type);
            }
            
            @Override
            public void flushLightToGet(final ChunkHolder chunk) {
            }
            
            @Override
            public void setLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.chunkExisting.setLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setSkyLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.chunkExisting.setSkyLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setHeightmapToGet(final ChunkHolder chunk, final HeightMapType type, final int[] data) {
                chunk.chunkExisting.setHeightmapToGet(type, data);
            }
        };
        SET = new IBlockDelegate() {
            @Override
            public IChunkGet get(final ChunkHolder chunk) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.chunkExisting;
            }
            
            @Override
            public IChunkSet set(final ChunkHolder chunk) {
                return chunk.chunkSet;
            }
            
            @Override
            public boolean setBiome(final ChunkHolder chunk, final int x, final int y, final int z, final BiomeType biome) {
                return chunk.chunkSet.setBiome(x, y, z, biome);
            }
            
            @Override
            public <B extends BlockStateHolder<B>> boolean setBlock(final ChunkHolder chunk, final int x, final int y, final int z, final B block) {
                return chunk.chunkSet.setBlock(x, y, z, block);
            }
            
            @Override
            public void setSkyLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.chunkSet.setSkyLight(x, y, z, value);
            }
            
            @Override
            public void setBlockLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.chunkSet.setBlockLight(x, y, z, value);
            }
            
            @Override
            public void removeSectionLighting(final ChunkHolder chunk, final int layer, final boolean sky) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.removeSectionLighting(layer, sky);
            }
            
            @Override
            public void setFullBright(final ChunkHolder chunk, final int layer) {
                chunk.chunkSet.setFullBright(layer);
            }
            
            @Override
            public void setLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.chunkSet.setLightLayer(layer, toSet);
            }
            
            @Override
            public void setSkyLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.chunkSet.setSkyLightLayer(layer, toSet);
            }
            
            @Override
            public void setHeightMap(final ChunkHolder chunk, final HeightMapType type, final int[] heightMap) {
                chunk.chunkSet.setHeightMap(type, heightMap);
            }
            
            @Override
            public BiomeType getBiome(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getBiomeType(x, y, z);
            }
            
            @Override
            public BlockState getBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getBlock(x, y, z);
            }
            
            @Override
            public BaseBlock getFullBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getFullBlock(x, y, z);
            }
            
            @Override
            public int getSkyLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                if (chunk.chunkSet.getSkyLight() != null) {
                    int layer = y >> 4;
                    layer -= chunk.chunkSet.getMinSectionPosition();
                    if (layer >= 0 && layer < chunk.chunkSet.getSectionCount() && chunk.chunkSet.getSkyLight()[layer] != null) {
                        final int setLightValue = chunk.chunkSet.getSkyLight()[layer][(y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF)];
                        if (setLightValue < 16) {
                            return setLightValue;
                        }
                    }
                }
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getSkyLight(x, y, z);
            }
            
            @Override
            public int getEmittedLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                if (chunk.chunkSet.getLight() != null) {
                    int layer = y >> 4;
                    layer -= chunk.chunkSet.getMinSectionPosition();
                    if (layer >= 0 && layer < chunk.chunkSet.getSectionCount() && chunk.chunkSet.getLight()[layer] != null) {
                        final int setLightValue = chunk.chunkSet.getLight()[layer][(y & 0xF) << 8 | (z & 0xF) << 4 | (x & 0xF)];
                        if (setLightValue < 16) {
                            return setLightValue;
                        }
                    }
                }
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getEmittedLight(x, y, z);
            }
            
            @Override
            public int getBrightness(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getBrightness(x, y, z);
            }
            
            @Override
            public int getOpacity(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getOpacity(x, y, z);
            }
            
            @Override
            public int[] getHeightMap(final ChunkHolder chunk, final HeightMapType type) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                return chunk.getHeightMap(type);
            }
            
            @Override
            public void flushLightToGet(final ChunkHolder chunk) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.flushLightToGet();
            }
            
            @Override
            public void setLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setSkyLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setSkyLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setHeightmapToGet(final ChunkHolder chunk, final HeightMapType type, final int[] data) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.setHeightmapToGet(type, data);
            }
        };
        NULL = new IBlockDelegate() {
            @Override
            public IChunkGet get(final ChunkHolder chunk) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.chunkExisting;
            }
            
            @Override
            public IChunkSet set(final ChunkHolder chunk) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                return chunk.chunkSet;
            }
            
            @Override
            public boolean setBiome(final ChunkHolder chunk, final int x, final int y, final int z, final BiomeType biome) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                return chunk.setBiome(x, y, z, biome);
            }
            
            @Override
            public <B extends BlockStateHolder<B>> boolean setBlock(final ChunkHolder chunk, final int x, final int y, final int z, final B block) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                return chunk.setBlock(x, y, z, block);
            }
            
            @Override
            public BiomeType getBiome(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getBiomeType(x, y, z);
            }
            
            @Override
            public BlockState getBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getBlock(x, y, z);
            }
            
            @Override
            public BaseBlock getFullBlock(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getFullBlock(x, y, z);
            }
            
            @Override
            public void setSkyLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                chunk.setSkyLight(x, y, z, value);
            }
            
            @Override
            public void setBlockLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                chunk.setBlockLight(x, y, z, value);
            }
            
            @Override
            public void removeSectionLighting(final ChunkHolder chunk, final int layer, final boolean sky) {
                chunk.getOrCreateGet();
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.BOTH;
                chunk.removeSectionLighting(layer, sky);
            }
            
            @Override
            public void setFullBright(final ChunkHolder chunk, final int layer) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                chunk.setFullBright(layer);
            }
            
            @Override
            public void setLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                chunk.setLightLayer(layer, toSet);
            }
            
            @Override
            public void setSkyLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                chunk.setSkyLightLayer(layer, toSet);
            }
            
            @Override
            public void setHeightMap(final ChunkHolder chunk, final HeightMapType type, final int[] heightMap) {
                chunk.getOrCreateSet();
                chunk.delegate = ChunkHolder.SET;
                chunk.setHeightMap(type, heightMap);
            }
            
            @Override
            public int getSkyLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getSkyLight(x, y, z);
            }
            
            @Override
            public int getEmittedLight(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getEmittedLight(x, y, z);
            }
            
            @Override
            public int getBrightness(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getBrightness(x, y, z);
            }
            
            @Override
            public int getOpacity(final ChunkHolder chunk, final int x, final int y, final int z) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getOpacity(x, y, z);
            }
            
            @Override
            public int[] getHeightMap(final ChunkHolder chunk, final HeightMapType type) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                return chunk.getHeightMap(type);
            }
            
            @Override
            public void flushLightToGet(final ChunkHolder chunk) {
            }
            
            @Override
            public void setLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                chunk.setLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setSkyLightingToGet(final ChunkHolder chunk, final char[][] lighting) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                chunk.setSkyLightingToGet(lighting, chunk.chunkSet.getMinSectionPosition(), chunk.chunkSet.getMaxSectionPosition());
            }
            
            @Override
            public void setHeightmapToGet(final ChunkHolder chunk, final HeightMapType type, final int[] data) {
                chunk.getOrCreateGet();
                chunk.delegate = ChunkHolder.GET;
                chunk.setHeightmapToGet(type, data);
            }
        };
    }
    
    public interface IBlockDelegate
    {
         <C extends Future<C>> IChunkGet get(final ChunkHolder<C> chunk);
        
        IChunkSet set(final ChunkHolder chunk);
        
        boolean setBiome(final ChunkHolder chunk, final int x, final int y, final int z, final BiomeType biome);
        
         <T extends BlockStateHolder<T>> boolean setBlock(final ChunkHolder chunk, final int x, final int y, final int z, final T holder);
        
        BiomeType getBiome(final ChunkHolder chunk, final int x, final int y, final int z);
        
        BlockState getBlock(final ChunkHolder chunk, final int x, final int y, final int z);
        
        BaseBlock getFullBlock(final ChunkHolder chunk, final int x, final int y, final int z);
        
        void setSkyLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value);
        
        void setBlockLight(final ChunkHolder chunk, final int x, final int y, final int z, final int value);
        
        void removeSectionLighting(final ChunkHolder chunk, final int layer, final boolean sky);
        
        void setFullBright(final ChunkHolder chunk, final int layer);
        
        void setLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet);
        
        void setSkyLightLayer(final ChunkHolder chunk, final int layer, final char[] toSet);
        
        void setHeightMap(final ChunkHolder chunk, final HeightMapType type, final int[] heightMap);
        
        int getSkyLight(final ChunkHolder chunk, final int x, final int y, final int z);
        
        int getEmittedLight(final ChunkHolder chunk, final int x, final int y, final int z);
        
        int getBrightness(final ChunkHolder chunk, final int x, final int y, final int z);
        
        int getOpacity(final ChunkHolder chunk, final int x, final int y, final int z);
        
        int[] getHeightMap(final ChunkHolder chunk, final HeightMapType type);
        
        void flushLightToGet(final ChunkHolder chunk);
        
        void setLightingToGet(final ChunkHolder chunk, final char[][] lighting);
        
        void setSkyLightingToGet(final ChunkHolder chunk, final char[][] lighting);
        
        void setHeightmapToGet(final ChunkHolder chunk, final HeightMapType type, final int[] data);
    }
}
