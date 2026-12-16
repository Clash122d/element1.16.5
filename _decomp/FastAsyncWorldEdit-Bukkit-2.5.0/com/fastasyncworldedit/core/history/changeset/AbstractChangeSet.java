// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.changeset;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.google.common.util.concurrent.Futures;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.history.change.BlockChange;
import com.sk89q.worldedit.history.change.EntityRemove;
import com.sk89q.worldedit.history.change.EntityCreate;
import com.sk89q.worldedit.EditSessionBuilder;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import java.util.concurrent.Future;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Set;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.Objects;
import com.fastasyncworldedit.core.FaweCache;
import java.util.UUID;
import com.fastasyncworldedit.core.util.MainUtil;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Map;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.extent.HistoryExtent;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.history.change.Change;
import java.util.Iterator;
import com.fastasyncworldedit.core.Fawe;
import java.io.IOException;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.concurrent.atomic.AtomicInteger;
import com.sk89q.worldedit.world.World;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.sk89q.worldedit.history.changeset.ChangeSet;

public abstract class AbstractChangeSet implements ChangeSet, IBatchProcessor
{
    private static final Logger LOGGER;
    private final World world;
    private final AtomicInteger lastException;
    protected AtomicInteger waitingCombined;
    protected AtomicInteger waitingAsync;
    protected boolean closed;
    
