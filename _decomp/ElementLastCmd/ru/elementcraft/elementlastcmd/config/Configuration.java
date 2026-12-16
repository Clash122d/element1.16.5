// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.config;

import lombok.Generated;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private MariaDBConfiguration mariadb;
    private Map<String, CommandGroupConfig> groups;
    private long maxCommandTime;
    private ExecuteConfig execute;
    
    @Generated
    public Configuration() {
        this.mariadb = new MariaDBConfiguration();
        this.groups = Map.of("test", new CommandGroupConfig(List.of("bc Hello %player%!")));
        this.maxCommandTime = 604800000L;
        this.execute = new ExecuteConfig();
    }
    
    @Generated
    public MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @Generated
    public Map<String, CommandGroupConfig> getGroups() {
        return this.groups;
    }
    
    @Generated
    public long getMaxCommandTime() {
        return this.maxCommandTime;
    }
    
    @Generated
    public ExecuteConfig getExecute() {
        return this.execute;
    }
    
    @Generated
    public void setMariadb(final MariaDBConfiguration mariadb) {
        this.mariadb = mariadb;
    }
    
    @Generated
    public void setGroups(final Map<String, CommandGroupConfig> groups) {
        this.groups = groups;
    }
    
    @Generated
    public void setMaxCommandTime(final long maxCommandTime) {
        this.maxCommandTime = maxCommandTime;
    }
    
    @Generated
    public void setExecute(final ExecuteConfig execute) {
        this.execute = execute;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Configuration)) {
            return false;
        }
        final Configuration other = (Configuration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getMaxCommandTime() != other.getMaxCommandTime()) {
            return false;
        }
        final Object this$mariadb = this.getMariadb();
        final Object other$mariadb = other.getMariadb();
        Label_0079: {
            if (this$mariadb == null) {
                if (other$mariadb == null) {
                    break Label_0079;
                }
            }
            else if (this$mariadb.equals(other$mariadb)) {
                break Label_0079;
            }
            return false;
        }
        final Object this$groups = this.getGroups();
        final Object other$groups = other.getGroups();
        Label_0116: {
            if (this$groups == null) {
                if (other$groups == null) {
                    break Label_0116;
                }
            }
            else if (this$groups.equals(other$groups)) {
                break Label_0116;
            }
            return false;
        }
        final Object this$execute = this.getExecute();
        final Object other$execute = other.getExecute();
        if (this$execute == null) {
            if (other$execute == null) {
                return true;
            }
        }
        else if (this$execute.equals(other$execute)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Configuration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $maxCommandTime = this.getMaxCommandTime();
        result = result * 59 + (int)($maxCommandTime >>> 32 ^ $maxCommandTime);
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $groups = this.getGroups();
        result = result * 59 + (($groups == null) ? 43 : $groups.hashCode());
        final Object $execute = this.getExecute();
        result = result * 59 + (($execute == null) ? 43 : $execute.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(mariadb=" + String.valueOf(this.getMariadb()) + ", groups=" + String.valueOf(this.getGroups()) + ", maxCommandTime=" + this.getMaxCommandTime() + ", execute=" + String.valueOf(this.getExecute());
    }
}
