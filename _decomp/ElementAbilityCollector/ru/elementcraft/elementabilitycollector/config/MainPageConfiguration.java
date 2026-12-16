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
public class MainPageConfiguration
{
    private ComponentWrapper title;
    private SlotsConfiguration slots;
    private ItemConfiguration edit;
    private ItemConfiguration delete;
    private ItemConfiguration custom;
    private ItemConfiguration exit;
    
    @Generated
    public MainPageConfiguration() {
        this.title = new ComponentWrapper((Component)Component.text("\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0441\u0431\u043e\u0440\u043a\u0443", (TextColor)NamedTextColor.GREEN));
        this.slots = new SlotsConfiguration();
        this.edit = new JavaItemConfigurationBuilder().setDisplayName("\u0420\u0435\u0434\u0430\u043a\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435 \u0441\u0431\u043e\u0440\u043e\u043a").setLore((List)Arrays.asList("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u043c\u0435\u043d\u044e \u0440\u0435\u0434\u0430\u043a\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u044f \u0441\u0431\u043e\u0440\u043e\u043a")).build();
        this.delete = new JavaItemConfigurationBuilder().setDisplayName("\u0423\u0434\u0430\u043b\u0435\u043d\u0438\u0435 \u0441\u0431\u043e\u0440\u043e\u043a").setLore((List)Arrays.asList("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u043c\u0435\u043d\u044e \u0443\u0434\u0430\u043b\u0435\u043d\u0438\u044f \u0441\u0431\u043e\u0440\u043e\u043a")).build();
        this.custom = new JavaItemConfigurationBuilder().setDisplayName("\u0427\u0442\u043e \u0442\u043e \u0441\u0432\u043e\u0435").setLore((List)Arrays.asList("\u041a\u0430\u043a \u0442\u043e \u0442\u0430\u043a")).build();
        this.exit = new JavaItemConfigurationBuilder().setDisplayName("\u0412\u044b\u0439\u0442\u0438 \u0438\u0437 \u043c\u0435\u043d\u044e").setLore((List)Arrays.asList("\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u0434\u0440\u0443\u0433\u043e\u0435 \u043c\u0435\u043d\u044e")).build();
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
    public ItemConfiguration getEdit() {
        return this.edit;
    }
    
    @Generated
    public ItemConfiguration getDelete() {
        return this.delete;
    }
    
    @Generated
    public ItemConfiguration getCustom() {
        return this.custom;
    }
    
    @Generated
    public ItemConfiguration getExit() {
        return this.exit;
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
    public void setEdit(final ItemConfiguration edit) {
        this.edit = edit;
    }
    
    @Generated
    public void setDelete(final ItemConfiguration delete) {
        this.delete = delete;
    }
    
    @Generated
    public void setCustom(final ItemConfiguration custom) {
        this.custom = custom;
    }
    
    @Generated
    public void setExit(final ItemConfiguration exit) {
        this.exit = exit;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MainPageConfiguration)) {
            return false;
        }
        final MainPageConfiguration other = (MainPageConfiguration)o;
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
        final Object this$edit = this.getEdit();
        final Object other$edit = other.getEdit();
        Label_0139: {
            if (this$edit == null) {
                if (other$edit == null) {
                    break Label_0139;
                }
            }
            else if (this$edit.equals(other$edit)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$delete = this.getDelete();
        final Object other$delete = other.getDelete();
        Label_0176: {
            if (this$delete == null) {
                if (other$delete == null) {
                    break Label_0176;
                }
            }
            else if (this$delete.equals(other$delete)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$custom = this.getCustom();
        final Object other$custom = other.getCustom();
        Label_0213: {
            if (this$custom == null) {
                if (other$custom == null) {
                    break Label_0213;
                }
            }
            else if (this$custom.equals(other$custom)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$exit = this.getExit();
        final Object other$exit = other.getExit();
        if (this$exit == null) {
            if (other$exit == null) {
                return true;
            }
        }
        else if (this$exit.equals(other$exit)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MainPageConfiguration;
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
        final Object $edit = this.getEdit();
        result = result * 59 + (($edit == null) ? 43 : $edit.hashCode());
        final Object $delete = this.getDelete();
        result = result * 59 + (($delete == null) ? 43 : $delete.hashCode());
        final Object $custom = this.getCustom();
        result = result * 59 + (($custom == null) ? 43 : $custom.hashCode());
        final Object $exit = this.getExit();
        result = result * 59 + (($exit == null) ? 43 : $exit.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MainPageConfiguration(title=" + String.valueOf(this.getTitle()) + ", slots=" + String.valueOf(this.getSlots()) + ", edit=" + String.valueOf(this.getEdit()) + ", delete=" + String.valueOf(this.getDelete()) + ", custom=" + String.valueOf(this.getCustom()) + ", exit=" + String.valueOf(this.getExit());
    }
}
