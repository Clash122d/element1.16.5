// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop;

import lombok.Generated;
import java.util.Collection;
import java.util.concurrent.ConcurrentMap;

public class Statistics
{
    private final StatsType type;
    private final ConcurrentMap<String, PlayerStats> players;
    
    public PlayerStats getOrCreatePlayerStats(final String name) {
        return this.players.computeIfAbsent(name, name1 -> new PlayerStats(name1, 0));
    }
    
    public Collection<PlayerStats> getAllPlayerStats() {
        return this.players.values();
    }
    
    public void reset() {
        this.players.clear();
    }
    
    @Generated
    public Statistics(final StatsType type, final ConcurrentMap<String, PlayerStats> players) {
        this.type = type;
        this.players = players;
    }
    
    @Generated
    public StatsType getType() {
        return this.type;
    }
}
