// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.config;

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
    private ComponentWrapper rewardTaken;
    private ComponentWrapper taskComplete;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.GREEN));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("Only player can do this!", (TextColor)NamedTextColor.GREEN));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.rewardTaken = new ComponentWrapper((Component)Component.text("\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u0431\u0440\u0430\u043b\u0438 \u043d\u0430\u0433\u0440\u0430\u0434\u0443 \u0432 \u0437\u0430\u0434\u0430\u043d\u0438\u0438 {TASK}", (TextColor)NamedTextColor.GREEN));
        this.taskComplete = new ComponentWrapper((Component)Component.text("\u0417\u0430\u0434\u0430\u043d\u0438\u0435 {TASK} \u0431\u044b\u043b\u043e \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u043e!", (TextColor)NamedTextColor.GREEN));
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
    public ComponentWrapper getRewardTaken() {
        return this.rewardTaken;
    }
    
    @Generated
    public ComponentWrapper getTaskComplete() {
        return this.taskComplete;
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
    public void setRewardTaken(final ComponentWrapper rewardTaken) {
        this.rewardTaken = rewardTaken;
    }
    
    @Generated
    public void setTaskComplete(final ComponentWrapper taskComplete) {
        this.taskComplete = taskComplete;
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
        final Object this$rewardTaken = this.getRewardTaken();
        final Object other$rewardTaken = other.getRewardTaken();
        Label_0176: {
            if (this$rewardTaken == null) {
                if (other$rewardTaken == null) {
                    break Label_0176;
                }
            }
            else if (this$rewardTaken.equals(other$rewardTaken)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$taskComplete = this.getTaskComplete();
        final Object other$taskComplete = other.getTaskComplete();
        if (this$taskComplete == null) {
            if (other$taskComplete == null) {
                return true;
            }
        }
        else if (this$taskComplete.equals(other$taskComplete)) {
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
        final Object $rewardTaken = this.getRewardTaken();
        result = result * 59 + (($rewardTaken == null) ? 43 : $rewardTaken.hashCode());
        final Object $taskComplete = this.getTaskComplete();
        result = result * 59 + (($taskComplete == null) ? 43 : $taskComplete.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", rewardTaken=" + String.valueOf(this.getRewardTaken()) + ", taskComplete=" + String.valueOf(this.getTaskComplete());
    }
}
