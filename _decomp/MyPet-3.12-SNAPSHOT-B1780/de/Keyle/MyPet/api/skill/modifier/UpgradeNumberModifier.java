// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.modifier;

import java.math.BigDecimal;

public class UpgradeNumberModifier implements UpgradeModifier<Number>
{
    Number value;
    Type type;
    
    public UpgradeNumberModifier(final Number value, final Type type) {
        this.value = value;
        this.type = type;
    }
    
    @Override
    public Number getValue() {
        return this.value;
    }
    
    public Type getType() {
        return this.type;
    }
    
    @Override
    public Number modify(final Number n) {
        switch (this.type.ordinal()) {
            case 0: {
                return new BigDecimal(n.toString()).add(new BigDecimal(this.value.toString()));
            }
            case 1: {
                return new BigDecimal(n.toString()).subtract(new BigDecimal(this.value.toString()));
            }
            default: {
                return this.value;
            }
        }
    }
    
    public Number invert(final Number n) {
        switch (this.type.ordinal()) {
            case 0: {
                return new BigDecimal(n.toString()).subtract(new BigDecimal(this.value.toString()));
            }
            case 1: {
                return new BigDecimal(n.toString()).add(new BigDecimal(this.value.toString()));
            }
            default: {
                return this.value;
            }
        }
    }
    
    @Override
    public String toString() {
        return "{" + this.type.name() + ": " + this.value + '}';
    }
    
    public enum Type
    {
        Add, 
        Subtract;
    }
}
