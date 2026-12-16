// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class PromoConfiguration
{
    private boolean enabled;
    private double magicDamage;
    private List<String> commands;
    private int dailyRewardsCount;
    private long duration;
    private ComponentWrapper acceptedMessage;
    
    @Generated
    public boolean isEnabled() {
        return this.enabled;
    }
    
    @Generated
    public double getMagicDamage() {
        return this.magicDamage;
    }
    
    @Generated
    public List<String> getCommands() {
        return this.commands;
    }
    
    @Generated
    public int getDailyRewardsCount() {
        return this.dailyRewardsCount;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public ComponentWrapper getAcceptedMessage() {
        return this.acceptedMessage;
    }
    
    @Generated
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    @Generated
    public void setMagicDamage(final double magicDamage) {
        this.magicDamage = magicDamage;
    }
    
    @Generated
    public void setCommands(final List<String> commands) {
        this.commands = commands;
    }
    
    @Generated
    public void setDailyRewardsCount(final int dailyRewardsCount) {
        this.dailyRewardsCount = dailyRewardsCount;
    }
    
    @Generated
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setAcceptedMessage(final ComponentWrapper acceptedMessage) {
        this.acceptedMessage = acceptedMessage;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PromoConfiguration)) {
            return false;
        }
        final PromoConfiguration other = (PromoConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isEnabled() != other.isEnabled()) {
            return false;
        }
        if (Double.compare(this.getMagicDamage(), other.getMagicDamage()) != 0) {
            return false;
        }
        if (this.getDailyRewardsCount() != other.getDailyRewardsCount()) {
            return false;
        }
        if (this.getDuration() != other.getDuration()) {
            return false;
        }
        final Object this$commands = this.getCommands();
        final Object other$commands = other.getCommands();
        Label_0121: {
            if (this$commands == null) {
                if (other$commands == null) {
                    break Label_0121;
                }
            }
            else if (this$commands.equals(other$commands)) {
                break Label_0121;
            }
            return false;
        }
        final Object this$acceptedMessage = this.getAcceptedMessage();
        final Object other$acceptedMessage = other.getAcceptedMessage();
        if (this$acceptedMessage == null) {
            if (other$acceptedMessage == null) {
                return true;
            }
        }
        else if (this$acceptedMessage.equals(other$acceptedMessage)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PromoConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isEnabled() ? 79 : 97);
        final long $magicDamage = Double.doubleToLongBits(this.getMagicDamage());
        result = result * 59 + (int)($magicDamage >>> 32 ^ $magicDamage);
        result = result * 59 + this.getDailyRewardsCount();
        final long $duration = this.getDuration();
        result = result * 59 + (int)($duration >>> 32 ^ $duration);
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        final Object $acceptedMessage = this.getAcceptedMessage();
        result = result * 59 + (($acceptedMessage == null) ? 43 : $acceptedMessage.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PromoConfiguration(enabled=" + this.isEnabled() + ", magicDamage=" + this.getMagicDamage() + ", commands=" + String.valueOf(this.getCommands()) + ", dailyRewardsCount=" + this.getDailyRewardsCount() + ", duration=" + this.getDuration() + ", acceptedMessage=" + String.valueOf(this.getAcceptedMessage());
    }
    
    @Generated
    public PromoConfiguration() {
    }
    
    @Generated
    public PromoConfiguration(final boolean enabled, final double magicDamage, final List<String> commands, final int dailyRewardsCount, final long duration, final ComponentWrapper acceptedMessage) {
        this.enabled = enabled;
        this.magicDamage = magicDamage;
        this.commands = commands;
        this.dailyRewardsCount = dailyRewardsCount;
        this.duration = duration;
        this.acceptedMessage = acceptedMessage;
    }
}
