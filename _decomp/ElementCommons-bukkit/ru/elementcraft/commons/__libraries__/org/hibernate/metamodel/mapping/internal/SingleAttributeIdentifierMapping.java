// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PropertyBasedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;

public interface SingleAttributeIdentifierMapping extends EntityIdentifierMapping, PropertyBasedMapping, AttributeMapping, AttributeMetadata
{
    PropertyAccess getPropertyAccess();
    
    String getAttributeName();
    
    default String getPartName() {
        return "{id}";
    }
    
    default Generator getGenerator() {
        return null;
    }
    
    default int getStateArrayPosition() {
        return -1;
    }
    
    default AttributeMetadata getAttributeMetadata() {
        return this;
    }
    
    default ManagedMappingType getDeclaringType() {
        return this.findContainingEntityMapping();
    }
    
    default boolean isSelectable() {
        return true;
    }
    
    default boolean isNullable() {
        return false;
    }
    
    default boolean isInsertable() {
        return true;
    }
    
    default boolean isUpdatable() {
        return false;
    }
    
    default boolean isIncludedInDirtyChecking() {
        return false;
    }
    
    default boolean isIncludedInOptimisticLocking() {
        return true;
    }
    
    default MutabilityPlan getMutabilityPlan() {
        return ImmutableMutabilityPlan.INSTANCE;
    }
}
