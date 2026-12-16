// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementplayerdonate.config;

import lombok.Generated;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class DonateConfiguration
{
    private Map<String, ComponentWrapper> allowedGroups;
    
    @Generated
    public DonateConfiguration() {
        this.allowedGroups = Map.of("water", new ComponentWrapper((Component)Component.text("\u0412\u043e\u0434\u0430", (TextColor)NamedTextColor.GOLD)), "lava", new ComponentWrapper((Component)Component.text("\u041b\u0430\u0432\u0430", (TextColor)NamedTextColor.GOLD)));
    }
    
    @Generated
    public Map<String, ComponentWrapper> getAllowedGroups() {
        return this.allowedGroups;
    }
    
    @Generated
    public void setAllowedGroups(final Map<String, ComponentWrapper> allowedGroups) {
        this.allowedGroups = allowedGroups;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DonateConfiguration)) {
            return false;
        }
        final DonateConfiguration other = (DonateConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$allowedGroups = this.getAllowedGroups();
        final Object other$allowedGroups = other.getAllowedGroups();
        if (this$allowedGroups == null) {
            if (other$allowedGroups == null) {
                return true;
            }
        }
        else if (this$allowedGroups.equals(other$allowedGroups)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof DonateConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $allowedGroups = this.getAllowedGroups();
        result = result * 59 + (($allowedGroups == null) ? 43 : $allowedGroups.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DonateConfiguration(allowedGroups=" + String.valueOf(this.getAllowedGroups());
    }
}
