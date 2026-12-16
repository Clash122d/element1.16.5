// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementinventorylogger.config;

import lombok.Generated;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MessagesConfiguration
{
    private ComponentWrapper configurationReloaded;
    private ComponentWrapper doNotHavePermissions;
    
    @Generated
    public MessagesConfiguration() {
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.GREEN));
    }
    
    @Generated
    public ComponentWrapper getConfigurationReloaded() {
        return this.configurationReloaded;
    }
    
    @Generated
    public ComponentWrapper getDoNotHavePermissions() {
        return this.doNotHavePermissions;
    }
    
    @Generated
    public void setConfigurationReloaded(final ComponentWrapper configurationReloaded) {
        this.configurationReloaded = configurationReloaded;
    }
    
    @Generated
    public void setDoNotHavePermissions(final ComponentWrapper doNotHavePermissions) {
        this.doNotHavePermissions = doNotHavePermissions;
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
        final Object this$configurationReloaded = this.getConfigurationReloaded();
        final Object other$configurationReloaded = other.getConfigurationReloaded();
        Label_0065: {
            if (this$configurationReloaded == null) {
                if (other$configurationReloaded == null) {
                    break Label_0065;
                }
            }
            else if (this$configurationReloaded.equals(other$configurationReloaded)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$doNotHavePermissions = this.getDoNotHavePermissions();
        final Object other$doNotHavePermissions = other.getDoNotHavePermissions();
        if (this$doNotHavePermissions == null) {
            if (other$doNotHavePermissions == null) {
                return true;
            }
        }
        else if (this$doNotHavePermissions.equals(other$doNotHavePermissions)) {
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
        final Object $configurationReloaded = this.getConfigurationReloaded();
        result = result * 59 + (($configurationReloaded == null) ? 43 : $configurationReloaded.hashCode());
        final Object $doNotHavePermissions = this.getDoNotHavePermissions();
        result = result * 59 + (($doNotHavePermissions == null) ? 43 : $doNotHavePermissions.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions());
    }
}
