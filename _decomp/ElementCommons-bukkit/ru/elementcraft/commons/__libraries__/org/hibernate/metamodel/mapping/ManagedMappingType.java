// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;

public interface ManagedMappingType extends MappingType, FetchableContainer
{
    default JavaType<?> getJavaType() {
        return this.getMappedJavaType();
    }
    
    default MappingType getPartMappingType() {
        return this;
    }
    
    int getNumberOfAttributeMappings();
    
    AttributeMapping getAttributeMapping(final int p0);
    
    default AttributeMapping findAttributeMapping(final String name) {
        return null;
    }
    
    AttributeMappingsList getAttributeMappings();
    
    void forEachAttributeMapping(final Consumer<? super AttributeMapping> p0);
    
    default void forEachAttributeMapping(final IndexedConsumer<? super AttributeMapping> consumer) {
        this.getAttributeMappings().indexedForEach(consumer);
    }
    
    Object[] getValues(final Object p0);
    
    default Object getValue(final Object instance, final int position) {
        return this.getAttributeMapping(position).getPropertyAccess().getGetter().get(instance);
    }
    
    void setValues(final Object p0, final Object[] p1);
    
    default void setValue(final Object instance, final int position, final Object value) {
        this.getAttributeMapping(position).getPropertyAccess().getSetter().set(instance, value);
    }
    
    default boolean anyRequiresAggregateColumnWriter() {
        for (int end = this.getNumberOfAttributeMappings(), i = 0; i < end; ++i) {
            final MappingType mappedType = this.getAttributeMapping(i).getMappedType();
            if (mappedType instanceof EmbeddableMappingType && ((EmbeddableMappingType)mappedType).anyRequiresAggregateColumnWriter()) {
                return true;
            }
        }
        return false;
    }
    
    default boolean hasPartitionedSelectionMapping() {
        final AttributeMappingsList attributeMappings = this.getAttributeMappings();
        for (int i = 0; i < attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = attributeMappings.get(i);
            if (attributeMapping.hasPartitionedSelectionMapping()) {
                return true;
            }
        }
        return false;
    }
    
    default boolean isAffectedByEnabledFilters(final Set<ManagedMappingType> visitedTypes, final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKey) {
        if (!visitedTypes.add(this)) {
            return false;
        }
        final AttributeMappingsList attributeMappings = this.getAttributeMappings();
        for (int i = 0; i < attributeMappings.size(); ++i) {
            final AttributeMapping attributeMapping = attributeMappings.get(i);
            final FetchOptions mappedFetchOptions = attributeMapping.getMappedFetchOptions();
            if (mappedFetchOptions.getTiming() == FetchTiming.IMMEDIATE && mappedFetchOptions.getStyle() == FetchStyle.JOIN) {
                if (attributeMapping instanceof PluralAttributeMapping) {
                    final CollectionPersister collectionDescriptor = ((PluralAttributeMapping)attributeMapping).getCollectionDescriptor();
                    if (collectionDescriptor.isAffectedByEnabledFilters(visitedTypes, influencers, onlyApplyForLoadByKey)) {
                        return true;
                    }
                }
                else if (attributeMapping instanceof ToOneAttributeMapping) {
                    final EntityMappingType entityMappingType = ((ToOneAttributeMapping)attributeMapping).getEntityMappingType();
                    if (entityMappingType.isAffectedByEnabledFilters(visitedTypes, influencers, onlyApplyForLoadByKey)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
