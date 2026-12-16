// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.function.Consumer;
import com.froobworld.saml.utils.UnfreezeChunkConsumer;
import com.froobworld.saml.utils.ChunkCoordinates;
import java.util.Collection;
import java.util.ArrayList;
import com.froobworld.saml.utils.CompatibilityUtils;
import com.froobworld.saml.Saml;
import com.froobworld.saml.FrozenChunkCache;
import java.util.List;

public class UnfreezeChunksTask implements Runnable
{
    private List<FrozenChunkCache> frozenChunkCaches;
    private FrozenChunkCache currentCache;
    private int place;
    private int lastCompleted;
    private Saml saml;
    private boolean paper;
    
    public UnfreezeChunksTask(final List<FrozenChunkCache> frozenChunkCaches, final Saml saml) {
        this.frozenChunkCaches = frozenChunkCaches;
        this.saml = saml;
        this.start();
    }
    
    private void start() {
        if (this.saml.getSamlConfig().getBoolean("use-paper-get-chunk-async")) {
            if (CompatibilityUtils.USE_PAPER_GET_CHUNK_ASYNC) {
                this.paper = true;
                final List<FrozenChunkCache> cacheCopy = new ArrayList<FrozenChunkCache>(this.frozenChunkCaches);
                for (final FrozenChunkCache frozenChunkCache : cacheCopy) {
                    final List<ChunkCoordinates> coordsCopy = new ArrayList<ChunkCoordinates>(frozenChunkCache.getFrozenChunkCoordinates());
                    coordsCopy.forEach(c -> c.getWorld().getChunkAtAsync(c.getX(), c.getZ(), false, (Consumer)new UnfreezeChunkConsumer(this.saml, frozenChunkCache)));
                }
            }
            else {
                this.paper = false;
                Saml.logger().warning("You elected to use Paper's async chunk fetcher, but this is not supported on your version.");
                Saml.logger().info("We will use the regular method instead.");
            }
        }
        else {
            this.paper = false;
        }
        if (!this.paper && !this.frozenChunkCaches.isEmpty()) {
            this.currentCache = this.frozenChunkCaches.get(0);
            this.place = 0;
        }
        this.lastCompleted = 0;
        this.run();
    }
    
    @Override
    public void run() {
        if (this.frozenChunkCaches.stream().allMatch(c -> c.getFrozenChunkCoordinates().isEmpty())) {
            Saml.logger().info("We have finished unfreezing the previously frozen mobs.");
            this.frozenChunkCaches.forEach(f -> f.deleteCacheFile());
            return;
        }
        if (!this.paper) {
            if (this.currentCache.getFrozenChunkCoordinates().isEmpty()) {
                ++this.place;
                this.currentCache = this.frozenChunkCaches.get(this.place);
            }
            new UnfreezeChunkConsumer(this.saml, this.currentCache).accept(this.currentCache.getFrozenChunkCoordinates().iterator().next().toChunk());
        }
        final int completed = (int)this.frozenChunkCaches.stream().filter(f -> f.getFrozenChunkCoordinates().isEmpty()).count();
        if (completed > this.lastCompleted) {
            this.lastCompleted = completed;
            Saml.logger().info("We have unfrozen " + completed + " of " + this.frozenChunkCaches.size() + " of the old frozen chunk caches.");
        }
        final long ticksPerCachedChunkUnfreeze = this.saml.getSamlConfig().getLong("ticks-per-cached-chunk-unfreeze");
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.saml, (Runnable)this, (ticksPerCachedChunkUnfreeze <= 0L) ? 40L : ticksPerCachedChunkUnfreeze);
    }
}
