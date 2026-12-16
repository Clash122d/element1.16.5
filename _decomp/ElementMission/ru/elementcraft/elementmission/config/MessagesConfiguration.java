// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.config;

import lombok.Generated;
import java.util.Arrays;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MessagesConfiguration
{
    private ComponentWrapper doNotHavePermissions;
    private ComponentWrapper onlyPlayer;
    private ComponentWrapper playerNotFound;
    private ComponentWrapper configurationReloaded;
    private ComponentWrapper missionComplete;
    private ComponentWrapper missionConditionFailed;
    private ComponentWrapper missionAlreadyCompeted;
    private ComponentWrapper missionLocked;
    private ComponentWrapper missionSet;
    private ComponentWrapper firstOpenMessage;
    private List<ComponentWrapper> openMessages;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("\u0423 \u0432\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432!", (TextColor)NamedTextColor.RED));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("\u0422\u043e\u043b\u044c\u043a\u043e \u0438\u0433\u0440\u043e\u043a \u043c\u043e\u0436\u0435\u0442 \u0441\u0434\u0435\u043b\u0430\u0442\u044c \u044d\u0442\u043e!", (TextColor)NamedTextColor.RED));
        this.playerNotFound = new ComponentWrapper((Component)Component.text("\u0418\u0433\u0440\u043e\u043a \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!", (TextColor)NamedTextColor.RED));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("\u041a\u043e\u043d\u0444\u0438\u0433\u0443\u0440\u0430\u0446\u0438\u044f \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u0430!", (TextColor)NamedTextColor.GREEN));
        this.missionComplete = new ComponentWrapper((Component)Component.text("\u041c\u0438\u0441\u0441\u0438\u044f \u0431\u044b\u043b\u0430 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430!", (TextColor)NamedTextColor.GREEN));
        this.missionConditionFailed = new ComponentWrapper((Component)Component.text("\u041d\u0435 \u0432\u0441\u0435 \u0443\u0441\u043b\u043e\u0432\u0438\u044f \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u044b \u0434\u043b\u044f \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0438\u044f \u043c\u0438\u0441\u0441\u0438\u0438!", (TextColor)NamedTextColor.RED));
        this.missionAlreadyCompeted = new ComponentWrapper((Component)Component.text("\u042d\u0442\u0430 \u043c\u0438\u0441\u0441\u0438\u044f \u0443\u0436\u0435 \u0431\u044b\u043b\u0430 \u0432\u044b\u043f\u043e\u043b\u043d\u0435\u043d\u0430!", (TextColor)NamedTextColor.RED));
        this.missionLocked = new ComponentWrapper((Component)Component.text("\u042d\u0442\u0430 \u043c\u0438\u0441\u0441\u0438\u044f \u043d\u0435 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u0430 \u0441\u0435\u0439\u0447\u0430\u0441!", (TextColor)NamedTextColor.RED));
        this.missionSet = new ComponentWrapper((Component)Component.text("\u0423\u0441\u043f\u0435\u0448\u043d\u043e \u0438\u0437\u043c\u0435\u043d\u0435\u043d\u043e \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u043c\u0438\u0441\u0441\u0438\u0439 \u0443 \u0438\u0433\u0440\u043e\u043a\u0430.", (TextColor)NamedTextColor.RED));
        this.firstOpenMessage = new ComponentWrapper((Component)Component.text("\u0414\u043e\u0431\u0440\u043e \u043f\u043e\u0436\u0430\u043b\u043e\u0432\u0430\u0442\u044c \u0432 \u043c\u0438\u0441\u0441\u0438\u0438! \u042d\u0442\u043e \u043f\u0435\u0440\u0432\u043e\u0435 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435 \u043f\u0440\u0438 \u043f\u0435\u0440\u0432\u043e\u043c \u043e\u0442\u043a\u0440\u044b\u0442\u0438\u0438.", (TextColor)NamedTextColor.RED));
        this.openMessages = Arrays.asList(new ComponentWrapper((Component)Component.text("\u0414\u043e\u0431\u0440\u043e \u043f\u043e\u0436\u0430\u043b\u043e\u0432\u0430\u0442\u044c 1", (TextColor)NamedTextColor.RED)), new ComponentWrapper((Component)Component.text("\u0414\u043e\u0431\u0440\u043e \u043f\u043e\u0436\u0430\u043b\u043e\u0432\u0430\u0442\u044c 2", (TextColor)NamedTextColor.GREEN)));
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
    public ComponentWrapper getPlayerNotFound() {
        return this.playerNotFound;
    }
    
    @Generated
    public ComponentWrapper getConfigurationReloaded() {
        return this.configurationReloaded;
    }
    
    @Generated
    public ComponentWrapper getMissionComplete() {
        return this.missionComplete;
    }
    
    @Generated
    public ComponentWrapper getMissionConditionFailed() {
        return this.missionConditionFailed;
    }
    
    @Generated
    public ComponentWrapper getMissionAlreadyCompeted() {
        return this.missionAlreadyCompeted;
    }
    
    @Generated
    public ComponentWrapper getMissionLocked() {
        return this.missionLocked;
    }
    
    @Generated
    public ComponentWrapper getMissionSet() {
        return this.missionSet;
    }
    
    @Generated
    public ComponentWrapper getFirstOpenMessage() {
        return this.firstOpenMessage;
    }
    
    @Generated
    public List<ComponentWrapper> getOpenMessages() {
        return this.openMessages;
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
    public void setPlayerNotFound(final ComponentWrapper playerNotFound) {
        this.playerNotFound = playerNotFound;
    }
    
    @Generated
    public void setConfigurationReloaded(final ComponentWrapper configurationReloaded) {
        this.configurationReloaded = configurationReloaded;
    }
    
    @Generated
    public void setMissionComplete(final ComponentWrapper missionComplete) {
        this.missionComplete = missionComplete;
    }
    
    @Generated
    public void setMissionConditionFailed(final ComponentWrapper missionConditionFailed) {
        this.missionConditionFailed = missionConditionFailed;
    }
    
    @Generated
    public void setMissionAlreadyCompeted(final ComponentWrapper missionAlreadyCompeted) {
        this.missionAlreadyCompeted = missionAlreadyCompeted;
    }
    
    @Generated
    public void setMissionLocked(final ComponentWrapper missionLocked) {
        this.missionLocked = missionLocked;
    }
    
    @Generated
    public void setMissionSet(final ComponentWrapper missionSet) {
        this.missionSet = missionSet;
    }
    
    @Generated
    public void setFirstOpenMessage(final ComponentWrapper firstOpenMessage) {
        this.firstOpenMessage = firstOpenMessage;
    }
    
    @Generated
    public void setOpenMessages(final List<ComponentWrapper> openMessages) {
        this.openMessages = openMessages;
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
        final Object this$playerNotFound = this.getPlayerNotFound();
        final Object other$playerNotFound = other.getPlayerNotFound();
        Label_0139: {
            if (this$playerNotFound == null) {
                if (other$playerNotFound == null) {
                    break Label_0139;
                }
            }
            else if (this$playerNotFound.equals(other$playerNotFound)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$configurationReloaded = this.getConfigurationReloaded();
        final Object other$configurationReloaded = other.getConfigurationReloaded();
        Label_0176: {
            if (this$configurationReloaded == null) {
                if (other$configurationReloaded == null) {
                    break Label_0176;
                }
            }
            else if (this$configurationReloaded.equals(other$configurationReloaded)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$missionComplete = this.getMissionComplete();
        final Object other$missionComplete = other.getMissionComplete();
        Label_0213: {
            if (this$missionComplete == null) {
                if (other$missionComplete == null) {
                    break Label_0213;
                }
            }
            else if (this$missionComplete.equals(other$missionComplete)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$missionConditionFailed = this.getMissionConditionFailed();
        final Object other$missionConditionFailed = other.getMissionConditionFailed();
        Label_0250: {
            if (this$missionConditionFailed == null) {
                if (other$missionConditionFailed == null) {
                    break Label_0250;
                }
            }
            else if (this$missionConditionFailed.equals(other$missionConditionFailed)) {
                break Label_0250;
            }
            return false;
        }
        final Object this$missionAlreadyCompeted = this.getMissionAlreadyCompeted();
        final Object other$missionAlreadyCompeted = other.getMissionAlreadyCompeted();
        Label_0287: {
            if (this$missionAlreadyCompeted == null) {
                if (other$missionAlreadyCompeted == null) {
                    break Label_0287;
                }
            }
            else if (this$missionAlreadyCompeted.equals(other$missionAlreadyCompeted)) {
                break Label_0287;
            }
            return false;
        }
        final Object this$missionLocked = this.getMissionLocked();
        final Object other$missionLocked = other.getMissionLocked();
        Label_0324: {
            if (this$missionLocked == null) {
                if (other$missionLocked == null) {
                    break Label_0324;
                }
            }
            else if (this$missionLocked.equals(other$missionLocked)) {
                break Label_0324;
            }
            return false;
        }
        final Object this$missionSet = this.getMissionSet();
        final Object other$missionSet = other.getMissionSet();
        Label_0361: {
            if (this$missionSet == null) {
                if (other$missionSet == null) {
                    break Label_0361;
                }
            }
            else if (this$missionSet.equals(other$missionSet)) {
                break Label_0361;
            }
            return false;
        }
        final Object this$firstOpenMessage = this.getFirstOpenMessage();
        final Object other$firstOpenMessage = other.getFirstOpenMessage();
        Label_0398: {
            if (this$firstOpenMessage == null) {
                if (other$firstOpenMessage == null) {
                    break Label_0398;
                }
            }
            else if (this$firstOpenMessage.equals(other$firstOpenMessage)) {
                break Label_0398;
            }
            return false;
        }
        final Object this$openMessages = this.getOpenMessages();
        final Object other$openMessages = other.getOpenMessages();
        if (this$openMessages == null) {
            if (other$openMessages == null) {
                return true;
            }
        }
        else if (this$openMessages.equals(other$openMessages)) {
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
        final Object $playerNotFound = this.getPlayerNotFound();
        result = result * 59 + (($playerNotFound == null) ? 43 : $playerNotFound.hashCode());
        final Object $configurationReloaded = this.getConfigurationReloaded();
        result = result * 59 + (($configurationReloaded == null) ? 43 : $configurationReloaded.hashCode());
        final Object $missionComplete = this.getMissionComplete();
        result = result * 59 + (($missionComplete == null) ? 43 : $missionComplete.hashCode());
        final Object $missionConditionFailed = this.getMissionConditionFailed();
        result = result * 59 + (($missionConditionFailed == null) ? 43 : $missionConditionFailed.hashCode());
        final Object $missionAlreadyCompeted = this.getMissionAlreadyCompeted();
        result = result * 59 + (($missionAlreadyCompeted == null) ? 43 : $missionAlreadyCompeted.hashCode());
        final Object $missionLocked = this.getMissionLocked();
        result = result * 59 + (($missionLocked == null) ? 43 : $missionLocked.hashCode());
        final Object $missionSet = this.getMissionSet();
        result = result * 59 + (($missionSet == null) ? 43 : $missionSet.hashCode());
        final Object $firstOpenMessage = this.getFirstOpenMessage();
        result = result * 59 + (($firstOpenMessage == null) ? 43 : $firstOpenMessage.hashCode());
        final Object $openMessages = this.getOpenMessages();
        result = result * 59 + (($openMessages == null) ? 43 : $openMessages.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", playerNotFound=" + String.valueOf(this.getPlayerNotFound()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", missionComplete=" + String.valueOf(this.getMissionComplete()) + ", missionConditionFailed=" + String.valueOf(this.getMissionConditionFailed()) + ", missionAlreadyCompeted=" + String.valueOf(this.getMissionAlreadyCompeted()) + ", missionLocked=" + String.valueOf(this.getMissionLocked()) + ", missionSet=" + String.valueOf(this.getMissionSet()) + ", firstOpenMessage=" + String.valueOf(this.getFirstOpenMessage()) + ", openMessages=" + String.valueOf(this.getOpenMessages());
    }
}