    public AbstractChangeSet(final World world) {
        this.lastException = new AtomicInteger();
        this.waitingCombined = new AtomicInteger(0);
        this.waitingAsync = new AtomicInteger(0);
        this.world = world;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public void closeAsync() {
        if (this.closed) {
            return;
        }
        this.waitingAsync.incrementAndGet();
        TaskManager.taskManager().async(() -> {
            this.waitingAsync.decrementAndGet();
            synchronized (this.waitingAsync) {
                this.waitingAsync.notifyAll();
            }
            try {
                this.close();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        });
    }
    
    @Override
    public void flush() {
        try {
            if (!Fawe.isMainThread()) {
                while (this.waitingAsync.get() > 0) {
                    synchronized (this.waitingAsync) {
                        this.waitingAsync.wait(1000L);
                    }
                }
            }
            while (this.waitingCombined.get() > 0) {
                synchronized (this.waitingCombined) {
                    this.waitingCombined.wait(1000L);
                }
            }
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void close() throws IOException {
        if (!this.closed) {
            this.flush();
            this.closed = true;
        }
    }
    
    public abstract void add(final int x, final int y, final int z, final int combinedFrom, final int combinedTo);
    
    @Override
    public Iterator<Change> backwardIterator() {
        return this.getIterator(false);
    }
    
    @Override
    public Iterator<Change> forwardIterator() {
        return this.getIterator(true);
    }
    
    @Override
    public Extent construct(final Extent child) {
        return new HistoryExtent(child, this);
    }
    
    @Override
    public synchronized IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final int bx = chunk.getX() << 4;
        final int bz = chunk.getZ() << 4;
        final Map<BlockVector3, CompoundTag> tilesFrom = get.getTiles();
        final Map<BlockVector3, CompoundTag> tilesTo = set.getTiles();
        if (!tilesFrom.isEmpty()) {
            for (final Map.Entry<BlockVector3, CompoundTag> entry : tilesFrom.entrySet()) {
                final BlockVector3 pos = entry.getKey();
                final BlockState fromBlock = get.getBlock(pos.getX() & 0xF, pos.getY(), pos.getZ() & 0xF);
                final BlockState toBlock = set.getBlock(pos.getX() & 0xF, pos.getY(), pos.getZ() & 0xF);
                if (fromBlock != toBlock || tilesTo.containsKey(pos)) {
                    this.addTileRemove(MainUtil.setPosition(entry.getValue(), entry.getKey().getX(), entry.getKey().getY(), entry.getKey().getZ()));
                }
            }
        }
        if (!tilesTo.isEmpty()) {
            for (final Map.Entry<BlockVector3, CompoundTag> entry : tilesTo.entrySet()) {
                final BlockVector3 pos = entry.getKey();
                this.addTileCreate(MainUtil.setPosition(entry.getValue(), pos.getX() + bx, pos.getY(), pos.getZ() + bz));
            }
        }
        final Set<UUID> entRemoves = set.getEntityRemoves();
        if (!entRemoves.isEmpty()) {
            for (final UUID uuid : entRemoves) {
                final CompoundTag found = get.getEntity(uuid);
                if (found != null) {
                    this.addEntityRemove(found);
                }
            }
        }
        final Set<CompoundTag> ents = set.getEntities();
        if (!ents.isEmpty()) {
            for (final CompoundTag tag : ents) {
                this.addEntityCreate(tag);
            }
        }
        for (int layer = get.getMinSectionPosition(); layer <= get.getMaxSectionPosition(); ++layer) {
            if (set.hasSection(layer)) {
                final char[] tmp = get.load(layer);
                char[] blocksGet;
                if (tmp == null) {
                    blocksGet = FaweCache.INSTANCE.EMPTY_CHAR_4096;
                }
                else {
                    System.arraycopy(tmp, 0, blocksGet = new char[4096], 0, 4096);
                }
                final char[] blocksSet;
                System.arraycopy(Objects.requireNonNull(set.loadIfPresent(layer)), 0, blocksSet = new char[4096], 0, 4096);
                final int by = layer << 4;
                int y = 0;
                int index = 0;
                while (y < 16) {
                    final int yy = y + by;
                    for (int z = 0; z < 16; ++z) {
                        final int zz = z + bz;
                        for (int x = 0; x < 16; ++x, ++index) {
                            final int xx = bx + x;
                            int from = blocksGet[index];
                            if (from == 0) {
                                from = 1;
                            }
                            final int combinedFrom = from;
                            final int combinedTo = blocksSet[index];
                            if (combinedTo != 0) {
                                this.add(xx, yy, zz, combinedFrom, combinedTo);
                            }
                        }
                    }
                    ++y;
                }
            }
        }
        final BiomeType[][] biomes = set.getBiomes();
        if (biomes != null) {
            for (int layer2 = get.getMinSectionPosition(); layer2 <= get.getMaxSectionPosition(); ++layer2) {
                if (set.hasBiomes(layer2)) {
                    final BiomeType[] biomeSection = biomes[layer2 - set.getMinSectionPosition()];
                    int index2 = 0;
                    final int yy2 = layer2 << 4;
                    for (int y = 0; y < 16; y += 4) {
                        for (int z2 = 0; z2 < 16; z2 += 4) {
                            for (int x2 = 0; x2 < 16; x2 += 4, ++index2) {
                                final BiomeType newBiome = biomeSection[index2];
                                if (newBiome != null) {
                                    final BiomeType oldBiome = get.getBiomeType(x2, yy2 + y, z2);
                                    if (oldBiome != newBiome) {
                                        this.addBiomeChange(bx + x2, yy2 + y, bz + z2, oldBiome, newBiome);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return set;
    }
    
    @Override
    public void postProcess(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        this.addWriteTask(() -> this.processSet(chunk, get, set));
    }
    
    @Override
    public Future<?> postProcessSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        return this.addWriteTask(() -> this.processSet(chunk, get, set));
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.READING_SET_BLOCKS;
    }
    
    public abstract void addTileCreate(final CompoundTag tag);
    
    public abstract void addTileRemove(final CompoundTag tag);
    
    public abstract void addEntityRemove(final CompoundTag tag);
    
    public abstract void addEntityCreate(final CompoundTag tag);
    
    public abstract void addBiomeChange(final int x, final int y, final int z, final BiomeType from, final BiomeType to);
    
    public Iterator<Change> getIterator(final BlockBag blockBag, final int mode, final boolean redo) {
        return this.getIterator(redo);
    }
    
    public abstract Iterator<Change> getIterator(final boolean redo);
    
    public EditSession toEditSession(final Actor actor) {
        return this.toEditSession(actor, null);
    }
    
    public EditSession toEditSession(final Actor actor, final Region[] regions) {
        final EditSessionBuilder builder = WorldEdit.getInstance().newEditSessionBuilder().world(this.getWorld()).actor(actor).fastMode(false).checkMemory(false).changeSet(this).limitUnlimited();
        if (regions != null) {
            builder.allowedRegions(regions);
        }
        else {
            builder.allowedRegionsEverywhere();
        }
        final EditSession editSession = builder.build();
        editSession.setSize(1);
        return editSession;
    }
    
    public void add(final EntityCreate change) {
        final CompoundTag tag = change.state.getNbtData();
        this.addEntityCreate(MainUtil.setEntityInfo(tag, change.getEntity()));
    }
    
    public void add(final EntityRemove change) {
        final CompoundTag tag = change.state.getNbtData();
        this.addEntityRemove(MainUtil.setEntityInfo(tag, change.getEntity()));
    }
    
    @Override
    public void add(final Change change) {
        if (change.getClass() == BlockChange.class) {
            this.add((BlockChange)change);
        }
        else if (change.getClass() == EntityCreate.class) {
            this.add((EntityCreate)change);
        }
        else if (change.getClass() == EntityRemove.class) {
            this.add((EntityRemove)change);
        }
        else {
            AbstractChangeSet.LOGGER.error("Unknown change: {}", (Object)change.getClass());
        }
    }
    
    public void add(final BlockChange change) {
        try {
            final BlockVector3 loc = change.getPosition();
            final BaseBlock from = change.getPrevious();
            final BaseBlock to = change.getCurrent();
            this.add(loc, from, to);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public boolean isEmpty() {
        return this.waitingCombined.get() == 0 && this.waitingAsync.get() == 0 && this.size() == 0;
    }
    
    public void add(final BlockVector3 loc, final BaseBlock from, final BaseBlock to) {
        final int x = loc.getBlockX();
        final int y = loc.getBlockY();
        final int z = loc.getBlockZ();
        this.add(x, y, z, from, to);
    }
    
    public void add(final int x, final int y, final int z, final BaseBlock from, final BaseBlock to) {
        try {
            if (from.hasNbtData()) {
                final CompoundTag nbt = from.getNbtData();
                assert nbt != null;
                this.addTileRemove(MainUtil.setPosition(nbt, x, y, z));
            }
            if (to.hasNbtData()) {
                final CompoundTag nbt = to.getNbtData();
                assert nbt != null;
                this.addTileCreate(MainUtil.setPosition(nbt, x, y, z));
            }
            final int combinedFrom = from.getOrdinal();
            final int combinedTo = to.getOrdinal();
            this.add(x, y, z, combinedFrom, combinedTo);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void add(final int x, final int y, final int z, final int combinedFrom, final BaseBlock to) {
        try {
            if (to.hasNbtData()) {
                final CompoundTag nbt = to.getNbtData();
                assert nbt != null;
                this.addTileCreate(MainUtil.setPosition(nbt, x, y, z));
            }
            final int combinedTo = to.getInternalId();
            this.add(x, y, z, combinedFrom, combinedTo);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public Future<?> addWriteTask(final Runnable writeTask) {
        return this.addWriteTask(writeTask, Fawe.isMainThread());
    }
    
    public Future<?> addWriteTask(final Runnable writeTask, final boolean completeNow) {
        this.waitingCombined.incrementAndGet();
        final Runnable wrappedTask = () -> {
            try {
                writeTask.run();
                if (this.waitingCombined.decrementAndGet() <= 0) {
                    synchronized (this.waitingAsync) {
                        this.waitingAsync.notifyAll();
                    }
                    synchronized (this.waitingCombined) {
                        this.waitingCombined.notifyAll();
                    }
                }
            }
            catch (final Throwable t) {
                if (completeNow) {
                    throw t;
                }
                else {
                    final int hash = t.getMessage().hashCode();
                    if (this.lastException.getAndSet(hash) != hash) {
                        t.printStackTrace();
                    }
                    if (this.waitingCombined.decrementAndGet() <= 0) {
                        synchronized (this.waitingAsync) {
                            this.waitingAsync.notifyAll();
                        }
                        synchronized (this.waitingCombined) {
                            this.waitingCombined.notifyAll();
                        }
                    }
                }
            }
            finally {
                if (this.waitingCombined.decrementAndGet() <= 0) {
                    synchronized (this.waitingAsync) {
                        this.waitingAsync.notifyAll();
                    }
                    synchronized (this.waitingCombined) {
                        this.waitingCombined.notifyAll();
                    }
                }
            }
            return;
        };
        if (completeNow) {
            wrappedTask.run();
            return (Future<?>)Futures.immediateCancelledFuture();
        }
        return Fawe.instance().getQueueHandler().submit(wrappedTask);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
