// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.configuration.modern;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.HashMap;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import com.projectkorra.projectkorra.CanBendResultType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class CanBendConfiguration
{
    private Map<CanBendResultType, ComponentWrapper> types;
    
    @Generated
    public CanBendConfiguration() {
        this.types = new HashMap<CanBendResultType, ComponentWrapper>();
        for (final CanBendResultType canBendResultType : CanBendResultType.values()) {
            this.types.put(canBendResultType, new ComponentWrapper((Component)LegacyComponentSerializer.legacySection().deserialize(canBendResultType.getReason())));
        }
    }
    
    @Generated
    public Map<CanBendResultType, ComponentWrapper> getTypes() {
        return this.types;
    }
    
    @Generated
    public void setTypes(final Map<CanBendResultType, ComponentWrapper> types) {
        this.types = types;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CanBendConfiguration)) {
            return false;
        }
        final CanBendConfiguration other = (CanBendConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$types = this.getTypes();
        final Object other$types = other.getTypes();
        if (this$types == null) {
            if (other$types == null) {
                return true;
            }
        }
        else if (this$types.equals(other$types)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof CanBendConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $types = this.getTypes();
        result = result * 59 + (($types == null) ? 43 : $types.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CanBendConfiguration(types=" + String.valueOf(this.getTypes());
    }
}
