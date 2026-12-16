// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;

public abstract class AbstractStateArrayContributorMapping extends AbstractAttributeMapping implements FetchOptions
{
    private final FetchTiming fetchTiming;
    private final FetchStyle fetchStyle;
    
    public AbstractStateArrayContributorMapping(final String name, final AttributeMetadata attributeMetadata, final FetchTiming fetchTiming, final FetchStyle fetchStyle, final int stateArrayPosition, final int fetchableIndex, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        super(name, fetchableIndex, declaringType, attributeMetadata, stateArrayPosition, propertyAccess);
        this.fetchTiming = fetchTiming;
        this.fetchStyle = fetchStyle;
    }
    
    public AbstractStateArrayContributorMapping(final String name, final AttributeMetadata attributeMetadata, final FetchOptions mappedFetchOptions, final int stateArrayPosition, final int fetchableIndex, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        this(name, attributeMetadata, mappedFetchOptions.getTiming(), mappedFetchOptions.getStyle(), stateArrayPosition, fetchableIndex, declaringType, propertyAccess);
    }
    
    protected AbstractStateArrayContributorMapping(final AbstractStateArrayContributorMapping original) {
        super(original);
        this.fetchTiming = original.fetchTiming;
        this.fetchStyle = original.fetchStyle;
    }
    
    @Override
    public String getFetchableName() {
        return this.getAttributeName();
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public FetchStyle getStyle() {
        return this.fetchStyle;
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.fetchTiming;
    }
}
