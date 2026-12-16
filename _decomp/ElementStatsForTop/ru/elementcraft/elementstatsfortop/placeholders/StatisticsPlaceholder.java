// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.placeholders;

import lombok.Generated;
import ru.elementcraft.elementstatsfortop.StatsType;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.elementstatsfortop.managers.StatisticsManager;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class StatisticsPlaceholder extends PlaceholderExpansion
{
    private final StatisticsManager statisticsManager;
    
    @NotNull
    public String getIdentifier() {
        return "elementstatsfortop";
    }
    
    @NotNull
    public String getAuthor() {
        return "BoomEaro";
    }
    
    @NotNull
    public String getVersion() {
        return "1.0";
    }
    
    public String onRequest(final OfflinePlayer player, final String params) {
        StatsType type;
        try {
            type = StatsType.valueOf(params.toUpperCase());
        }
        catch (final Exception e) {
            return null;
        }
        return String.valueOf(this.statisticsManager.getStatistics(type).getOrCreatePlayerStats(player.getName()).getValue());
    }
    
    @Generated
    public StatisticsPlaceholder(final StatisticsManager statisticsManager) {
        this.statisticsManager = statisticsManager;
    }
}
