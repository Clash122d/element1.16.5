// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class AdvancedMenuTemplate
{
    private MenuTemplate menuTemplate;
    private Map<Character, Map<String, ItemConfiguration>> advancedItemTemplate;
    
    @Generated
    public MenuTemplate getMenuTemplate() {
        return this.menuTemplate;
    }
    
    @Generated
    public Map<Character, Map<String, ItemConfiguration>> getAdvancedItemTemplate() {
        return this.advancedItemTemplate;
    }
    
    @Generated
    public void setMenuTemplate(final MenuTemplate menuTemplate) {
        this.menuTemplate = menuTemplate;
    }
    
    @Generated
    public void setAdvancedItemTemplate(final Map<Character, Map<String, ItemConfiguration>> advancedItemTemplate) {
        this.advancedItemTemplate = advancedItemTemplate;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AdvancedMenuTemplate)) {
            return false;
        }
        final AdvancedMenuTemplate other = (AdvancedMenuTemplate)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$menuTemplate = this.getMenuTemplate();
        final Object other$menuTemplate = other.getMenuTemplate();
        Label_0065: {
            if (this$menuTemplate == null) {
                if (other$menuTemplate == null) {
                    break Label_0065;
                }
            }
            else if (this$menuTemplate.equals(other$menuTemplate)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$advancedItemTemplate = this.getAdvancedItemTemplate();
        final Object other$advancedItemTemplate = other.getAdvancedItemTemplate();
        if (this$advancedItemTemplate == null) {
            if (other$advancedItemTemplate == null) {
                return true;
            }
        }
        else if (this$advancedItemTemplate.equals(other$advancedItemTemplate)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AdvancedMenuTemplate;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $menuTemplate = this.getMenuTemplate();
        result = result * 59 + (($menuTemplate == null) ? 43 : $menuTemplate.hashCode());
        final Object $advancedItemTemplate = this.getAdvancedItemTemplate();
        result = result * 59 + (($advancedItemTemplate == null) ? 43 : $advancedItemTemplate.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AdvancedMenuTemplate(menuTemplate=" + String.valueOf(this.getMenuTemplate()) + ", advancedItemTemplate=" + String.valueOf(this.getAdvancedItemTemplate());
    }
    
    @Generated
    public AdvancedMenuTemplate() {
    }
    
    @Generated
    public AdvancedMenuTemplate(final MenuTemplate menuTemplate, final Map<Character, Map<String, ItemConfiguration>> advancedItemTemplate) {
        this.menuTemplate = menuTemplate;
        this.advancedItemTemplate = advancedItemTemplate;
    }
}
