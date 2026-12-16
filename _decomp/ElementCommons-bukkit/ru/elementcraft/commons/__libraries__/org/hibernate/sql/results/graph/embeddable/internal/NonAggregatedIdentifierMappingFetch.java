// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class NonAggregatedIdentifierMappingFetch extends EmbeddableFetchImpl
{
    public NonAggregatedIdentifierMappingFetch(final NavigablePath navigablePath, final NonAggregatedIdentifierMapping embeddedPartDescriptor, final FetchParent fetchParent, final FetchTiming fetchTiming, final boolean hasTableGroup, final DomainResultCreationState creationState) {
        super(navigablePath, embeddedPartDescriptor, fetchParent, fetchTiming, hasTableGroup, creationState);
    }
    
    public NonAggregatedIdentifierMappingFetch(final EmbeddableFetchImpl original) {
        super(original);
    }
    
    @Override
    public EmbeddableInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new NonAggregatedIdentifierMappingInitializer(this, parent, creationState, false);
    }
}
