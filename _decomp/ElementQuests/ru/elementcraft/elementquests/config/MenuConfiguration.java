// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config;

import lombok.Generated;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MenuConfiguration
{
    private Map<String, MenuTemplate> templates;
    
    @Generated
    public MenuConfiguration() {
        this.templates = Map.of("guru-pathik", new MenuTemplate("", (List)List.of(". . . . . . . . .", ". . . . . . . . .", ". . Q . . . . . .", ". . . . . . . . .", ". . . . . . . . ."), (Map)Map.of(), (Map)Map.of()), "piandao", new MenuTemplate("", (List)List.of(". . . . . . . . .", ". . . . . . . . .", ". . Q . . . . . .", ". . . . . . . . .", ". . . . . . . . ."), (Map)Map.of(), (Map)Map.of()), "june", new MenuTemplate("", (List)List.of(". . . . . . . . .", ". . . . . . . . .", ". . Q . . . . . .", ". . . . . . . . .", ". . . . . . . . ."), (Map)Map.of(), (Map)Map.of()));
    }
    
    @Generated
    public Map<String, MenuTemplate> getTemplates() {
        return this.templates;
    }
    
    @Generated
    public void setTemplates(final Map<String, MenuTemplate> templates) {
        this.templates = templates;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MenuConfiguration)) {
            return false;
        }
        final MenuConfiguration other = (MenuConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$templates = this.getTemplates();
        final Object other$templates = other.getTemplates();
        if (this$templates == null) {
            if (other$templates == null) {
                return true;
            }
        }
        else if (this$templates.equals(other$templates)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MenuConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $templates = this.getTemplates();
        result = result * 59 + (($templates == null) ? 43 : $templates.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MenuConfiguration(templates=" + String.valueOf(this.getTemplates());
    }
}
