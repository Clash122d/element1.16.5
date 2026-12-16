// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MissionConfiguration
{
    private ItemConfiguration iconUnclaimed;
    private ItemConfiguration iconClaimed;
    private ItemConfiguration iconCurrent;
    private MissionCondition conditions;
    private MissionRewards rewards;
    
    @Generated
    public ItemConfiguration getIconUnclaimed() {
        return this.iconUnclaimed;
    }
    
    @Generated
    public ItemConfiguration getIconClaimed() {
        return this.iconClaimed;
    }
    
    @Generated
    public ItemConfiguration getIconCurrent() {
        return this.iconCurrent;
    }
    
    @Generated
    public MissionCondition getConditions() {
        return this.conditions;
    }
    
    @Generated
    public MissionRewards getRewards() {
        return this.rewards;
    }
    
    @Generated
    public void setIconUnclaimed(final ItemConfiguration iconUnclaimed) {
        this.iconUnclaimed = iconUnclaimed;
    }
    
    @Generated
    public void setIconClaimed(final ItemConfiguration iconClaimed) {
        this.iconClaimed = iconClaimed;
    }
    
    @Generated
    public void setIconCurrent(final ItemConfiguration iconCurrent) {
        this.iconCurrent = iconCurrent;
    }
    
    @Generated
    public void setConditions(final MissionCondition conditions) {
        this.conditions = conditions;
    }
    
    @Generated
    public void setRewards(final MissionRewards rewards) {
        this.rewards = rewards;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MissionConfiguration)) {
            return false;
        }
        final MissionConfiguration other = (MissionConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$iconUnclaimed = this.getIconUnclaimed();
        final Object other$iconUnclaimed = other.getIconUnclaimed();
        Label_0065: {
            if (this$iconUnclaimed == null) {
                if (other$iconUnclaimed == null) {
                    break Label_0065;
                }
            }
            else if (this$iconUnclaimed.equals(other$iconUnclaimed)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$iconClaimed = this.getIconClaimed();
        final Object other$iconClaimed = other.getIconClaimed();
        Label_0102: {
            if (this$iconClaimed == null) {
                if (other$iconClaimed == null) {
                    break Label_0102;
                }
            }
            else if (this$iconClaimed.equals(other$iconClaimed)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$iconCurrent = this.getIconCurrent();
        final Object other$iconCurrent = other.getIconCurrent();
        Label_0139: {
            if (this$iconCurrent == null) {
                if (other$iconCurrent == null) {
                    break Label_0139;
                }
            }
            else if (this$iconCurrent.equals(other$iconCurrent)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$conditions = this.getConditions();
        final Object other$conditions = other.getConditions();
        Label_0176: {
            if (this$conditions == null) {
                if (other$conditions == null) {
                    break Label_0176;
                }
            }
            else if (this$conditions.equals(other$conditions)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$rewards = this.getRewards();
        final Object other$rewards = other.getRewards();
        if (this$rewards == null) {
            if (other$rewards == null) {
                return true;
            }
        }
        else if (this$rewards.equals(other$rewards)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MissionConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $iconUnclaimed = this.getIconUnclaimed();
        result = result * 59 + (($iconUnclaimed == null) ? 43 : $iconUnclaimed.hashCode());
        final Object $iconClaimed = this.getIconClaimed();
        result = result * 59 + (($iconClaimed == null) ? 43 : $iconClaimed.hashCode());
        final Object $iconCurrent = this.getIconCurrent();
        result = result * 59 + (($iconCurrent == null) ? 43 : $iconCurrent.hashCode());
        final Object $conditions = this.getConditions();
        result = result * 59 + (($conditions == null) ? 43 : $conditions.hashCode());
        final Object $rewards = this.getRewards();
        result = result * 59 + (($rewards == null) ? 43 : $rewards.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MissionConfiguration(iconUnclaimed=" + String.valueOf(this.getIconUnclaimed()) + ", iconClaimed=" + String.valueOf(this.getIconClaimed()) + ", iconCurrent=" + String.valueOf(this.getIconCurrent()) + ", conditions=" + String.valueOf(this.getConditions()) + ", rewards=" + String.valueOf(this.getRewards());
    }
    
    @Generated
    public MissionConfiguration(final ItemConfiguration iconUnclaimed, final ItemConfiguration iconClaimed, final ItemConfiguration iconCurrent, final MissionCondition conditions, final MissionRewards rewards) {
        this.iconUnclaimed = iconUnclaimed;
        this.iconClaimed = iconClaimed;
        this.iconCurrent = iconCurrent;
        this.conditions = conditions;
        this.rewards = rewards;
    }
    
    @Generated
    public MissionConfiguration() {
    }
}
