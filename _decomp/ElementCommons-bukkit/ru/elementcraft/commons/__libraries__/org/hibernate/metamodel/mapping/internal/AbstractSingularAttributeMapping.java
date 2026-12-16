// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;

public abstract class AbstractSingularAttributeMapping extends AbstractStateArrayContributorMapping implements SingularAttributeMapping
{
    public AbstractSingularAttributeMapping(final String name, final int stateArrayPosition, final int fetchableIndex, final AttributeMetadata attributeMetadata, final FetchOptions mappedFetchOptions, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        super(name, attributeMetadata, mappedFetchOptions, stateArrayPosition, fetchableIndex, declaringType, propertyAccess);
    }
    
    public AbstractSingularAttributeMapping(final String name, final int stateArrayPosition, final int fetchableIndex, final AttributeMetadata attributeMetadata, final FetchTiming fetchTiming, final FetchStyle fetchStyle, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        super(name, attributeMetadata, fetchTiming, fetchStyle, stateArrayPosition, fetchableIndex, declaringType, propertyAccess);
    }
    
    protected AbstractSingularAttributeMapping(final AbstractSingularAttributeMapping original) {
        super(original);
    }
    
    @Override
    public Generator getGenerator() {
        return this.findContainingEntityMapping().getEntityPersister().getEntityMetamodel().getGenerators()[this.getStateArrayPosition()];
    }
}
