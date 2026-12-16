// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class NonAggregatedIdentifierMappingResult<T> extends EmbeddableResultImpl<T>
{
    public NonAggregatedIdentifierMappingResult(final NavigablePath navigablePath, final NonAggregatedIdentifierMapping modelPart, final String resultVariable, final DomainResultCreationState creationState) {
        super(navigablePath, modelPart, resultVariable, creationState);
    }
    
    @Override
    public Initializer<?> createInitializer(final EmbeddableResultImpl<T> resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new NonAggregatedIdentifierMappingInitializer(resultGraphNode, parent, creationState, true);
    }
}
