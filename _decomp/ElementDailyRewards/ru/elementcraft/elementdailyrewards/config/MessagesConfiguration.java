// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.config;

import lombok.Generated;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MessagesConfiguration
{
    private ComponentWrapper doNotHavePermissions;
    private ComponentWrapper onlyPlayer;
    private ComponentWrapper configurationReloaded;
    private ComponentWrapper rewardReceived;
    private ComponentWrapper rewardUnlocked;
    private ComponentWrapper inventoryFull;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.GREEN));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("Only player can do this!", (TextColor)NamedTextColor.GREEN));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.rewardReceived = new ComponentWrapper((Component)Component.text("You received a reward for day %day%", (TextColor)NamedTextColor.GREEN));
        this.rewardUnlocked = new ComponentWrapper((Component)Component.text("You can claim a reward for day %day%", (TextColor)NamedTextColor.GREEN));
        this.inventoryFull = new ComponentWrapper((Component)Component.text("Inventory is full!", (TextColor)NamedTextColor.RED));
    }
    
    @Generated
    public ComponentWrapper getDoNotHavePermissions() {
        return this.doNotHavePermissions;
    }
    
    @Generated
    public ComponentWrapper getOnlyPlayer() {
        return this.onlyPlayer;
    }
    
    @Generated
    public ComponentWrapper getConfigurationReloaded() {
        return this.configurationReloaded;
    }
    
    @Generated
    public ComponentWrapper getRewardReceived() {
        return this.rewardReceived;
    }
    
    @Generated
    public ComponentWrapper getRewardUnlocked() {
        return this.rewardUnlocked;
    }
    
    @Generated
    public ComponentWrapper getInventoryFull() {
        return this.inventoryFull;
    }
    
    @Generated
    public void setDoNotHavePermissions(final ComponentWrapper doNotHavePermissions) {
        this.doNotHavePermissions = doNotHavePermissions;
    }
    
    @Generated
    public void setOnlyPlayer(final ComponentWrapper onlyPlayer) {
        this.onlyPlayer = onlyPlayer;
    }
    
    @Generated
    public void setConfigurationReloaded(final ComponentWrapper configurationReloaded) {
        this.configurationReloaded = configurationReloaded;
    }
    
    @Generated
    public void setRewardReceived(final ComponentWrapper rewardReceived) {
        this.rewardReceived = rewardReceived;
    }
    
    @Generated
    public void setRewardUnlocked(final ComponentWrapper rewardUnlocked) {
        this.rewardUnlocked = rewardUnlocked;
    }
    
    @Generated
    public void setInventoryFull(final ComponentWrapper inventoryFull) {
        this.inventoryFull = inventoryFull;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MessagesConfiguration)) {
            return false;
        }
        final MessagesConfiguration other = (MessagesConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$doNotHavePermissions = this.getDoNotHavePermissions();
        final Object other$doNotHavePermissions = other.getDoNotHavePermissions();
        Label_0065: {
            if (this$doNotHavePermissions == null) {
                if (other$doNotHavePermissions == null) {
                    break Label_0065;
                }
            }
            else if (this$doNotHavePermissions.equals(other$doNotHavePermissions)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$onlyPlayer = this.getOnlyPlayer();
        final Object other$onlyPlayer = other.getOnlyPlayer();
        Label_0102: {
            if (this$onlyPlayer == null) {
                if (other$onlyPlayer == null) {
                    break Label_0102;
                }
            }
            else if (this$onlyPlayer.equals(other$onlyPlayer)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$configurationReloaded = this.getConfigurationReloaded();
        final Object other$configurationReloaded = other.getConfigurationReloaded();
        Label_0139: {
            if (this$configurationReloaded == null) {
                if (other$configurationReloaded == null) {
                    break Label_0139;
                }
            }
            else if (this$configurationReloaded.equals(other$configurationReloaded)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$rewardReceived = this.getRewardReceived();
        final Object other$rewardReceived = other.getRewardReceived();
        Label_0176: {
            if (this$rewardReceived == null) {
                if (other$rewardReceived == null) {
                    break Label_0176;
                }
            }
            else if (this$rewardReceived.equals(other$rewardReceived)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$rewardUnlocked = this.getRewardUnlocked();
        final Object other$rewardUnlocked = other.getRewardUnlocked();
        Label_0213: {
            if (this$rewardUnlocked == null) {
                if (other$rewardUnlocked == null) {
                    break Label_0213;
                }
            }
            else if (this$rewardUnlocked.equals(other$rewardUnlocked)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$inventoryFull = this.getInventoryFull();
        final Object other$inventoryFull = other.getInventoryFull();
        if (this$inventoryFull == null) {
            if (other$inventoryFull == null) {
                return true;
            }
        }
        else if (this$inventoryFull.equals(other$inventoryFull)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MessagesConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $doNotHavePermissions = this.getDoNotHavePermissions();
        result = result * 59 + (($doNotHavePermissions == null) ? 43 : $doNotHavePermissions.hashCode());
        final Object $onlyPlayer = this.getOnlyPlayer();
        result = result * 59 + (($onlyPlayer == null) ? 43 : $onlyPlayer.hashCode());
        final Object $configurationReloaded = this.getConfigurationReloaded();
        result = result * 59 + (($configurationReloaded == null) ? 43 : $configurationReloaded.hashCode());
        final Object $rewardReceived = this.getRewardReceived();
        result = result * 59 + (($rewardReceived == null) ? 43 : $rewardReceived.hashCode());
        final Object $rewardUnlocked = this.getRewardUnlocked();
        result = result * 59 + (($rewardUnlocked == null) ? 43 : $rewardUnlocked.hashCode());
        final Object $inventoryFull = this.getInventoryFull();
        result = result * 59 + (($inventoryFull == null) ? 43 : $inventoryFull.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", rewardReceived=" + String.valueOf(this.getRewardReceived()) + ", rewardUnlocked=" + String.valueOf(this.getRewardUnlocked()) + ", inventoryFull=" + String.valueOf(this.getInventoryFull());
    }
}
