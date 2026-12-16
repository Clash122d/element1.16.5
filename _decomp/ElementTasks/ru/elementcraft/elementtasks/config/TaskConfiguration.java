// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class TaskConfiguration
{
    private ComponentWrapper displayName;
    private int maxProgress;
    private ItemConfiguration icon;
    private ItemConfiguration iconCompleted;
    
    @Generated
    public ComponentWrapper getDisplayName() {
        return this.displayName;
    }
    
    @Generated
    public int getMaxProgress() {
        return this.maxProgress;
    }
    
    @Generated
    public ItemConfiguration getIcon() {
        return this.icon;
    }
    
    @Generated
    public ItemConfiguration getIconCompleted() {
        return this.iconCompleted;
    }
    
    @Generated
    public void setDisplayName(final ComponentWrapper displayName) {
        this.displayName = displayName;
    }
    
    @Generated
    public void setMaxProgress(final int maxProgress) {
        this.maxProgress = maxProgress;
    }
    
    @Generated
    public void setIcon(final ItemConfiguration icon) {
        this.icon = icon;
    }
    
    @Generated
    public void setIconCompleted(final ItemConfiguration iconCompleted) {
        this.iconCompleted = iconCompleted;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TaskConfiguration)) {
            return false;
        }
        final TaskConfiguration other = (TaskConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getMaxProgress() != other.getMaxProgress()) {
            return false;
        }
        final Object this$displayName = this.getDisplayName();
        final Object other$displayName = other.getDisplayName();
        Label_0078: {
            if (this$displayName == null) {
                if (other$displayName == null) {
                    break Label_0078;
                }
            }
            else if (this$displayName.equals(other$displayName)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$icon = this.getIcon();
        final Object other$icon = other.getIcon();
        Label_0115: {
            if (this$icon == null) {
                if (other$icon == null) {
                    break Label_0115;
                }
            }
            else if (this$icon.equals(other$icon)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$iconCompleted = this.getIconCompleted();
        final Object other$iconCompleted = other.getIconCompleted();
        if (this$iconCompleted == null) {
            if (other$iconCompleted == null) {
                return true;
            }
        }
        else if (this$iconCompleted.equals(other$iconCompleted)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TaskConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getMaxProgress();
        final Object $displayName = this.getDisplayName();
        result = result * 59 + (($displayName == null) ? 43 : $displayName.hashCode());
        final Object $icon = this.getIcon();
        result = result * 59 + (($icon == null) ? 43 : $icon.hashCode());
        final Object $iconCompleted = this.getIconCompleted();
        result = result * 59 + (($iconCompleted == null) ? 43 : $iconCompleted.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TaskConfiguration(displayName=" + String.valueOf(this.getDisplayName()) + ", maxProgress=" + this.getMaxProgress() + ", icon=" + String.valueOf(this.getIcon()) + ", iconCompleted=" + String.valueOf(this.getIconCompleted());
    }
    
    @Generated
    public TaskConfiguration() {
    }
    
    @Generated
    public TaskConfiguration(final ComponentWrapper displayName, final int maxProgress, final ItemConfiguration icon, final ItemConfiguration iconCompleted) {
        this.displayName = displayName;
        this.maxProgress = maxProgress;
        this.icon = icon;
        this.iconCompleted = iconCompleted;
    }
}
