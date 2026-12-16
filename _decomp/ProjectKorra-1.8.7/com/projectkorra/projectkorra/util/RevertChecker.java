// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.entity.Player;
import java.util.ArrayList;
import org.bukkit.Server;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import java.util.concurrent.Future;
import java.util.HashMap;
import org.bukkit.Chunk;
import java.util.List;
import java.util.concurrent.Callable;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.block.Block;
import java.util.Map;
import org.bukkit.configuration.file.FileConfiguration;

public class RevertChecker implements Runnable
{
    private static final FileConfiguration CONFIG;
    private static final boolean SAFE_REVERT;
    private static final Map<Block, Block> EARTH_REVERT_QUEUE;
    private static final Map<Integer, Integer> AIR_REVERT_QUEUE;
    private final ProjectKorra plugin;
    
    public RevertChecker(final ProjectKorra bending) {
        this.plugin = bending;
    }
    
    public static void revertAirBlocks() {
        final Iterator<Integer> iterator = RevertChecker.AIR_REVERT_QUEUE.keySet().iterator();
        while (iterator.hasNext()) {
            final Integer id = iterator.next();
            EarthAbility.revertAirBlock(id);
            iterator.remove();
        }
    }
    
    public static void revertEarthBlocks() {
        final Iterator<Block> iterator = RevertChecker.EARTH_REVERT_QUEUE.keySet().iterator();
        while (iterator.hasNext()) {
            final Block block = iterator.next();
            EarthAbility.revertBlock(block);
            iterator.remove();
        }
    }
    
    private void addToAirRevertQueue(final int i) {
        if (!RevertChecker.AIR_REVERT_QUEUE.containsKey(i)) {
            RevertChecker.AIR_REVERT_QUEUE.put(i, i);
        }
    }
    
    private void addToRevertQueue(final Block block) {
        if (!RevertChecker.EARTH_REVERT_QUEUE.containsKey(block)) {
            RevertChecker.EARTH_REVERT_QUEUE.put(block, block);
        }
    }
    
    @Override
    public void run() {
        if (!this.plugin.isEnabled()) {
            return;
        }
        final long time = System.currentTimeMillis();
        if (RevertChecker.CONFIG.getBoolean("Properties.Earth.RevertEarthbending")) {
            try {
                final Future<List<Chunk>> returnFuture = this.plugin.getServer().getScheduler().callSyncMethod((Plugin)this.plugin, (Callable)new OccupiedChunks(this.plugin.getServer()));
                final List<Chunk> chunks = returnFuture.get();
                final Map<Block, Information> earth = new HashMap<Block, Information>(EarthAbility.getMovedEarth());
                for (final Block block : earth.keySet()) {
                    if (RevertChecker.EARTH_REVERT_QUEUE.containsKey(block)) {
                        continue;
                    }
                    boolean remove = true;
                    final Information info = earth.get(block);
                    if (time < info.getTime() + RevertChecker.CONFIG.getLong("Properties.Earth.RevertCheckTime") || (chunks.contains(block.getChunk()) && RevertChecker.SAFE_REVERT)) {
                        remove = false;
                    }
                    if (!remove) {
                        continue;
                    }
                    this.addToRevertQueue(block);
                }
                final Map<Integer, Information> air = new HashMap<Integer, Information>(EarthAbility.getTempAirLocations());
                for (final Integer i : air.keySet()) {
                    if (RevertChecker.AIR_REVERT_QUEUE.containsKey(i)) {
                        continue;
                    }
                    boolean remove2 = true;
                    final Information info2 = air.get(i);
                    final Block block2 = info2.getBlock();
                    if (time < info2.getTime() + RevertChecker.CONFIG.getLong("Properties.Earth.RevertCheckTime") || (chunks.contains(block2.getChunk()) && RevertChecker.SAFE_REVERT)) {
                        remove2 = false;
                    }
                    if (!remove2) {
                        continue;
                    }
                    this.addToAirRevertQueue(i);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    static {
        CONFIG = ConfigManager.defaultConfig.get();
        SAFE_REVERT = RevertChecker.CONFIG.getBoolean("Properties.Earth.SafeRevert");
        EARTH_REVERT_QUEUE = new HashMap<Block, Block>();
        AIR_REVERT_QUEUE = new HashMap<Integer, Integer>();
    }
    
    private static class OccupiedChunks implements Callable<List<Chunk>>
    {
        private final Server server;
        
        public OccupiedChunks(final Server server) {
            this.server = server;
        }
        
        @Override
        public List<Chunk> call() {
            final List<Chunk> chunks = new ArrayList<Chunk>();
            for (final Player player : this.server.getOnlinePlayers()) {
                final Chunk chunk = player.getLocation().getChunk();
                if (!chunks.contains(chunk)) {
                    chunks.add(chunk);
                }
            }
            return chunks;
        }
    }
}
