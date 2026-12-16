// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel;

import java.util.Set;

public interface Metamodel
{
     <X> EntityType<X> entity(final Class<X> p0);
    
     <X> ManagedType<X> managedType(final Class<X> p0);
    
     <X> EmbeddableType<X> embeddable(final Class<X> p0);
    
    Set<ManagedType<?>> getManagedTypes();
    
    Set<EntityType<?>> getEntities();
    
    Set<EmbeddableType<?>> getEmbeddables();
}
