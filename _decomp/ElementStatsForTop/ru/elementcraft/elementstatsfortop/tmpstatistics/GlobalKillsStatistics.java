// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.tmpstatistics;

import java.util.HashMap;
import lombok.Generated;
import java.util.Map;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;

public class GlobalKillsStatistics implements TmpStatistics
{
    private final PlayerTmpStatistics where;
    private final ConfigManager configManager;
    private final Map<String, LocalPlayerKillsStatistics> localPlayerKillsStatistics;
    private long globalKillTime;
    private int globalKills;
    
    @Override
    public boolean canIncrement(final String victim) {
        if (System.currentTimeMillis() - this.globalKillTime < this.configManager.getMaxGlobalKillTime()) {
            return false;
        }
        ++this.globalKills;
        if (this.globalKills >= this.configManager.getMaxGlobalKillAmount()) {
            this.globalKills = 0;
            this.globalKillTime = System.currentTimeMillis();
            this.where.informCooldown("the number of global kills are exceeded");
        }
        final LocalPlayerKillsStatistics localPlayerKills = this.localPlayerKillsStatistics.computeIfAbsent(victim, uuid -> new LocalPlayerKillsStatistics(this.where, uuid, this.configManager));
        return localPlayerKills.canIncrement();
    }
    
    @Generated
    @Override
    public String toString() {
        return "GlobalKillsStatistics(localPlayerKillsStatistics=" + String.valueOf(this.localPlayerKillsStatistics) + ", globalKillTime=" + this.globalKillTime + ", globalKills=" + this.globalKills;
    }
    
    @Generated
    public GlobalKillsStatistics(final PlayerTmpStatistics where, final ConfigManager configManager) {
        this.localPlayerKillsStatistics = new HashMap<String, LocalPlayerKillsStatistics>();
        this.globalKillTime = 0L;
        this.globalKills = 0;
        this.where = where;
        this.configManager = configManager;
    }
    
    private static class LocalPlayerKillsStatistics
    {
        private final PlayerTmpStatistics where;
        private final String name;
        private final ConfigManager configManager;
        private long globalKillTime;
        private int globalKills;
        
        public boolean canIncrement() {
            if (System.currentTimeMillis() - this.globalKillTime < this.configManager.getMaxLocalKillTime()) {
                return false;
            }
            ++this.globalKills;
            if (this.globalKills >= this.configManager.getMaxLocalKillAmount()) {
                this.globalKills = 0;
                this.globalKillTime = System.currentTimeMillis();
                this.where.informCooldown("the number of " + this.name + "'s kills are exceeded");
            }
            return true;
        }
        
        @Generated
        @Override
        public String toString() {
            return "GlobalKillsStatistics.LocalPlayerKillsStatistics(name=" + this.getName() + ", globalKillTime=" + this.globalKillTime + ", globalKills=" + this.globalKills;
        }
        
        @Generated
        public LocalPlayerKillsStatistics(final PlayerTmpStatistics where, final String name, final ConfigManager configManager) {
            this.globalKillTime = 0L;
            this.globalKills = 0;
            this.where = where;
            this.name = name;
            this.configManager = configManager;
        }
        
        @Generated
        public String getName() {
            return this.name;
        }
    }
}
