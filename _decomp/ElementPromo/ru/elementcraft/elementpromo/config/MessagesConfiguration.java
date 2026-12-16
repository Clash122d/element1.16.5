// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo.config;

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
    private ComponentWrapper promoExists;
    private ComponentWrapper promoIsNotFound;
    private ComponentWrapper elementIsNotSet;
    private ComponentWrapper multiAccountDetected;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.GREEN));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("Only player can do this!", (TextColor)NamedTextColor.GREEN));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.promoExists = new ComponentWrapper((Component)Component.text("\u0412\u044b \u0443\u0436\u0435 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043b\u0438 \u044d\u0442\u043e\u0442 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434!"));
        this.promoIsNotFound = new ComponentWrapper((Component)Component.text("\u0423\u043a\u0430\u0437\u0430\u043d\u043d\u044b\u0439 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!"));
        this.elementIsNotSet = new ComponentWrapper((Component)Component.text("\u0412\u044b \u0434\u043e\u043b\u0436\u043d\u044b \u0432\u044b\u0431\u0440\u0430\u0442\u044c \u0441\u0442\u0438\u0445\u0438\u044e \u0447\u0442\u043e\u0431\u044b \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434!"));
        this.multiAccountDetected = new ComponentWrapper((Component)Component.text("\u0412\u044b \u0443\u0436\u0435 \u043a\u043e\u0433\u0434\u0430 \u0442\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043b\u0438 \u044d\u0442\u043e\u0442 \u043f\u0440\u043e\u043c\u043e\u043a\u043e\u0434!"));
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
    public ComponentWrapper getPromoExists() {
        return this.promoExists;
    }
    
    @Generated
    public ComponentWrapper getPromoIsNotFound() {
        return this.promoIsNotFound;
    }
    
    @Generated
    public ComponentWrapper getElementIsNotSet() {
        return this.elementIsNotSet;
    }
    
    @Generated
    public ComponentWrapper getMultiAccountDetected() {
        return this.multiAccountDetected;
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
    public void setPromoExists(final ComponentWrapper promoExists) {
        this.promoExists = promoExists;
    }
    
    @Generated
    public void setPromoIsNotFound(final ComponentWrapper promoIsNotFound) {
        this.promoIsNotFound = promoIsNotFound;
    }
    
    @Generated
    public void setElementIsNotSet(final ComponentWrapper elementIsNotSet) {
        this.elementIsNotSet = elementIsNotSet;
    }
    
    @Generated
    public void setMultiAccountDetected(final ComponentWrapper multiAccountDetected) {
        this.multiAccountDetected = multiAccountDetected;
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
        final Object this$promoExists = this.getPromoExists();
        final Object other$promoExists = other.getPromoExists();
        Label_0176: {
            if (this$promoExists == null) {
                if (other$promoExists == null) {
                    break Label_0176;
                }
            }
            else if (this$promoExists.equals(other$promoExists)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$promoIsNotFound = this.getPromoIsNotFound();
        final Object other$promoIsNotFound = other.getPromoIsNotFound();
        Label_0213: {
            if (this$promoIsNotFound == null) {
                if (other$promoIsNotFound == null) {
                    break Label_0213;
                }
            }
            else if (this$promoIsNotFound.equals(other$promoIsNotFound)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$elementIsNotSet = this.getElementIsNotSet();
        final Object other$elementIsNotSet = other.getElementIsNotSet();
        Label_0250: {
            if (this$elementIsNotSet == null) {
                if (other$elementIsNotSet == null) {
                    break Label_0250;
                }
            }
            else if (this$elementIsNotSet.equals(other$elementIsNotSet)) {
                break Label_0250;
            }
            return false;
        }
        final Object this$multiAccountDetected = this.getMultiAccountDetected();
        final Object other$multiAccountDetected = other.getMultiAccountDetected();
        if (this$multiAccountDetected == null) {
            if (other$multiAccountDetected == null) {
                return true;
            }
        }
        else if (this$multiAccountDetected.equals(other$multiAccountDetected)) {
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
        final Object $promoExists = this.getPromoExists();
        result = result * 59 + (($promoExists == null) ? 43 : $promoExists.hashCode());
        final Object $promoIsNotFound = this.getPromoIsNotFound();
        result = result * 59 + (($promoIsNotFound == null) ? 43 : $promoIsNotFound.hashCode());
        final Object $elementIsNotSet = this.getElementIsNotSet();
        result = result * 59 + (($elementIsNotSet == null) ? 43 : $elementIsNotSet.hashCode());
        final Object $multiAccountDetected = this.getMultiAccountDetected();
        result = result * 59 + (($multiAccountDetected == null) ? 43 : $multiAccountDetected.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", promoExists=" + String.valueOf(this.getPromoExists()) + ", promoIsNotFound=" + String.valueOf(this.getPromoIsNotFound()) + ", elementIsNotSet=" + String.valueOf(this.getElementIsNotSet()) + ", multiAccountDetected=" + String.valueOf(this.getMultiAccountDetected());
    }
}
