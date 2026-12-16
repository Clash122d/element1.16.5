// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.config;

import lombok.Generated;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class StatisticsConfiguration
{
    private Map<String, Set<String>> pvpZones;
    private Map<String, Set<String>> spawnZones;
    private String originWorldName;
    private String serverName;
    private String chooseCommand;
    private Set<String> ignoredAbilities;
    private double maxPartyRadius;
    
    @Generated
    public StatisticsConfiguration() {
        this.pvpZones = Map.of("world", Set.of("pvp"));
        this.spawnZones = Map.of("world", Set.of("spawn"));
        this.originWorldName = "world";
        this.serverName = "server1";
        this.chooseCommand = "/choose";
        this.ignoredAbilities = Set.of("HealingWaters", "Tremorsense", "Illumination", "WallRun");
        this.maxPartyRadius = 24.0;
    }
    
    @Generated
    public Map<String, Set<String>> getPvpZones() {
        return this.pvpZones;
    }
    
    @Generated
    public Map<String, Set<String>> getSpawnZones() {
        return this.spawnZones;
    }
    
    @Generated
    public String getOriginWorldName() {
        return this.originWorldName;
    }
    
    @Generated
    public String getServerName() {
        return this.serverName;
    }
    
    @Generated
    public String getChooseCommand() {
        return this.chooseCommand;
    }
    
    @Generated
    public Set<String> getIgnoredAbilities() {
        return this.ignoredAbilities;
    }
    
    @Generated
    public double getMaxPartyRadius() {
        return this.maxPartyRadius;
    }
    
    @Generated
    public void setPvpZones(final Map<String, Set<String>> pvpZones) {
        this.pvpZones = pvpZones;
    }
    
    @Generated
    public void setSpawnZones(final Map<String, Set<String>> spawnZones) {
        this.spawnZones = spawnZones;
    }
    
    @Generated
    public void setOriginWorldName(final String originWorldName) {
        this.originWorldName = originWorldName;
    }
    
    @Generated
    public void setServerName(final String serverName) {
        this.serverName = serverName;
    }
    
    @Generated
    public void setChooseCommand(final String chooseCommand) {
        this.chooseCommand = chooseCommand;
    }
    
    @Generated
    public void setIgnoredAbilities(final Set<String> ignoredAbilities) {
        this.ignoredAbilities = ignoredAbilities;
    }
    
    @Generated
    public void setMaxPartyRadius(final double maxPartyRadius) {
        this.maxPartyRadius = maxPartyRadius;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StatisticsConfiguration)) {
            return false;
        }
        final StatisticsConfiguration other = (StatisticsConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getMaxPartyRadius(), other.getMaxPartyRadius()) != 0) {
            return false;
        }
        final Object this$pvpZones = this.getPvpZones();
        final Object other$pvpZones = other.getPvpZones();
        Label_0081: {
            if (this$pvpZones == null) {
                if (other$pvpZones == null) {
                    break Label_0081;
                }
            }
            else if (this$pvpZones.equals(other$pvpZones)) {
                break Label_0081;
            }
            return false;
        }
        final Object this$spawnZones = this.getSpawnZones();
        final Object other$spawnZones = other.getSpawnZones();
        Label_0118: {
            if (this$spawnZones == null) {
                if (other$spawnZones == null) {
                    break Label_0118;
                }
            }
            else if (this$spawnZones.equals(other$spawnZones)) {
                break Label_0118;
            }
            return false;
        }
        final Object this$originWorldName = this.getOriginWorldName();
        final Object other$originWorldName = other.getOriginWorldName();
        Label_0155: {
            if (this$originWorldName == null) {
                if (other$originWorldName == null) {
                    break Label_0155;
                }
            }
            else if (this$originWorldName.equals(other$originWorldName)) {
                break Label_0155;
            }
            return false;
        }
        final Object this$serverName = this.getServerName();
        final Object other$serverName = other.getServerName();
        Label_0192: {
            if (this$serverName == null) {
                if (other$serverName == null) {
                    break Label_0192;
                }
            }
            else if (this$serverName.equals(other$serverName)) {
                break Label_0192;
            }
            return false;
        }
        final Object this$chooseCommand = this.getChooseCommand();
        final Object other$chooseCommand = other.getChooseCommand();
        Label_0229: {
            if (this$chooseCommand == null) {
                if (other$chooseCommand == null) {
                    break Label_0229;
                }
            }
            else if (this$chooseCommand.equals(other$chooseCommand)) {
                break Label_0229;
            }
            return false;
        }
        final Object this$ignoredAbilities = this.getIgnoredAbilities();
        final Object other$ignoredAbilities = other.getIgnoredAbilities();
        if (this$ignoredAbilities == null) {
            if (other$ignoredAbilities == null) {
                return true;
            }
        }
        else if (this$ignoredAbilities.equals(other$ignoredAbilities)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof StatisticsConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $maxPartyRadius = Double.doubleToLongBits(this.getMaxPartyRadius());
        result = result * 59 + (int)($maxPartyRadius >>> 32 ^ $maxPartyRadius);
        final Object $pvpZones = this.getPvpZones();
        result = result * 59 + (($pvpZones == null) ? 43 : $pvpZones.hashCode());
        final Object $spawnZones = this.getSpawnZones();
        result = result * 59 + (($spawnZones == null) ? 43 : $spawnZones.hashCode());
        final Object $originWorldName = this.getOriginWorldName();
        result = result * 59 + (($originWorldName == null) ? 43 : $originWorldName.hashCode());
        final Object $serverName = this.getServerName();
        result = result * 59 + (($serverName == null) ? 43 : $serverName.hashCode());
        final Object $chooseCommand = this.getChooseCommand();
        result = result * 59 + (($chooseCommand == null) ? 43 : $chooseCommand.hashCode());
        final Object $ignoredAbilities = this.getIgnoredAbilities();
        result = result * 59 + (($ignoredAbilities == null) ? 43 : $ignoredAbilities.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "StatisticsConfiguration(pvpZones=" + String.valueOf(this.getPvpZones()) + ", spawnZones=" + String.valueOf(this.getSpawnZones()) + ", originWorldName=" + this.getOriginWorldName() + ", serverName=" + this.getServerName() + ", chooseCommand=" + this.getChooseCommand() + ", ignoredAbilities=" + String.valueOf(this.getIgnoredAbilities()) + ", maxPartyRadius=" + this.getMaxPartyRadius();
    }
}
