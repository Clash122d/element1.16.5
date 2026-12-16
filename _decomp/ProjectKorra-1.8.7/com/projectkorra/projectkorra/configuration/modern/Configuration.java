// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.configuration.modern;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Configuration
{
    private CanBendConfiguration canBend;
    
    @Generated
    public Configuration() {
        this.canBend = new CanBendConfiguration();
    }
    
    @Generated
    public CanBendConfiguration getCanBend() {
        return this.canBend;
    }
    
    @Generated
    public void setCanBend(final CanBendConfiguration canBend) {
        this.canBend = canBend;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Configuration)) {
            return false;
        }
        final Configuration other = (Configuration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$canBend = this.getCanBend();
        final Object other$canBend = other.getCanBend();
        if (this$canBend == null) {
            if (other$canBend == null) {
                return true;
            }
        }
        else if (this$canBend.equals(other$canBend)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Configuration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $canBend = this.getCanBend();
        result = result * 59 + (($canBend == null) ? 43 : $canBend.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Configuration(canBend=" + String.valueOf(this.getCanBend());
    }
}
