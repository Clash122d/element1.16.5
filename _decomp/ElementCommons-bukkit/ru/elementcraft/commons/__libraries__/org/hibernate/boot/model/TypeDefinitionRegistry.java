// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;

public interface TypeDefinitionRegistry
{
    TypeDefinition resolve(final String p0);
    
    TypeDefinition resolveAutoApplied(final BasicJavaType<?> p0);
    
    TypeDefinitionRegistry register(final TypeDefinition p0);
    
    TypeDefinitionRegistry register(final TypeDefinition p0, final DuplicationStrategy p1);
    
    Map<String, TypeDefinition> copyRegistrationMap();
    
    public enum DuplicationStrategy
    {
        KEEP, 
        OVERWRITE, 
        DISALLOW;
    }
}
