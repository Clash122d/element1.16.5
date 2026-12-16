// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import javax.annotation.Nullable;
import java.util.List;
import com.sk89q.worldguard.config.WorldConfiguration;
import java.util.Collection;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import java.util.ArrayList;
import com.sk89q.worldguard.WorldGuard;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.Chunk;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.math.BlockVector2;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.event.EventHandler;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.protection.regions.RegionContainer;

public class BukkitRegionContainer extends RegionContainer
{
    private static final int CACHE_INVALIDATION_INTERVAL = 2;
    private final WorldGuardPlugin plugin;
    
    public BukkitRegionContainer(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void initialize() {
        super.initialize();
        Bukkit.getPluginManager().registerEvents((Listener)new Listener() {
            @EventHandler
            public void onWorldLoad(final WorldLoadEvent event) {
                BukkitRegionContainer.this.load(BukkitAdapter.adapt(event.getWorld()));
            }
            
            @EventHandler
            public void onWorldUnload(final WorldUnloadEvent event) {
                BukkitRegionContainer.this.unload(BukkitAdapter.adapt(event.getWorld()));
            }
            
            @EventHandler
            public void onChunkLoad(final ChunkLoadEvent event) {
                final RegionManager manager = BukkitRegionContainer.this.get(BukkitAdapter.adapt(event.getWorld()));
                if (manager != null) {
                    final Chunk chunk = event.getChunk();
                    manager.loadChunk(BlockVector2.at(chunk.getX(), chunk.getZ()));
                }
            }
            
            @EventHandler
            public void onChunkUnload(final ChunkUnloadEvent event) {
                final RegionManager manager = BukkitRegionContainer.this.get(BukkitAdapter.adapt(event.getWorld()));
                if (manager != null) {
                    final Chunk chunk = event.getChunk();
                    manager.unloadChunk(BlockVector2.at(chunk.getX(), chunk.getZ()));
                }
            }
        }, (Plugin)this.plugin);
        Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, this.cache::invalidateAll, 2L, 2L);
    }
    
    public void shutdown() {
        this.container.shutdown();
    }
    
    @Nullable
    @Override
    protected RegionManager load(final World world) {
        Preconditions.checkNotNull((Object)world);
        final WorldConfiguration config = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world);
        if (!config.useRegions) {
            return null;
        }
        final RegionManager manager;
        synchronized (this.lock) {
            manager = this.container.load(world.getName());
            if (manager != null) {
                final List<BlockVector2> positions = new ArrayList<BlockVector2>();
                for (final Chunk chunk : ((BukkitWorld)world).getWorld().getLoadedChunks()) {
                    positions.add(BlockVector2.at(chunk.getX(), chunk.getZ()));
                }
                manager.loadChunks(positions);
            }
        }
        return manager;
    }
}
