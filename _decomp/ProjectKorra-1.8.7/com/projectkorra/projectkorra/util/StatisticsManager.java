// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;

@Deprecated
public class StatisticsManager implements Runnable
{
    private final ConcurrentMap<UUID, Map<Integer, Long>> STATISTICS;
    private final ConcurrentMap<UUID, Map<Integer, Long>> DELTA;
    private final ConcurrentMap<String, Integer> KEYS_BY_NAME;
    private final ConcurrentMap<Integer, String> KEYS_BY_ID;
    private final Set<UUID> STORAGE;
    
    public StatisticsManager() {
        this.STATISTICS = new ConcurrentHashMap<UUID, Map<Integer, Long>>();
        this.DELTA = new ConcurrentHashMap<UUID, Map<Integer, Long>>();
        this.KEYS_BY_NAME = new ConcurrentHashMap<String, Integer>();
        this.KEYS_BY_ID = new ConcurrentHashMap<Integer, String>();
        this.STORAGE = new HashSet<UUID>();
        if (!ProjectKorra.isStatisticsEnabled()) {
            final int INTERVAL = 5;
            ProjectKorra.plugin.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)ProjectKorra.plugin, (Runnable)this, (long)(20 * INTERVAL), (long)(20 * INTERVAL));
        }
        this.setupStatistics();
    }
    
    public void setupStatistics() {
    }
    
    public void load(final UUID uuid) {
    }
    
    public void save(final UUID uuid, final boolean async) {
    }
    
    public long getStatisticDelta(final UUID uuid, final int statId) {
        if (!this.DELTA.containsKey(uuid)) {
            return 0L;
        }
        if (!this.DELTA.get(uuid).containsKey(statId)) {
            return 0L;
        }
        return (long)this.DELTA.get(uuid).get(statId);
    }
    
    public long getStatisticCurrent(final UUID uuid, final int statId) {
        return 0L;
    }
    
    public void addStatistic(final UUID uuid, final int statId, final long statDelta) {
        if (!this.STATISTICS.containsKey(uuid) || !this.DELTA.containsKey(uuid)) {
            return;
        }
        this.STATISTICS.get(uuid).put(statId, this.getStatisticCurrent(uuid, statId) + statDelta);
        this.DELTA.get(uuid).put(statId, this.getStatisticDelta(uuid, statId) + statDelta);
    }
    
    public Map<Integer, Long> getStatisticsMap(final UUID uuid) {
        return this.STATISTICS.get(uuid);
    }
    
    public void store(final UUID uuid) {
        this.STORAGE.add(uuid);
    }
    
    @Override
    public void run() {
        for (final UUID uuid : this.STORAGE) {
            final Player player = ProjectKorra.plugin.getServer().getPlayer(uuid);
            if (player == null) {
                this.save(uuid, true);
            }
        }
        this.STORAGE.clear();
    }
    
    public Map<String, Integer> getKeysByName() {
        return this.KEYS_BY_NAME;
    }
    
    public Map<Integer, String> getKeysById() {
        return this.KEYS_BY_ID;
    }
}
