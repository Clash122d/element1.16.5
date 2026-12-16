// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.tmpstatistics;

import lombok.Generated;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.elementstatsfortop.managers.ConfigManager;

public class GlobalAbilityUsagesStatistics implements TmpStatistics
{
    private final PlayerTmpStatistics where;
    private final ConfigManager configManager;
    private final Map<String, LocalAbilityUsagesStatistics> localAbilityUsagesStatistics;
    private long globalUsagesTime;
    private int globalUsages;
    private long globalUsagesCooldown;
    
    public GlobalAbilityUsagesStatistics(final PlayerTmpStatistics where, final ConfigManager configManager) {
        this.localAbilityUsagesStatistics = new HashMap<String, LocalAbilityUsagesStatistics>();
        this.globalUsagesTime = System.currentTimeMillis();
        this.globalUsages = 0;
        this.globalUsagesCooldown = 0L;
        this.where = where;
        this.configManager = configManager;
    }
    
    @Override
    public boolean canIncrement(final String other) {
        if (System.currentTimeMillis() - this.globalUsagesCooldown < this.configManager.getMaxGlobalAbilityUsageCooldown()) {
            return false;
        }
        ++this.globalUsages;
        if (this.globalUsages >= this.configManager.getMaxGlobalAbilityUsageAmount()) {
            this.globalUsages = 0;
            if (System.currentTimeMillis() - this.globalUsagesTime < this.configManager.getMaxGlobalAbilityUsageTime()) {
                this.globalUsagesCooldown = System.currentTimeMillis();
                this.where.informCooldown("the number of uses of global abilities are exceeded");
            }
            else {
                this.globalUsagesTime = System.currentTimeMillis();
            }
        }
        final LocalAbilityUsagesStatistics localAbility = this.localAbilityUsagesStatistics.computeIfAbsent(other, data -> new LocalAbilityUsagesStatistics(this.where, this.configManager, other));
        return localAbility.canIncrement();
    }
    
    @Generated
    @Override
    public String toString() {
        return "GlobalAbilityUsagesStatistics(localAbilityUsagesStatistics=" + String.valueOf(this.localAbilityUsagesStatistics) + ", globalUsagesTime=" + this.globalUsagesTime + ", globalUsages=" + this.globalUsages + ", globalUsagesCooldown=" + this.globalUsagesCooldown;
    }
    
    private static class LocalAbilityUsagesStatistics
    {
        private final PlayerTmpStatistics where;
        private final ConfigManager configManager;
        private final String name;
        private long usagesTime;
        private int usages;
        private long usagesCooldown;
        
        public boolean canIncrement() {
            if (System.currentTimeMillis() - this.usagesCooldown < this.configManager.getMaxLocalAbilityUsageCooldown()) {
                return false;
            }
            ++this.usages;
            if (this.usages >= this.configManager.getMaxLocalAbilityUsageAmount()) {
                this.usages = 0;
                if (System.currentTimeMillis() - this.usagesTime < this.configManager.getMaxLocalAbilityUsageTime()) {
                    this.usagesCooldown = System.currentTimeMillis();
                    this.where.informCooldown("the number of uses of " + this.name + " ability is exceeded");
                }
                else {
                    this.usagesTime = System.currentTimeMillis();
                }
            }
            return true;
        }
        
        @Generated
        public LocalAbilityUsagesStatistics(final PlayerTmpStatistics where, final ConfigManager configManager, final String name) {
            this.usagesTime = System.currentTimeMillis();
            this.usages = 0;
            this.usagesCooldown = 0L;
            this.where = where;
            this.configManager = configManager;
            this.name = name;
        }
        
        @Generated
        @Override
        public String toString() {
            return "GlobalAbilityUsagesStatistics.LocalAbilityUsagesStatistics(name=" + this.getName() + ", usagesTime=" + this.usagesTime + ", usages=" + this.usages + ", usagesCooldown=" + this.usagesCooldown;
        }
        
        @Generated
        public String getName() {
            return this.name;
        }
    }
}
