// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.tmpstatistics;

import lombok.Generated;
import java.util.HashMap;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import ru.elementcraft.elementstatsfortop.StatsType;
import java.util.Map;
import java.util.logging.Logger;

public class PlayerTmpStatistics
{
    private final Logger logger;
    private final String name;
    private final Map<StatsType, TmpStatistics> statistics;
    
    public PlayerTmpStatistics(final ConfigManager configManager, final Logger logger, final String name) {
        this.statistics = new HashMap<StatsType, TmpStatistics>();
        this.logger = logger;
        this.name = name;
        for (final StatsType type : StatsType.values()) {
            this.statistics.put(type, type.createTmpStatistics(this, configManager));
        }
    }
    
    public boolean canIncrement(final StatsType type, final String other) {
        return this.statistics.get(type).canIncrement(other);
    }
    
    public void informCooldown(final String message) {
        this.logger.info("Player " + this.name + " got cooldown on statistics: " + message);
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerTmpStatistics(name=" + this.getName() + ", statistics=" + String.valueOf(this.statistics);
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
}
