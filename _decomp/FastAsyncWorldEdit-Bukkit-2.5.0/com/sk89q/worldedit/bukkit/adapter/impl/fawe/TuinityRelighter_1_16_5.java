// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import java.lang.invoke.MethodType;
import net.minecraft.server.v1_16_R3.LightEngineThreaded;
import java.lang.invoke.MethodHandles;
import net.minecraft.server.v1_16_R3.MCUtil;
import net.minecraft.server.v1_16_R3.ChunkStatus;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.bukkit.Chunk;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.function.IntConsumer;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongIterator;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.ArrayList;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.HashSet;
import net.minecraft.server.v1_16_R3.ChunkCoordIntPair;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongArraySet;
import com.fastasyncworldedit.core.util.MathMan;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.extent.processor.lighting.NMSRelighter;
import com.sk89q.worldedit.bukkit.fastutil.longs.LongSet;
import com.sk89q.worldedit.bukkit.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.Unit;
import net.minecraft.server.v1_16_R3.TicketType;
import java.lang.invoke.MethodHandle;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.extent.processor.lighting.Relighter;

public class TuinityRelighter_1_16_5 implements Relighter
{
    private static final Logger LOGGER;
    private static final MethodHandle RELIGHT;
    private static final int CHUNKS_PER_BATCH = 1024;
    private static final int CHUNKS_PER_BATCH_SQRT_LOG2 = 5;
    private static final TicketType<Unit> FAWE_TICKET;
    private static final int LIGHT_LEVEL;
    private final WorldServer world;
    private final ReentrantLock lock;
    private final Long2ObjectLinkedOpenHashMap<LongSet> regions;
    private final ReentrantLock areaLock;
    private final NMSRelighter delegate;
    
    public TuinityRelighter_1_16_5(final WorldServer world, final IQueueExtent<IQueueChunk> queue) {
        this.lock = new ReentrantLock();
        this.regions = new Long2ObjectLinkedOpenHashMap<LongSet>();
        this.areaLock = new ReentrantLock();
        this.world = world;
        this.delegate = new NMSRelighter(queue);
    }
    
    public static boolean isUsable() {
        return TuinityRelighter_1_16_5.RELIGHT != null;
    }
    
    @Override
    public boolean addChunk(final int cx, final int cz, final byte[] skipReason, final int bitmask) {
        this.areaLock.lock();
        try {
            final long key = MathMan.pairInt(cx >> 5, cz >> 5);
            final LongSet chunks = this.regions.computeIfAbsent(key, k -> new LongArraySet(256));
            chunks.add(ChunkCoordIntPair.pair(cx, cz));
        }
        finally {
            this.areaLock.unlock();
        }
        return true;
    }
    
    @Override
    public void addLightUpdate(final int x, final int y, final int z) {
        this.delegate.addLightUpdate(x, y, z);
    }
    
    @Override
    public void fixLightingSafe(final boolean sky) {
        this.areaLock.lock();
        try {
            if (this.regions.isEmpty()) {
                return;
            }
            final LongSet first = this.regions.removeFirst();
            this.fixLighting(first, () -> this.fixLightingSafe(true));
        }
        finally {
            this.areaLock.unlock();
        }
    }
    
    private void fixLighting(final LongSet chunks, final Runnable andThen) {
        final Set<ChunkCoordIntPair> coords = new HashSet<ChunkCoordIntPair>();
        final LongIterator iterator = chunks.iterator();
        while (iterator.hasNext()) {
            coords.add(new ChunkCoordIntPair(iterator.nextLong()));
        }
        TaskManager.taskManager().task(() -> {
            final List<CompletableFuture<?>> futures = new ArrayList<CompletableFuture<?>>();
            coords.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final ChunkCoordIntPair pos = iterator2.next();
                futures.add(this.world.getWorld().getChunkAtAsync(pos.x, pos.z).thenAccept(c -> this.world.getChunkProvider().addTicketAtLevel((TicketType)TuinityRelighter_1_16_5.FAWE_TICKET, pos, TuinityRelighter_1_16_5.LIGHT_LEVEL, (Object)Unit.INSTANCE)));
            }
            CompletableFuture.allOf((CompletableFuture<?>[])futures.toArray(new CompletableFuture[0])).thenAccept(v -> this.invokeRelight(coords, c -> {}, i -> {
                if (i != coords.size()) {
                    TuinityRelighter_1_16_5.LOGGER.warn("Processed " + i + " chunks instead of " + coords.size());
                }
                TaskManager.taskManager().task(() -> this.postProcessChunks(coords));
                TaskManager.taskManager().async(andThen);
            }));
        });
    }
    
    private void invokeRelight(final Set<ChunkCoordIntPair> coords, final Consumer<ChunkCoordIntPair> chunkCallback, final IntConsumer processCallback) {
        try {
            TuinityRelighter_1_16_5.RELIGHT.invokeExact(this.world.getChunkProvider().getLightEngine(), (Set)coords, (Consumer)chunkCallback, processCallback);
        }
        catch (final Throwable throwable) {
            TuinityRelighter_1_16_5.LOGGER.error("Error occurred on relighting", throwable);
        }
    }
    
    private void postProcessChunks(final Set<ChunkCoordIntPair> coords) {
        final boolean delay = Settings.settings().LIGHTING.DELAY_PACKET_SENDING;
        for (final ChunkCoordIntPair pos : coords) {
            final int x = pos.x;
            final int z = pos.z;
            if (delay) {
                BukkitAdapter_1_16_5.sendChunk(this.world, x, z, false);
            }
            this.world.getChunkProvider().removeTicketAtLevel((TicketType)TuinityRelighter_1_16_5.FAWE_TICKET, pos, TuinityRelighter_1_16_5.LIGHT_LEVEL, (Object)Unit.INSTANCE);
        }
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public void removeLighting() {
        this.delegate.removeLighting();
    }
    
    @Override
    public void fixBlockLighting() {
        this.fixLightingSafe(true);
    }
    
    @Override
    public void fixSkyLighting() {
        this.fixLightingSafe(true);
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public ReentrantLock getLock() {
        return this.lock;
    }
    
    @Override
    public boolean isFinished() {
        return false;
    }
    
    @Override
    public void close() throws Exception {
        this.fixLightingSafe(true);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        FAWE_TICKET = TicketType.a("fawe_ticket", (a, b) -> 0);
        LIGHT_LEVEL = MCUtil.getTicketLevelFor(ChunkStatus.LIGHT);
        MethodHandle tmp = null;
        try {
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            tmp = lookup.findVirtual(LightEngineThreaded.class, "relight", MethodType.methodType(Integer.TYPE, Set.class, Consumer.class, IntConsumer.class));
        }
        catch (final NoSuchMethodException | IllegalAccessException ex) {}
        RELIGHT = tmp;
    }
}
