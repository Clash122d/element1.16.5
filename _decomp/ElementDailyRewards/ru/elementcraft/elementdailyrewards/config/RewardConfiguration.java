// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.config;

import lombok.Generated;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class RewardConfiguration
{
    private ItemConfiguration locked;
    private ItemConfiguration opened;
    private ItemConfiguration rewarded;
    private Map<Integer, List<String>> commands;
    
    @Generated
    public ItemConfiguration getLocked() {
        return this.locked;
    }
    
    @Generated
    public ItemConfiguration getOpened() {
        return this.opened;
    }
    
    @Generated
    public ItemConfiguration getRewarded() {
        return this.rewarded;
    }
    
    @Generated
    public Map<Integer, List<String>> getCommands() {
        return this.commands;
    }
    
    @Generated
    public void setLocked(final ItemConfiguration locked) {
        this.locked = locked;
    }
    
    @Generated
    public void setOpened(final ItemConfiguration opened) {
        this.opened = opened;
    }
    
    @Generated
    public void setRewarded(final ItemConfiguration rewarded) {
        this.rewarded = rewarded;
    }
    
    @Generated
    public void setCommands(final Map<Integer, List<String>> commands) {
        this.commands = commands;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RewardConfiguration)) {
            return false;
        }
        final RewardConfiguration other = (RewardConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$locked = this.getLocked();
        final Object other$locked = other.getLocked();
        Label_0065: {
            if (this$locked == null) {
                if (other$locked == null) {
                    break Label_0065;
                }
            }
            else if (this$locked.equals(other$locked)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$opened = this.getOpened();
        final Object other$opened = other.getOpened();
        Label_0102: {
            if (this$opened == null) {
                if (other$opened == null) {
                    break Label_0102;
                }
            }
            else if (this$opened.equals(other$opened)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$rewarded = this.getRewarded();
        final Object other$rewarded = other.getRewarded();
        Label_0139: {
            if (this$rewarded == null) {
                if (other$rewarded == null) {
                    break Label_0139;
                }
            }
            else if (this$rewarded.equals(other$rewarded)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$commands = this.getCommands();
        final Object other$commands = other.getCommands();
        if (this$commands == null) {
            if (other$commands == null) {
                return true;
            }
        }
        else if (this$commands.equals(other$commands)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof RewardConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $locked = this.getLocked();
        result = result * 59 + (($locked == null) ? 43 : $locked.hashCode());
        final Object $opened = this.getOpened();
        result = result * 59 + (($opened == null) ? 43 : $opened.hashCode());
        final Object $rewarded = this.getRewarded();
        result = result * 59 + (($rewarded == null) ? 43 : $rewarded.hashCode());
        final Object $commands = this.getCommands();
        result = result * 59 + (($commands == null) ? 43 : $commands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "RewardConfiguration(locked=" + String.valueOf(this.getLocked()) + ", opened=" + String.valueOf(this.getOpened()) + ", rewarded=" + String.valueOf(this.getRewarded()) + ", commands=" + String.valueOf(this.getCommands());
    }
    
    @Generated
    public RewardConfiguration() {
    }
    
    @Generated
    public RewardConfiguration(final ItemConfiguration locked, final ItemConfiguration opened, final ItemConfiguration rewarded, final Map<Integer, List<String>> commands) {
        this.locked = locked;
        this.opened = opened;
        this.rewarded = rewarded;
        this.commands = commands;
    }
}
