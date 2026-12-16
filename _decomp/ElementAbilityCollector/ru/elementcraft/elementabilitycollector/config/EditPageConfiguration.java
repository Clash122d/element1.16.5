// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.config;

import lombok.Generated;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.java.JavaItemConfigurationBuilder;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class EditPageConfiguration
{
    private ComponentWrapper title;
    private SlotsConfiguration slots;
    private final ItemConfiguration back;
    
    @Generated
    public EditPageConfiguration() {
        this.title = new ComponentWrapper((Component)Component.text("\u0418\u0437\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0441\u0431\u043e\u0440\u043a\u0438", (TextColor)NamedTextColor.RED));
        this.slots = new SlotsConfiguration();
        this.back = new JavaItemConfigurationBuilder().setDisplayName("\u0412\u0435\u0440\u043d\u0443\u0442\u044c\u0441\u044f \u043e\u0431\u0440\u0430\u0442\u043d\u043e").setLore((List)Arrays.asList("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0432\u0435\u0440\u043d\u0443\u0442\u044c\u0441\u044f \u043e\u0431\u0440\u0430\u0442\u043d\u043e")).build();
    }
    
    @Generated
    public ComponentWrapper getTitle() {
        return this.title;
    }
    
    @Generated
    public SlotsConfiguration getSlots() {
        return this.slots;
    }
    
    @Generated
    public ItemConfiguration getBack() {
        return this.back;
    }
    
    @Generated
    public void setTitle(final ComponentWrapper title) {
        this.title = title;
    }
    
    @Generated
    public void setSlots(final SlotsConfiguration slots) {
        this.slots = slots;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EditPageConfiguration)) {
            return false;
        }
        final EditPageConfiguration other = (EditPageConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$title = this.getTitle();
        final Object other$title = other.getTitle();
        Label_0065: {
            if (this$title == null) {
                if (other$title == null) {
                    break Label_0065;
                }
            }
            else if (this$title.equals(other$title)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$slots = this.getSlots();
        final Object other$slots = other.getSlots();
        Label_0102: {
            if (this$slots == null) {
                if (other$slots == null) {
                    break Label_0102;
                }
            }
            else if (this$slots.equals(other$slots)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$back = this.getBack();
        final Object other$back = other.getBack();
        if (this$back == null) {
            if (other$back == null) {
                return true;
            }
        }
        else if (this$back.equals(other$back)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof EditPageConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $title = this.getTitle();
        result = result * 59 + (($title == null) ? 43 : $title.hashCode());
        final Object $slots = this.getSlots();
        result = result * 59 + (($slots == null) ? 43 : $slots.hashCode());
        final Object $back = this.getBack();
        result = result * 59 + (($back == null) ? 43 : $back.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "EditPageConfiguration(title=" + String.valueOf(this.getTitle()) + ", slots=" + String.valueOf(this.getSlots()) + ", back=" + String.valueOf(this.getBack());
    }
}
