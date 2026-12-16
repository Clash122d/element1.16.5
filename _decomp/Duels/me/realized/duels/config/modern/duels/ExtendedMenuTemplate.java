// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.duels;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class ExtendedMenuTemplate
{
    private MenuTemplate template;
    private Map<Character, Map<String, ItemConfiguration>> extendedItems;
    
    @Generated
    public MenuTemplate getTemplate() {
        return this.template;
    }
    
    @Generated
    public Map<Character, Map<String, ItemConfiguration>> getExtendedItems() {
        return this.extendedItems;
    }
    
    @Generated
    public void setTemplate(final MenuTemplate template) {
        this.template = template;
    }
    
    @Generated
    public void setExtendedItems(final Map<Character, Map<String, ItemConfiguration>> extendedItems) {
        this.extendedItems = extendedItems;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExtendedMenuTemplate)) {
            return false;
        }
        final ExtendedMenuTemplate other = (ExtendedMenuTemplate)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$template = this.getTemplate();
        final Object other$template = other.getTemplate();
        Label_0065: {
            if (this$template == null) {
                if (other$template == null) {
                    break Label_0065;
                }
            }
            else if (this$template.equals(other$template)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$extendedItems = this.getExtendedItems();
        final Object other$extendedItems = other.getExtendedItems();
        if (this$extendedItems == null) {
            if (other$extendedItems == null) {
                return true;
            }
        }
        else if (this$extendedItems.equals(other$extendedItems)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof ExtendedMenuTemplate;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $template = this.getTemplate();
        result = result * 59 + (($template == null) ? 43 : $template.hashCode());
        final Object $extendedItems = this.getExtendedItems();
        result = result * 59 + (($extendedItems == null) ? 43 : $extendedItems.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ExtendedMenuTemplate(template=" + String.valueOf(this.getTemplate()) + ", extendedItems=" + String.valueOf(this.getExtendedItems());
    }
    
    @Generated
    public ExtendedMenuTemplate() {
    }
    
    @Generated
    public ExtendedMenuTemplate(final MenuTemplate template, final Map<Character, Map<String, ItemConfiguration>> extendedItems) {
        this.template = template;
        this.extendedItems = extendedItems;
    }
}
