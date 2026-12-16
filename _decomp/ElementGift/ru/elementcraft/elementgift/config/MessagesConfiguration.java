// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.config;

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
    private ComponentWrapper playerNotFound;
    private ComponentWrapper notEnoughSpace;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.GREEN));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("Only player can do this!", (TextColor)NamedTextColor.GREEN));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.playerNotFound = new ComponentWrapper((Component)Component.text("\u0418\u0433\u0440\u043e\u043a \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d.", (TextColor)NamedTextColor.GREEN));
        this.notEnoughSpace = new ComponentWrapper((Component)Component.text("\u041d\u0435 \u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043c\u0435\u0441\u0442\u0430 \u0432 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u0435.", (TextColor)NamedTextColor.GREEN));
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
    public ComponentWrapper getPlayerNotFound() {
        return this.playerNotFound;
    }
    
    @Generated
    public ComponentWrapper getNotEnoughSpace() {
        return this.notEnoughSpace;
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
    public void setPlayerNotFound(final ComponentWrapper playerNotFound) {
        this.playerNotFound = playerNotFound;
    }
    
    @Generated
    public void setNotEnoughSpace(final ComponentWrapper notEnoughSpace) {
        this.notEnoughSpace = notEnoughSpace;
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
        final Object this$playerNotFound = this.getPlayerNotFound();
        final Object other$playerNotFound = other.getPlayerNotFound();
        Label_0176: {
            if (this$playerNotFound == null) {
                if (other$playerNotFound == null) {
                    break Label_0176;
                }
            }
            else if (this$playerNotFound.equals(other$playerNotFound)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$notEnoughSpace = this.getNotEnoughSpace();
        final Object other$notEnoughSpace = other.getNotEnoughSpace();
        if (this$notEnoughSpace == null) {
            if (other$notEnoughSpace == null) {
                return true;
            }
        }
        else if (this$notEnoughSpace.equals(other$notEnoughSpace)) {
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
        final Object $playerNotFound = this.getPlayerNotFound();
        result = result * 59 + (($playerNotFound == null) ? 43 : $playerNotFound.hashCode());
        final Object $notEnoughSpace = this.getNotEnoughSpace();
        result = result * 59 + (($notEnoughSpace == null) ? 43 : $notEnoughSpace.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", playerNotFound=" + String.valueOf(this.getPlayerNotFound()) + ", notEnoughSpace=" + String.valueOf(this.getNotEnoughSpace());
    }
}
