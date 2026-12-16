// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;

public final class CooldownModifier
{
    private final String name;
    private final long until;
    private final double value;
    
    @Generated
    public CooldownModifier(final String name, final long until, final double value) {
        this.name = name;
        this.until = until;
        this.value = value;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public long getUntil() {
        return this.until;
    }
    
    @Generated
    public double getValue() {
        return this.value;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CooldownModifier)) {
            return false;
        }
        final CooldownModifier other = (CooldownModifier)o;
        if (this.getUntil() != other.getUntil()) {
            return false;
        }
        if (Double.compare(this.getValue(), other.getValue()) != 0) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        if (this$name == null) {
            if (other$name == null) {
                return true;
            }
        }
        else if (this$name.equals(other$name)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $until = this.getUntil();
        result = result * 59 + (int)($until >>> 32 ^ $until);
        final long $value = Double.doubleToLongBits(this.getValue());
        result = result * 59 + (int)($value >>> 32 ^ $value);
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CooldownModifier(name=" + this.getName() + ", until=" + this.getUntil() + ", value=" + this.getValue();
    }
}
