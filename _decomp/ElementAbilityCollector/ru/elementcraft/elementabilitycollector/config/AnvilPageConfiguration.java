// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.config;

import lombok.Generated;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.java.JavaItemConfigurationBuilder;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class AnvilPageConfiguration
{
    private ComponentWrapper title;
    private ItemConfiguration left;
    
    @Generated
    public AnvilPageConfiguration() {
        this.title = new ComponentWrapper((Component)Component.text("&6\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u0442\u0435\u043a\u0441\u0442 \u0434\u043b\u044f \u043f\u0435\u0440\u0435\u0438\u043c\u0435\u043d\u043e\u0432\u0430\u043d\u0438\u044f"));
        this.left = new JavaItemConfigurationBuilder().setLore((List)Arrays.asList("\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435: &name%", "\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435: %description%", "\u041a\u043b\u0438\u043a\u043d\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0434\u0438\u0442\u044c \u043f\u0435\u0440\u0435\u0438\u043c\u0435\u043d\u043e\u0432\u044b\u0432\u0430\u043d\u0438\u0435.")).build();
    }
    
    @Generated
    public ComponentWrapper getTitle() {
        return this.title;
    }
    
    @Generated
    public ItemConfiguration getLeft() {
        return this.left;
    }
    
    @Generated
    public void setTitle(final ComponentWrapper title) {
        this.title = title;
    }
    
    @Generated
    public void setLeft(final ItemConfiguration left) {
        this.left = left;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AnvilPageConfiguration)) {
            return false;
        }
        final AnvilPageConfiguration other = (AnvilPageConfiguration)o;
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
        final Object this$left = this.getLeft();
        final Object other$left = other.getLeft();
        if (this$left == null) {
            if (other$left == null) {
                return true;
            }
        }
        else if (this$left.equals(other$left)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AnvilPageConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $title = this.getTitle();
        result = result * 59 + (($title == null) ? 43 : $title.hashCode());
        final Object $left = this.getLeft();
        result = result * 59 + (($left == null) ? 43 : $left.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AnvilPageConfiguration(title=" + String.valueOf(this.getTitle()) + ", left=" + String.valueOf(this.getLeft());
    }
}
