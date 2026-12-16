// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.modifier;

public interface UpgradeModifier<T>
{
    T getValue();
    
    T modify(final T p0);
}
