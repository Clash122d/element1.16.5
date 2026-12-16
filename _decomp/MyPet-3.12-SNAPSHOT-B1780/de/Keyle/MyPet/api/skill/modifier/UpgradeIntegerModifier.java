// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.modifier;

import java.math.BigDecimal;

public class UpgradeIntegerModifier implements UpgradeModifier<Integer>
{
    Integer value;
    UpgradeNumberModifier.Type type;
    
    public UpgradeIntegerModifier(final Integer value, final UpgradeNumberModifier.Type type) {
        this.value = value;
        this.type = type;
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    public UpgradeNumberModifier.Type getType() {
        return this.type;
    }
    
    @Override
    public Integer modify(final Integer n) {
        switch (this.type) {
            case Add: {
                return new BigDecimal(n.toString()).add(new BigDecimal(this.value.toString())).intValue();
            }
            case Subtract: {
                return new BigDecimal(n.toString()).subtract(new BigDecimal(this.value.toString())).intValue();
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
}
