// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.preloader;

import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import com.fastasyncworldedit.core.util.FaweTimer;
import java.util.Map;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.IncompleteRegionException;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.WorldEdit;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.concurrent.atomic.AtomicBoolean;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.util.collection.MutablePair;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class AsyncPreloader implements Preloader, Runnable
{
    private final ConcurrentHashMap<UUID, MutablePair<World, Set<BlockVector2>>> update;
    private final AtomicBoolean cancelled;
    
    public AsyncPreloader() {
        this.cancelled = new AtomicBoolean(false);
        this.update = new ConcurrentHashMap<UUID, MutablePair<World, Set<BlockVector2>>>();
        TaskManager.taskManager().laterAsync(this, 1);
    }
    
    @Override
    public void cancel() {
        this.cancelled.set(true);
        synchronized (this.update) {
            this.update.clear();
        }
    }
    
    @Override
    public void cancel(@Nonnull final Actor actor) {
        this.cancelAndGet(actor);
    }
    
    private MutablePair<World, Set<BlockVector2>> cancelAndGet(@Nonnull final Actor actor) {
        final MutablePair<World, Set<BlockVector2>> existing = this.update.get(actor.getUniqueId());
        if (existing != null) {
            existing.setValue(null);
        }
        return existing;
    }
    
    @Override
    public void update(@Nonnull final Actor actor, @Nonnull final World world) {
        final LocalSession session = WorldEdit.getInstance().getSessionManager().getIfPresent(actor);
        if (session == null) {
            return;
        }
        MutablePair<World, Set<BlockVector2>> existing = this.cancelAndGet(actor);
        try {
            final Region region = session.getSelection(world);
            if (region == null) {
                return;
            }
            if (existing == null) {
                this.update.put(actor.getUniqueId(), existing = new MutablePair<World, Set<BlockVector2>>());
            }
            synchronized (existing) {
                existing.setKey(world);
                existing.setValue((Set<BlockVector2>)ImmutableSet.copyOf(Iterables.limit((Iterable)region.getChunks(), Settings.settings().QUEUE.PRELOAD_CHUNK_COUNT)));
            }
            synchronized (this.update) {
                this.update.notify();
            }
        }
        catch (final IncompleteRegionException ex) {}
    }
    
    @Override
    public void run() {
        final FaweTimer timer = Fawe.instance().getTimer();
        if (this.cancelled.get()) {
            return;
        }
        if (this.update.isEmpty()) {
            TaskManager.taskManager().laterAsync(this, 1);
            return;
        }
        final Iterator<Map.Entry<UUID, MutablePair<World, Set<BlockVector2>>>> plrIter = this.update.entrySet().iterator();
        while (timer.getTPS() > 18.0 && plrIter.hasNext()) {
            if (this.cancelled.get()) {
                return;
            }
            final Map.Entry<UUID, MutablePair<World, Set<BlockVector2>>> entry = plrIter.next();
            final MutablePair<World, Set<BlockVector2>> pair = entry.getValue();
            final World world = pair.getKey();
            final Set<BlockVector2> chunks = pair.getValue();
            if (chunks != null) {
                final Iterator<BlockVector2> chunksIter = chunks.iterator();
                while (chunksIter.hasNext() && pair.getValue() == chunks) {
                    final BlockVector2 chunk = chunksIter.next();
                    this.queueLoad(world, chunk);
                }
            }
            plrIter.remove();
        }
        if (this.cancelled.get()) {
            return;
        }
        TaskManager.taskManager().laterAsync(this, 20);
    }
    
    private void queueLoad(final World world, final BlockVector2 chunk) {
        world.checkLoadedChunk(BlockVector3.at(chunk.getX() << 4, 0, chunk.getZ() << 4));
    }
}
