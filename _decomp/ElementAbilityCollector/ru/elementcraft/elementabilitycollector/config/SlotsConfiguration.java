// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.config;

import lombok.Generated;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.java.JavaItemConfigurationBuilder;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class SlotsConfiguration
{
    private ItemConfiguration fillSlot;
    private ItemConfiguration emptySlot;
    private ItemConfiguration lockedSlot;
    
    @Generated
    public SlotsConfiguration() {
        this.fillSlot = new JavaItemConfigurationBuilder().setDisplayName("\u0417\u0430\u043d\u044f\u0442\u0430\u044f \u0441\u0431\u043e\u0440\u043a\u0430 %id%").setLore((List)Arrays.asList("\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435: %name%", "\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435: %description%", "\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043f\u0440\u0438\u043c\u0435\u043d\u0438\u0442\u044c \u0441\u0431\u043e\u0440\u043a\u0443", "%ability-1%", "%ability-2%", "%ability-3%", "%ability-4%", "%ability-5%", "%ability-6%", "%ability-7%", "%ability-8%", "%ability-9%")).build();
        this.emptySlot = new JavaItemConfigurationBuilder().setDisplayName("\u0421\u0432\u043e\u0431\u043e\u0434\u043d\u0430\u044f \u0441\u0431\u043e\u0440\u043a\u0430 %id%").build();
        this.lockedSlot = new JavaItemConfigurationBuilder().setDisplayName("\u0417\u0430\u0431\u043b\u043e\u043a\u0438\u0440\u043e\u0432\u0430\u043d\u043d\u0430\u044f \u0441\u0431\u043e\u0440\u043a\u0430 %id%").build();
    }
    
    @Generated
    public ItemConfiguration getFillSlot() {
        return this.fillSlot;
    }
    
    @Generated
    public ItemConfiguration getEmptySlot() {
        return this.emptySlot;
    }
    
    @Generated
    public ItemConfiguration getLockedSlot() {
        return this.lockedSlot;
    }
    
    @Generated
    public void setFillSlot(final ItemConfiguration fillSlot) {
        this.fillSlot = fillSlot;
    }
    
    @Generated
    public void setEmptySlot(final ItemConfiguration emptySlot) {
        this.emptySlot = emptySlot;
    }
    
    @Generated
    public void setLockedSlot(final ItemConfiguration lockedSlot) {
        this.lockedSlot = lockedSlot;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SlotsConfiguration)) {
            return false;
        }
        final SlotsConfiguration other = (SlotsConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$fillSlot = this.getFillSlot();
        final Object other$fillSlot = other.getFillSlot();
        Label_0065: {
            if (this$fillSlot == null) {
                if (other$fillSlot == null) {
                    break Label_0065;
                }
            }
            else if (this$fillSlot.equals(other$fillSlot)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$emptySlot = this.getEmptySlot();
        final Object other$emptySlot = other.getEmptySlot();
        Label_0102: {
            if (this$emptySlot == null) {
                if (other$emptySlot == null) {
                    break Label_0102;
                }
            }
            else if (this$emptySlot.equals(other$emptySlot)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$lockedSlot = this.getLockedSlot();
        final Object other$lockedSlot = other.getLockedSlot();
        if (this$lockedSlot == null) {
            if (other$lockedSlot == null) {
                return true;
            }
        }
        else if (this$lockedSlot.equals(other$lockedSlot)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof SlotsConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $fillSlot = this.getFillSlot();
        result = result * 59 + (($fillSlot == null) ? 43 : $fillSlot.hashCode());
        final Object $emptySlot = this.getEmptySlot();
        result = result * 59 + (($emptySlot == null) ? 43 : $emptySlot.hashCode());
        final Object $lockedSlot = this.getLockedSlot();
        result = result * 59 + (($lockedSlot == null) ? 43 : $lockedSlot.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "SlotsConfiguration(fillSlot=" + String.valueOf(this.getFillSlot()) + ", emptySlot=" + String.valueOf(this.getEmptySlot()) + ", lockedSlot=" + String.valueOf(this.getLockedSlot());
    }
}
