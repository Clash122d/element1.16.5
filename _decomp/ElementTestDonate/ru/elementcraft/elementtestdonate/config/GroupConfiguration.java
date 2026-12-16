// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.LegacyTitleConfiguration;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class GroupConfiguration
{
    private ComponentWrapper displayName;
    private ItemConfiguration item;
    private ItemConfiguration itemWeight;
    private List<String> antiPermissions;
    private Set<String> blockedCommands;
    private long maxTestTime;
    private ComponentWrapper endTestMessage;
    private LegacyTitleConfiguration endTestTitle;
    
    @Generated
    public ComponentWrapper getDisplayName() {
        return this.displayName;
    }
    
    @Generated
    public ItemConfiguration getItem() {
        return this.item;
    }
    
    @Generated
    public ItemConfiguration getItemWeight() {
        return this.itemWeight;
    }
    
    @Generated
    public List<String> getAntiPermissions() {
        return this.antiPermissions;
    }
    
    @Generated
    public Set<String> getBlockedCommands() {
        return this.blockedCommands;
    }
    
    @Generated
    public long getMaxTestTime() {
        return this.maxTestTime;
    }
    
    @Generated
    public ComponentWrapper getEndTestMessage() {
        return this.endTestMessage;
    }
    
    @Generated
    public LegacyTitleConfiguration getEndTestTitle() {
        return this.endTestTitle;
    }
    
    @Generated
    public void setDisplayName(final ComponentWrapper displayName) {
        this.displayName = displayName;
    }
    
    @Generated
    public void setItem(final ItemConfiguration item) {
        this.item = item;
    }
    
    @Generated
    public void setItemWeight(final ItemConfiguration itemWeight) {
        this.itemWeight = itemWeight;
    }
    
    @Generated
    public void setAntiPermissions(final List<String> antiPermissions) {
        this.antiPermissions = antiPermissions;
    }
    
    @Generated
    public void setBlockedCommands(final Set<String> blockedCommands) {
        this.blockedCommands = blockedCommands;
    }
    
    @Generated
    public void setMaxTestTime(final long maxTestTime) {
        this.maxTestTime = maxTestTime;
    }
    
    @Generated
    public void setEndTestMessage(final ComponentWrapper endTestMessage) {
        this.endTestMessage = endTestMessage;
    }
    
    @Generated
    public void setEndTestTitle(final LegacyTitleConfiguration endTestTitle) {
        this.endTestTitle = endTestTitle;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GroupConfiguration)) {
            return false;
        }
        final GroupConfiguration other = (GroupConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getMaxTestTime() != other.getMaxTestTime()) {
            return false;
        }
        final Object this$displayName = this.getDisplayName();
        final Object other$displayName = other.getDisplayName();
        Label_0079: {
            if (this$displayName == null) {
                if (other$displayName == null) {
                    break Label_0079;
                }
            }
            else if (this$displayName.equals(other$displayName)) {
                break Label_0079;
            }
            return false;
        }
        final Object this$item = this.getItem();
        final Object other$item = other.getItem();
        Label_0116: {
            if (this$item == null) {
                if (other$item == null) {
                    break Label_0116;
                }
            }
            else if (this$item.equals(other$item)) {
                break Label_0116;
            }
            return false;
        }
        final Object this$itemWeight = this.getItemWeight();
        final Object other$itemWeight = other.getItemWeight();
        Label_0153: {
            if (this$itemWeight == null) {
                if (other$itemWeight == null) {
                    break Label_0153;
                }
            }
            else if (this$itemWeight.equals(other$itemWeight)) {
                break Label_0153;
            }
            return false;
        }
        final Object this$antiPermissions = this.getAntiPermissions();
        final Object other$antiPermissions = other.getAntiPermissions();
        Label_0190: {
            if (this$antiPermissions == null) {
                if (other$antiPermissions == null) {
                    break Label_0190;
                }
            }
            else if (this$antiPermissions.equals(other$antiPermissions)) {
                break Label_0190;
            }
            return false;
        }
        final Object this$blockedCommands = this.getBlockedCommands();
        final Object other$blockedCommands = other.getBlockedCommands();
        Label_0227: {
            if (this$blockedCommands == null) {
                if (other$blockedCommands == null) {
                    break Label_0227;
                }
            }
            else if (this$blockedCommands.equals(other$blockedCommands)) {
                break Label_0227;
            }
            return false;
        }
        final Object this$endTestMessage = this.getEndTestMessage();
        final Object other$endTestMessage = other.getEndTestMessage();
        Label_0264: {
            if (this$endTestMessage == null) {
                if (other$endTestMessage == null) {
                    break Label_0264;
                }
            }
            else if (this$endTestMessage.equals(other$endTestMessage)) {
                break Label_0264;
            }
            return false;
        }
        final Object this$endTestTitle = this.getEndTestTitle();
        final Object other$endTestTitle = other.getEndTestTitle();
        if (this$endTestTitle == null) {
            if (other$endTestTitle == null) {
                return true;
            }
        }
        else if (this$endTestTitle.equals(other$endTestTitle)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof GroupConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $maxTestTime = this.getMaxTestTime();
        result = result * 59 + (int)($maxTestTime >>> 32 ^ $maxTestTime);
        final Object $displayName = this.getDisplayName();
        result = result * 59 + (($displayName == null) ? 43 : $displayName.hashCode());
        final Object $item = this.getItem();
        result = result * 59 + (($item == null) ? 43 : $item.hashCode());
        final Object $itemWeight = this.getItemWeight();
        result = result * 59 + (($itemWeight == null) ? 43 : $itemWeight.hashCode());
        final Object $antiPermissions = this.getAntiPermissions();
        result = result * 59 + (($antiPermissions == null) ? 43 : $antiPermissions.hashCode());
        final Object $blockedCommands = this.getBlockedCommands();
        result = result * 59 + (($blockedCommands == null) ? 43 : $blockedCommands.hashCode());
        final Object $endTestMessage = this.getEndTestMessage();
        result = result * 59 + (($endTestMessage == null) ? 43 : $endTestMessage.hashCode());
        final Object $endTestTitle = this.getEndTestTitle();
        result = result * 59 + (($endTestTitle == null) ? 43 : $endTestTitle.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "GroupConfiguration(displayName=" + String.valueOf(this.getDisplayName()) + ", item=" + String.valueOf(this.getItem()) + ", itemWeight=" + String.valueOf(this.getItemWeight()) + ", antiPermissions=" + String.valueOf(this.getAntiPermissions()) + ", blockedCommands=" + String.valueOf(this.getBlockedCommands()) + ", maxTestTime=" + this.getMaxTestTime() + ", endTestMessage=" + String.valueOf(this.getEndTestMessage()) + ", endTestTitle=" + String.valueOf(this.getEndTestTitle());
    }
    
    @Generated
    public GroupConfiguration() {
    }
    
    @Generated
    public GroupConfiguration(final ComponentWrapper displayName, final ItemConfiguration item, final ItemConfiguration itemWeight, final List<String> antiPermissions, final Set<String> blockedCommands, final long maxTestTime, final ComponentWrapper endTestMessage, final LegacyTitleConfiguration endTestTitle) {
        this.displayName = displayName;
        this.item = item;
        this.itemWeight = itemWeight;
        this.antiPermissions = antiPermissions;
        this.blockedCommands = blockedCommands;
        this.maxTestTime = maxTestTime;
        this.endTestMessage = endTestMessage;
        this.endTestTitle = endTestTitle;
    }
}
