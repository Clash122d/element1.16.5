// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import lombok.Generated;
import java.util.HashMap;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Map;

public class StoredBendingPlayer
{
    private boolean toggled;
    private boolean tremorSense;
    private boolean illumination;
    private Map<Class<? extends CoreAbility>, Boolean> toggledPassives;
    
    @Generated
    public StoredBendingPlayer() {
        this.toggled = true;
        this.tremorSense = true;
        this.illumination = true;
        this.toggledPassives = new HashMap<Class<? extends CoreAbility>, Boolean>();
    }
    
    @Generated
    public boolean isToggled() {
        return this.toggled;
    }
    
    @Generated
    public boolean isTremorSense() {
        return this.tremorSense;
    }
    
    @Generated
    public boolean isIllumination() {
        return this.illumination;
    }
    
    @Generated
    public Map<Class<? extends CoreAbility>, Boolean> getToggledPassives() {
        return this.toggledPassives;
    }
    
    @Generated
    public void setToggled(final boolean toggled) {
        this.toggled = toggled;
    }
    
    @Generated
    public void setTremorSense(final boolean tremorSense) {
        this.tremorSense = tremorSense;
    }
    
    @Generated
    public void setIllumination(final boolean illumination) {
        this.illumination = illumination;
    }
    
    @Generated
    public void setToggledPassives(final Map<Class<? extends CoreAbility>, Boolean> toggledPassives) {
        this.toggledPassives = toggledPassives;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StoredBendingPlayer)) {
            return false;
        }
        final StoredBendingPlayer other = (StoredBendingPlayer)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isToggled() != other.isToggled()) {
            return false;
        }
        if (this.isTremorSense() != other.isTremorSense()) {
            return false;
        }
        if (this.isIllumination() != other.isIllumination()) {
            return false;
        }
        final Object this$toggledPassives = this.getToggledPassives();
        final Object other$toggledPassives = other.getToggledPassives();
        if (this$toggledPassives == null) {
            if (other$toggledPassives == null) {
                return true;
            }
        }
        else if (this$toggledPassives.equals(other$toggledPassives)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof StoredBendingPlayer;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isToggled() ? 79 : 97);
        result = result * 59 + (this.isTremorSense() ? 79 : 97);
        result = result * 59 + (this.isIllumination() ? 79 : 97);
        final Object $toggledPassives = this.getToggledPassives();
        result = result * 59 + (($toggledPassives == null) ? 43 : $toggledPassives.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "StoredBendingPlayer(toggled=" + this.isToggled() + ", tremorSense=" + this.isTremorSense() + ", illumination=" + this.isIllumination() + ", toggledPassives=" + String.valueOf(this.getToggledPassives());
    }
}
