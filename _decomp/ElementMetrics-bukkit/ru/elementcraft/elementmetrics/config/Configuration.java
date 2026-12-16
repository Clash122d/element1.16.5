// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.config;

import lombok.Generated;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private MariaDBConfiguration mariadb;
    private StatisticsConfiguration statistics;
    private MessagesConfiguration messages;
    
    @Generated
    public Configuration() {
        this.mariadb = new MariaDBConfiguration();
        this.statistics = new StatisticsConfiguration();
        this.messages = new MessagesConfiguration();
    }
    
    @Generated
    public MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @Generated
    public StatisticsConfiguration getStatistics() {
        return this.statistics;
    }
    
    @Generated
    public MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @Generated
    public void setMariadb(final MariaDBConfiguration mariadb) {
        this.mariadb = mariadb;
    }
    
    @Generated
    public void setStatistics(final StatisticsConfiguration statistics) {
        this.statistics = statistics;
    }
    
    @Generated
    public void setMessages(final MessagesConfiguration messages) {
        this.messages = messages;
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
        final Object this$mariadb = this.getMariadb();
        final Object other$mariadb = other.getMariadb();
        Label_0065: {
            if (this$mariadb == null) {
                if (other$mariadb == null) {
                    break Label_0065;
                }
            }
            else if (this$mariadb.equals(other$mariadb)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$statistics = this.getStatistics();
        final Object other$statistics = other.getStatistics();
        Label_0102: {
            if (this$statistics == null) {
                if (other$statistics == null) {
                    break Label_0102;
                }
            }
            else if (this$statistics.equals(other$statistics)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$messages = this.getMessages();
        final Object other$messages = other.getMessages();
        if (this$messages == null) {
            if (other$messages == null) {
                return true;
            }
        }
        else if (this$messages.equals(other$messages)) {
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
        final Object $mariadb = this.getMariadb();
        result = result * 59 + (($mariadb == null) ? 43 : $mariadb.hashCode());
        final Object $statistics = this.getStatistics();
        result = result * 59 + (($statistics == null) ? 43 : $statistics.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(mariadb=" + String.valueOf(this.getMariadb()) + ", statistics=" + String.valueOf(this.getStatistics()) + ", messages=" + String.valueOf(this.getMessages());
    }
}
