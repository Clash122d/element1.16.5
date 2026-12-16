// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.modifier;

public class UpgradeEnumModifier<T extends Enum> implements UpgradeModifier<T>
{
    T value;
    
    public UpgradeEnumModifier(final T value) {
        this.value = value;
    }
    
    @Override
    public T getValue() {
        return this.value;
    }
    
    @Override
    public T modify(final T value) {
        return this.value;
    }
    
    @Override
    public String toString() {
        return "{" + this.value.name() + '}';
    }
}
