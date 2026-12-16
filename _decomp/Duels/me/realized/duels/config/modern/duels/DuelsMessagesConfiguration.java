// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.config.modern.duels;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.HashMap;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import me.realized.duels.hook.hooks.custom.ProjectKorraHook;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class DuelsMessagesConfiguration
{
    private Map<ProjectKorraHook.DuelsCanBendType, ComponentWrapper> canBendTypes;
    
    @Generated
    public DuelsMessagesConfiguration() {
        this.canBendTypes = new HashMap<ProjectKorraHook.DuelsCanBendType, ComponentWrapper>();
        for (final ProjectKorraHook.DuelsCanBendType canBendResultType : ProjectKorraHook.DuelsCanBendType.values()) {
            this.canBendTypes.put(canBendResultType, new ComponentWrapper((Component)LegacyComponentSerializer.legacySection().deserialize(canBendResultType.getReason())));
        }
    }
    
    @Generated
    public Map<ProjectKorraHook.DuelsCanBendType, ComponentWrapper> getCanBendTypes() {
        return this.canBendTypes;
    }
    
    @Generated
    public void setCanBendTypes(final Map<ProjectKorraHook.DuelsCanBendType, ComponentWrapper> canBendTypes) {
        this.canBendTypes = canBendTypes;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DuelsMessagesConfiguration)) {
            return false;
        }
        final DuelsMessagesConfiguration other = (DuelsMessagesConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$canBendTypes = this.getCanBendTypes();
        final Object other$canBendTypes = other.getCanBendTypes();
        if (this$canBendTypes == null) {
            if (other$canBendTypes == null) {
                return true;
            }
        }
        else if (this$canBendTypes.equals(other$canBendTypes)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof DuelsMessagesConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $canBendTypes = this.getCanBendTypes();
        result = result * 59 + (($canBendTypes == null) ? 43 : $canBendTypes.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "DuelsMessagesConfiguration(canBendTypes=" + String.valueOf(this.getCanBendTypes());
    }
}
