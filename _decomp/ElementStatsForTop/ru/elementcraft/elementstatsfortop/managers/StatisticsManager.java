// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.managers;

import lombok.Generated;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.elementstatsfortop.database.PlayerSection;
import java.util.List;
import ru.elementcraft.elementstatsfortop.PlayerStats;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.elementstatsfortop.tmpstatistics.PlayerTmpStatistics;
import ru.elementcraft.elementstatsfortop.Statistics;
import ru.elementcraft.elementstatsfortop.StatsType;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.elementstatsfortop.database.DatabaseRepository;
import java.util.logging.Logger;

public class StatisticsManager
{
    private final Logger logger;
    private final ConfigManager configManager;
    private final DatabaseRepository databaseRepository;
    private final ConcurrentMap<StatsType, Statistics> stats;
    private final ConcurrentMap<String, PlayerTmpStatistics> playerTmpStatistics;
    
    public void load() {
        try {
            for (final StatsType type : StatsType.values()) {
                final ConcurrentMap<String, PlayerStats> playersStats = new ConcurrentHashMap<String, PlayerStats>();
                for (final PlayerSection playerSection : this.databaseRepository.getAllPlayerStats(type).get()) {
                    playersStats.put(playerSection.getName(), new PlayerStats(playerSection.getName(), playerSection.getValue()));
                }
                this.stats.put(type, new Statistics(type, playersStats));
            }
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public void unload() {
        this.save();
    }
    
    public void save() {
        for (final Statistics statistics : this.stats.values()) {
            for (final PlayerStats playerStats : statistics.getAllPlayerStats()) {
                if (playerStats.isDirty()) {
                    this.databaseRepository.insertOrUpdatePlayerStats(statistics.getType(), playerStats.getName(), playerStats.getValue());
                    playerStats.setDirty(false);
                }
            }
        }
    }
    
    public void reset(final StatsType statsType) {
        final Statistics statistics = this.stats.get(statsType);
        statistics.reset();
        this.databaseRepository.resetStats(statsType);
    }
    
    public void incrementStatistics(final StatsType type, final String player, final String other) {
        final PlayerTmpStatistics playerTmpStatistics = this.playerTmpStatistics.computeIfAbsent(player, data -> new PlayerTmpStatistics(this.configManager, this.logger, player));
        if (!playerTmpStatistics.canIncrement(type, other)) {
            return;
        }
        final PlayerStats playerStats = this.stats.get(type).getOrCreatePlayerStats(player);
        playerStats.incrementValue();
    }
    
    public Statistics getStatistics(final StatsType type) {
        return this.stats.get(type);
    }
    
    public Collection<Statistics> getAllStatistics() {
        return this.stats.values();
    }
    
    @Generated
    public StatisticsManager(final Logger logger, final ConfigManager configManager, final DatabaseRepository databaseRepository) {
        this.stats = new ConcurrentHashMap<StatsType, Statistics>();
        this.playerTmpStatistics = new ConcurrentHashMap<String, PlayerTmpStatistics>();
        this.logger = logger;
        this.configManager = configManager;
        this.databaseRepository = databaseRepository;
    }
}
