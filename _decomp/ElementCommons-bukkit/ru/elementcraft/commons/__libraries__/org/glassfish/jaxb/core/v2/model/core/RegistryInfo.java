// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core;

import java.util.Set;

public interface RegistryInfo<T, C>
{
    Set<TypeInfo<T, C>> getReferences();
    
    C getClazz();
}
