// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;

@Incubating
public interface Fetchable extends ModelPart
{
    String getFetchableName();
    
    int getFetchableKey();
    
    FetchOptions getMappedFetchOptions();
    
    default Fetch resolveCircularFetch(final NavigablePath fetchablePath, final FetchParent fetchParent, final FetchTiming fetchTiming, final DomainResultCreationState creationState) {
        return null;
    }
    
    Fetch generateFetch(final FetchParent p0, final NavigablePath p1, final FetchTiming p2, final boolean p3, final String p4, final DomainResultCreationState p5);
    
    default boolean incrementFetchDepth() {
        return false;
    }
    
    default AttributeMapping asAttributeMapping() {
        return null;
    }
    
    default boolean isSelectable() {
        final AttributeMapping attributeMapping = this.asAttributeMapping();
        return attributeMapping == null || attributeMapping.getAttributeMetadata() == null || attributeMapping.getAttributeMetadata().isSelectable();
    }
}
