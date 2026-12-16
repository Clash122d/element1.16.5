// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.modifier;

public enum UpgradeBooleanModifier implements UpgradeModifier<Boolean>
{
    True(Boolean.valueOf(true)), 
    False(Boolean.valueOf(false));
    
    private Boolean value;
    
    private UpgradeBooleanModifier(final Boolean b) {
        this.value = b;
    }
    
    public boolean getBoolean() {
        return this.value;
    }
    
    @Override
    public Boolean getValue() {
        return this.value;
    }
    
    @Override
    public Boolean modify(final Boolean value) {
        return this.value;
    }
    
    @Override
    public String toString() {
        return "{" + this.name() + '}';
    }
}
