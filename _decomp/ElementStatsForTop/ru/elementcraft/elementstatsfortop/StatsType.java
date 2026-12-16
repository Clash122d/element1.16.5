// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop;

import ru.elementcraft.elementstatsfortop.tmpstatistics.GlobalAbilityUsagesStatistics;
import ru.elementcraft.elementstatsfortop.tmpstatistics.GlobalKillsStatistics;
import lombok.Generated;
import ru.elementcraft.elementstatsfortop.tmpstatistics.TmpStatistics;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;
import ru.elementcraft.elementstatsfortop.tmpstatistics.PlayerTmpStatistics;

public enum StatsType permits StatsType$1, StatsType$2
{
    KILLS {
        @Override
        public TmpStatistics createTmpStatistics(final PlayerTmpStatistics playerTmpStatistics, final ConfigManager configManager) {
            return new GlobalKillsStatistics(playerTmpStatistics, configManager);
        }
    }, 
    ABILITY_USAGES {
        @Override
        public TmpStatistics createTmpStatistics(final PlayerTmpStatistics playerTmpStatistics, final ConfigManager configManager) {
            return new GlobalAbilityUsagesStatistics(playerTmpStatistics, configManager);
        }
    };
    
    public abstract TmpStatistics createTmpStatistics(final PlayerTmpStatistics playerTmpStatistics, final ConfigManager configManager);
    
    @Generated
    @Override
    public String toString() {
        return "StatsType." + this.name();
    }
}
