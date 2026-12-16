// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class WrappedItemConfiguration
{
    private ItemConfiguration item;
    private boolean ignoreMeta;
    
    @Generated
    public ItemConfiguration getItem() {
        return this.item;
    }
    
    @Generated
    public boolean isIgnoreMeta() {
        return this.ignoreMeta;
    }
    
    @Generated
    public void setItem(final ItemConfiguration item) {
        this.item = item;
    }
    
    @Generated
    public void setIgnoreMeta(final boolean ignoreMeta) {
        this.ignoreMeta = ignoreMeta;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WrappedItemConfiguration)) {
            return false;
        }
        final WrappedItemConfiguration other = (WrappedItemConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isIgnoreMeta() != other.isIgnoreMeta()) {
            return false;
        }
        final Object this$item = this.getItem();
        final Object other$item = other.getItem();
        if (this$item == null) {
            if (other$item == null) {
                return true;
            }
        }
        else if (this$item.equals(other$item)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof WrappedItemConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isIgnoreMeta() ? 79 : 97);
        final Object $item = this.getItem();
        result = result * 59 + (($item == null) ? 43 : $item.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "WrappedItemConfiguration(item=" + String.valueOf(this.getItem()) + ", ignoreMeta=" + this.isIgnoreMeta();
    }
    
    @Generated
    public WrappedItemConfiguration(final ItemConfiguration item, final boolean ignoreMeta) {
        this.item = item;
        this.ignoreMeta = ignoreMeta;
    }
    
    @Generated
    public WrappedItemConfiguration() {
    }
}
