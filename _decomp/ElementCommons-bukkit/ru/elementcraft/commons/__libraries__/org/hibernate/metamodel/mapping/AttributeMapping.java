// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlanExposer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DatabaseSnapshotContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface AttributeMapping extends OwnedValuedModelPart, Fetchable, DatabaseSnapshotContributor, PropertyBasedMapping, MutabilityPlanExposer
{
    String getAttributeName();
    
    default String getPartName() {
        return this.getAttributeName();
    }
    
    int getStateArrayPosition();
    
    AttributeMetadata getAttributeMetadata();
    
    ManagedMappingType getDeclaringType();
    
    PropertyAccess getPropertyAccess();
    
    default Object getValue(final Object container) {
        return this.getDeclaringType().getValue(container, this.getStateArrayPosition());
    }
    
    default void setValue(final Object container, final Object value) {
        this.getDeclaringType().setValue(container, this.getStateArrayPosition(), value);
    }
    
    Generator getGenerator();
    
    default EntityMappingType findContainingEntityMapping() {
        return this.getDeclaringType().findContainingEntityMapping();
    }
    
    default MutabilityPlan<?> getExposedMutabilityPlan() {
        return this.getAttributeMetadata().getMutabilityPlan();
    }
    
    default int compare(final Object value1, final Object value2) {
        return this.getJavaType().getComparator().compare(value1, value2);
    }
    
    default AttributeMapping asAttributeMapping() {
        return this;
    }
    
    default PluralAttributeMapping asPluralAttributeMapping() {
        return null;
    }
    
    default boolean isPluralAttributeMapping() {
        return false;
    }
    
    default EmbeddedAttributeMapping asEmbeddedAttributeMapping() {
        return null;
    }
    
    default boolean isEmbeddedAttributeMapping() {
        return false;
    }
}
