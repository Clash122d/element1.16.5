// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.config;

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
    private ComponentWrapper dummyCreatedSuccessfully;
    private ComponentWrapper dummyCreationFailed;
    private ComponentWrapper dummyInteractInRegion;
    private ComponentWrapper dummyCreationInRegion;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.RED));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("Only player can do this!", (TextColor)NamedTextColor.RED));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.playerNotFound = new ComponentWrapper((Component)Component.text("\u0423\u043a\u0430\u0437\u0430\u043d\u043d\u044b\u0439 \u0438\u0433\u0440\u043e\u043a \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!", (TextColor)NamedTextColor.RED));
        this.dummyCreatedSuccessfully = new ComponentWrapper((Component)Component.text("\u041c\u0430\u043d\u0435\u043a\u0435\u043d \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0437\u0434\u0430\u043d \u0432 \u044d\u0442\u043e\u0439 \u043b\u043e\u043a\u0430\u0446\u0438\u0438!", (TextColor)NamedTextColor.GREEN));
        this.dummyCreationFailed = new ComponentWrapper((Component)Component.text("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u043c\u0430\u043d\u0435\u043a\u0435\u043d \u0432 \u044d\u0442\u043e\u0439 \u043b\u043e\u043a\u0430\u0446\u0438\u0438!", (TextColor)NamedTextColor.RED));
        this.dummyInteractInRegion = new ComponentWrapper((Component)Component.text("\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0432\u0437\u0430\u0438\u043c\u043e\u0434\u0435\u0439\u0441\u0442\u0432\u043e\u0432\u0430\u0442\u044c \u0441 \u044d\u0442\u0438\u043c \u043c\u0430\u043d\u0435\u043a\u0435\u043d\u043e\u043c!", (TextColor)NamedTextColor.RED));
        this.dummyCreationInRegion = new ComponentWrapper((Component)Component.text("\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u044d\u0442\u043e\u0442 \u043c\u0430\u043d\u0435\u043a\u0435\u043d \u0437\u0434\u0435\u0441\u044c!", (TextColor)NamedTextColor.RED));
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
    public ComponentWrapper getDummyCreatedSuccessfully() {
        return this.dummyCreatedSuccessfully;
    }
    
    @Generated
    public ComponentWrapper getDummyCreationFailed() {
        return this.dummyCreationFailed;
    }
    
    @Generated
    public ComponentWrapper getDummyInteractInRegion() {
        return this.dummyInteractInRegion;
    }
    
    @Generated
    public ComponentWrapper getDummyCreationInRegion() {
        return this.dummyCreationInRegion;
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
    public void setDummyCreatedSuccessfully(final ComponentWrapper dummyCreatedSuccessfully) {
        this.dummyCreatedSuccessfully = dummyCreatedSuccessfully;
    }
    
    @Generated
    public void setDummyCreationFailed(final ComponentWrapper dummyCreationFailed) {
        this.dummyCreationFailed = dummyCreationFailed;
    }
    
    @Generated
    public void setDummyInteractInRegion(final ComponentWrapper dummyInteractInRegion) {
        this.dummyInteractInRegion = dummyInteractInRegion;
    }
    
    @Generated
    public void setDummyCreationInRegion(final ComponentWrapper dummyCreationInRegion) {
        this.dummyCreationInRegion = dummyCreationInRegion;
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
        final Object this$dummyCreatedSuccessfully = this.getDummyCreatedSuccessfully();
        final Object other$dummyCreatedSuccessfully = other.getDummyCreatedSuccessfully();
        Label_0213: {
            if (this$dummyCreatedSuccessfully == null) {
                if (other$dummyCreatedSuccessfully == null) {
                    break Label_0213;
                }
            }
            else if (this$dummyCreatedSuccessfully.equals(other$dummyCreatedSuccessfully)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$dummyCreationFailed = this.getDummyCreationFailed();
        final Object other$dummyCreationFailed = other.getDummyCreationFailed();
        Label_0250: {
            if (this$dummyCreationFailed == null) {
                if (other$dummyCreationFailed == null) {
                    break Label_0250;
                }
            }
            else if (this$dummyCreationFailed.equals(other$dummyCreationFailed)) {
                break Label_0250;
            }
            return false;
        }
        final Object this$dummyInteractInRegion = this.getDummyInteractInRegion();
        final Object other$dummyInteractInRegion = other.getDummyInteractInRegion();
        Label_0287: {
            if (this$dummyInteractInRegion == null) {
                if (other$dummyInteractInRegion == null) {
                    break Label_0287;
                }
            }
            else if (this$dummyInteractInRegion.equals(other$dummyInteractInRegion)) {
                break Label_0287;
            }
            return false;
        }
        final Object this$dummyCreationInRegion = this.getDummyCreationInRegion();
        final Object other$dummyCreationInRegion = other.getDummyCreationInRegion();
        if (this$dummyCreationInRegion == null) {
            if (other$dummyCreationInRegion == null) {
                return true;
            }
        }
        else if (this$dummyCreationInRegion.equals(other$dummyCreationInRegion)) {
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
        final Object $dummyCreatedSuccessfully = this.getDummyCreatedSuccessfully();
        result = result * 59 + (($dummyCreatedSuccessfully == null) ? 43 : $dummyCreatedSuccessfully.hashCode());
        final Object $dummyCreationFailed = this.getDummyCreationFailed();
        result = result * 59 + (($dummyCreationFailed == null) ? 43 : $dummyCreationFailed.hashCode());
        final Object $dummyInteractInRegion = this.getDummyInteractInRegion();
        result = result * 59 + (($dummyInteractInRegion == null) ? 43 : $dummyInteractInRegion.hashCode());
        final Object $dummyCreationInRegion = this.getDummyCreationInRegion();
        result = result * 59 + (($dummyCreationInRegion == null) ? 43 : $dummyCreationInRegion.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", playerNotFound=" + String.valueOf(this.getPlayerNotFound()) + ", dummyCreatedSuccessfully=" + String.valueOf(this.getDummyCreatedSuccessfully()) + ", dummyCreationFailed=" + String.valueOf(this.getDummyCreationFailed()) + ", dummyInteractInRegion=" + String.valueOf(this.getDummyInteractInRegion()) + ", dummyCreationInRegion=" + String.valueOf(this.getDummyCreationInRegion());
    }
}
