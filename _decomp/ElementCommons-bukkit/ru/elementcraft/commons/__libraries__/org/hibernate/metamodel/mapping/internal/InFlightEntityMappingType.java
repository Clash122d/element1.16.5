// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public interface InFlightEntityMappingType extends EntityMappingType
{
    default void linkWithSuperType(final MappingModelCreationProcess creationProcess) {
    }
    
    default void linkWithSubType(final EntityMappingType sub, final MappingModelCreationProcess creationProcess) {
    }
    
    default void prepareMappingModel(final MappingModelCreationProcess creationProcess) {
    }
}
