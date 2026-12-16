// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.config;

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
    private ComponentWrapper slotPermissions;
    private ComponentWrapper slotSaved;
    private ComponentWrapper slotLoaded;
    private ComponentWrapper slotEmpty;
    private ComponentWrapper slotNameChangePermissions;
    private ComponentWrapper slotDescriptionChangePermissions;
    private ComponentWrapper slotNameChanged;
    private ComponentWrapper slotDescriptionChanged;
    private ComponentWrapper slotDeleted;
    private ComponentWrapper multiAbilityUsed;
    
    @Generated
    public MessagesConfiguration() {
        this.doNotHavePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions!", (TextColor)NamedTextColor.GREEN));
        this.onlyPlayer = new ComponentWrapper((Component)Component.text("Only player can do this!", (TextColor)NamedTextColor.GREEN));
        this.configurationReloaded = new ComponentWrapper((Component)Component.text("Configuration successfully reloaded!", (TextColor)NamedTextColor.GREEN));
        this.slotPermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions to use slot %id%", (TextColor)NamedTextColor.GREEN));
        this.slotSaved = new ComponentWrapper((Component)Component.text("Slot with id %id% successfully saved.", (TextColor)NamedTextColor.GREEN));
        this.slotLoaded = new ComponentWrapper((Component)Component.text("Slot with id %id% successfully loaded.", (TextColor)NamedTextColor.GREEN));
        this.slotEmpty = new ComponentWrapper((Component)Component.text("Slot with id %id% is empty.", (TextColor)NamedTextColor.GREEN));
        this.slotNameChangePermissions = new ComponentWrapper((Component)Component.text("&ou don't have enough permissions to change slot name.", (TextColor)NamedTextColor.GREEN));
        this.slotDescriptionChangePermissions = new ComponentWrapper((Component)Component.text("You don't have enough permissions to change slot description.", (TextColor)NamedTextColor.GREEN));
        this.slotNameChanged = new ComponentWrapper((Component)Component.text("Slot with id %id% renamed to '%name%'", (TextColor)NamedTextColor.GREEN));
        this.slotDescriptionChanged = new ComponentWrapper((Component)Component.text("Slot with id %id% description changed to '%description%'", (TextColor)NamedTextColor.GREEN));
        this.slotDeleted = new ComponentWrapper((Component)Component.text("Slot with id %id% successfully deleted.", (TextColor)NamedTextColor.GREEN));
        this.multiAbilityUsed = new ComponentWrapper((Component)Component.text("Can not use this while using multi ability.", (TextColor)NamedTextColor.RED));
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
    public ComponentWrapper getSlotPermissions() {
        return this.slotPermissions;
    }
    
    @Generated
    public ComponentWrapper getSlotSaved() {
        return this.slotSaved;
    }
    
    @Generated
    public ComponentWrapper getSlotLoaded() {
        return this.slotLoaded;
    }
    
    @Generated
    public ComponentWrapper getSlotEmpty() {
        return this.slotEmpty;
    }
    
    @Generated
    public ComponentWrapper getSlotNameChangePermissions() {
        return this.slotNameChangePermissions;
    }
    
    @Generated
    public ComponentWrapper getSlotDescriptionChangePermissions() {
        return this.slotDescriptionChangePermissions;
    }
    
    @Generated
    public ComponentWrapper getSlotNameChanged() {
        return this.slotNameChanged;
    }
    
    @Generated
    public ComponentWrapper getSlotDescriptionChanged() {
        return this.slotDescriptionChanged;
    }
    
    @Generated
    public ComponentWrapper getSlotDeleted() {
        return this.slotDeleted;
    }
    
    @Generated
    public ComponentWrapper getMultiAbilityUsed() {
        return this.multiAbilityUsed;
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
    public void setSlotPermissions(final ComponentWrapper slotPermissions) {
        this.slotPermissions = slotPermissions;
    }
    
    @Generated
    public void setSlotSaved(final ComponentWrapper slotSaved) {
        this.slotSaved = slotSaved;
    }
    
    @Generated
    public void setSlotLoaded(final ComponentWrapper slotLoaded) {
        this.slotLoaded = slotLoaded;
    }
    
    @Generated
    public void setSlotEmpty(final ComponentWrapper slotEmpty) {
        this.slotEmpty = slotEmpty;
    }
    
    @Generated
    public void setSlotNameChangePermissions(final ComponentWrapper slotNameChangePermissions) {
        this.slotNameChangePermissions = slotNameChangePermissions;
    }
    
    @Generated
    public void setSlotDescriptionChangePermissions(final ComponentWrapper slotDescriptionChangePermissions) {
        this.slotDescriptionChangePermissions = slotDescriptionChangePermissions;
    }
    
    @Generated
    public void setSlotNameChanged(final ComponentWrapper slotNameChanged) {
        this.slotNameChanged = slotNameChanged;
    }
    
    @Generated
    public void setSlotDescriptionChanged(final ComponentWrapper slotDescriptionChanged) {
        this.slotDescriptionChanged = slotDescriptionChanged;
    }
    
    @Generated
    public void setSlotDeleted(final ComponentWrapper slotDeleted) {
        this.slotDeleted = slotDeleted;
    }
    
    @Generated
    public void setMultiAbilityUsed(final ComponentWrapper multiAbilityUsed) {
        this.multiAbilityUsed = multiAbilityUsed;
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
        final Object this$slotPermissions = this.getSlotPermissions();
        final Object other$slotPermissions = other.getSlotPermissions();
        Label_0176: {
            if (this$slotPermissions == null) {
                if (other$slotPermissions == null) {
                    break Label_0176;
                }
            }
            else if (this$slotPermissions.equals(other$slotPermissions)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$slotSaved = this.getSlotSaved();
        final Object other$slotSaved = other.getSlotSaved();
        Label_0213: {
            if (this$slotSaved == null) {
                if (other$slotSaved == null) {
                    break Label_0213;
                }
            }
            else if (this$slotSaved.equals(other$slotSaved)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$slotLoaded = this.getSlotLoaded();
        final Object other$slotLoaded = other.getSlotLoaded();
        Label_0250: {
            if (this$slotLoaded == null) {
                if (other$slotLoaded == null) {
                    break Label_0250;
                }
            }
            else if (this$slotLoaded.equals(other$slotLoaded)) {
                break Label_0250;
            }
            return false;
        }
        final Object this$slotEmpty = this.getSlotEmpty();
        final Object other$slotEmpty = other.getSlotEmpty();
        Label_0287: {
            if (this$slotEmpty == null) {
                if (other$slotEmpty == null) {
                    break Label_0287;
                }
            }
            else if (this$slotEmpty.equals(other$slotEmpty)) {
                break Label_0287;
            }
            return false;
        }
        final Object this$slotNameChangePermissions = this.getSlotNameChangePermissions();
        final Object other$slotNameChangePermissions = other.getSlotNameChangePermissions();
        Label_0324: {
            if (this$slotNameChangePermissions == null) {
                if (other$slotNameChangePermissions == null) {
                    break Label_0324;
                }
            }
            else if (this$slotNameChangePermissions.equals(other$slotNameChangePermissions)) {
                break Label_0324;
            }
            return false;
        }
        final Object this$slotDescriptionChangePermissions = this.getSlotDescriptionChangePermissions();
        final Object other$slotDescriptionChangePermissions = other.getSlotDescriptionChangePermissions();
        Label_0361: {
            if (this$slotDescriptionChangePermissions == null) {
                if (other$slotDescriptionChangePermissions == null) {
                    break Label_0361;
                }
            }
            else if (this$slotDescriptionChangePermissions.equals(other$slotDescriptionChangePermissions)) {
                break Label_0361;
            }
            return false;
        }
        final Object this$slotNameChanged = this.getSlotNameChanged();
        final Object other$slotNameChanged = other.getSlotNameChanged();
        Label_0398: {
            if (this$slotNameChanged == null) {
                if (other$slotNameChanged == null) {
                    break Label_0398;
                }
            }
            else if (this$slotNameChanged.equals(other$slotNameChanged)) {
                break Label_0398;
            }
            return false;
        }
        final Object this$slotDescriptionChanged = this.getSlotDescriptionChanged();
        final Object other$slotDescriptionChanged = other.getSlotDescriptionChanged();
        Label_0435: {
            if (this$slotDescriptionChanged == null) {
                if (other$slotDescriptionChanged == null) {
                    break Label_0435;
                }
            }
            else if (this$slotDescriptionChanged.equals(other$slotDescriptionChanged)) {
                break Label_0435;
            }
            return false;
        }
        final Object this$slotDeleted = this.getSlotDeleted();
        final Object other$slotDeleted = other.getSlotDeleted();
        Label_0472: {
            if (this$slotDeleted == null) {
                if (other$slotDeleted == null) {
                    break Label_0472;
                }
            }
            else if (this$slotDeleted.equals(other$slotDeleted)) {
                break Label_0472;
            }
            return false;
        }
        final Object this$multiAbilityUsed = this.getMultiAbilityUsed();
        final Object other$multiAbilityUsed = other.getMultiAbilityUsed();
        if (this$multiAbilityUsed == null) {
            if (other$multiAbilityUsed == null) {
                return true;
            }
        }
        else if (this$multiAbilityUsed.equals(other$multiAbilityUsed)) {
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
        final Object $slotPermissions = this.getSlotPermissions();
        result = result * 59 + (($slotPermissions == null) ? 43 : $slotPermissions.hashCode());
        final Object $slotSaved = this.getSlotSaved();
        result = result * 59 + (($slotSaved == null) ? 43 : $slotSaved.hashCode());
        final Object $slotLoaded = this.getSlotLoaded();
        result = result * 59 + (($slotLoaded == null) ? 43 : $slotLoaded.hashCode());
        final Object $slotEmpty = this.getSlotEmpty();
        result = result * 59 + (($slotEmpty == null) ? 43 : $slotEmpty.hashCode());
        final Object $slotNameChangePermissions = this.getSlotNameChangePermissions();
        result = result * 59 + (($slotNameChangePermissions == null) ? 43 : $slotNameChangePermissions.hashCode());
        final Object $slotDescriptionChangePermissions = this.getSlotDescriptionChangePermissions();
        result = result * 59 + (($slotDescriptionChangePermissions == null) ? 43 : $slotDescriptionChangePermissions.hashCode());
        final Object $slotNameChanged = this.getSlotNameChanged();
        result = result * 59 + (($slotNameChanged == null) ? 43 : $slotNameChanged.hashCode());
        final Object $slotDescriptionChanged = this.getSlotDescriptionChanged();
        result = result * 59 + (($slotDescriptionChanged == null) ? 43 : $slotDescriptionChanged.hashCode());
        final Object $slotDeleted = this.getSlotDeleted();
        result = result * 59 + (($slotDeleted == null) ? 43 : $slotDeleted.hashCode());
        final Object $multiAbilityUsed = this.getMultiAbilityUsed();
        result = result * 59 + (($multiAbilityUsed == null) ? 43 : $multiAbilityUsed.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MessagesConfiguration(doNotHavePermissions=" + String.valueOf(this.getDoNotHavePermissions()) + ", onlyPlayer=" + String.valueOf(this.getOnlyPlayer()) + ", configurationReloaded=" + String.valueOf(this.getConfigurationReloaded()) + ", slotPermissions=" + String.valueOf(this.getSlotPermissions()) + ", slotSaved=" + String.valueOf(this.getSlotSaved()) + ", slotLoaded=" + String.valueOf(this.getSlotLoaded()) + ", slotEmpty=" + String.valueOf(this.getSlotEmpty()) + ", slotNameChangePermissions=" + String.valueOf(this.getSlotNameChangePermissions()) + ", slotDescriptionChangePermissions=" + String.valueOf(this.getSlotDescriptionChangePermissions()) + ", slotNameChanged=" + String.valueOf(this.getSlotNameChanged()) + ", slotDescriptionChanged=" + String.valueOf(this.getSlotDescriptionChanged()) + ", slotDeleted=" + String.valueOf(this.getSlotDeleted()) + ", multiAbilityUsed=" + String.valueOf(this.getMultiAbilityUsed());
    }
}
