// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AbstractFetchParent;

public class EmbeddableForeignKeyResultImpl<T> extends AbstractFetchParent implements EmbeddableResultGraphNode, DomainResult<T>, InitializerProducer<EmbeddableForeignKeyResultImpl<T>>
{
    private final String resultVariable;
    private final FetchParent fetchParent;
    private final EmbeddableMappingType fetchContainer;
    
    public EmbeddableForeignKeyResultImpl(final NavigablePath navigablePath, final EmbeddableValuedModelPart embeddableValuedModelPart, final String resultVariable, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        super(navigablePath);
        this.fetchContainer = embeddableValuedModelPart.getEmbeddableTypeDescriptor();
        this.resultVariable = resultVariable;
        this.fetchParent = fetchParent;
        this.resetFetches(creationState.visitFetches(this));
    }
    
    protected EmbeddableForeignKeyResultImpl(final EmbeddableForeignKeyResultImpl<T> original) {
        super(original);
        this.resultVariable = original.resultVariable;
        this.fetchParent = original.fetchParent;
        this.fetchContainer = original.fetchContainer;
    }
    
    @Override
    public FetchParent getRoot() {
        return this.fetchParent.getRoot();
    }
    
    @Override
    public boolean containsAnyNonScalarResults() {
        return true;
    }
    
    @Override
    public String getResultVariable() {
        return this.resultVariable;
    }
    
    @Override
    public Fetch generateFetchableFetch(final Fetchable fetchable, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        boolean shouldSelect;
        if (fetchable instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOne = (ToOneAttributeMapping)fetchable;
            shouldSelect = (selected && !creationState.isAssociationKeyVisited(toOne.getForeignKeyDescriptor().getAssociationKey()) && !"{fk}".equals(this.getNavigablePath().getLocalName()) && !"{fk-target}".equals(this.getNavigablePath().getLocalName()));
        }
        else {
            shouldSelect = selected;
        }
        return fetchable.generateFetch(this, fetchablePath, fetchTiming, shouldSelect, resultVariable, creationState);
    }
    
    @Override
    public DomainResultAssembler<T> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EmbeddableAssembler(creationState.resolveInitializer(this, parent, this).asEmbeddableInitializer());
    }
    
    @Override
    public Initializer<?> createInitializer(final EmbeddableForeignKeyResultImpl<T> resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public EmbeddableInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return (this.getReferencedModePart() instanceof NonAggregatedIdentifierMapping) ? new NonAggregatedIdentifierMappingInitializer(this, null, creationState, true) : new EmbeddableInitializerImpl(this, null, null, creationState, true);
    }
    
    @Override
    public EmbeddableMappingType getReferencedMappingType() {
        return this.fetchContainer.getPartMappingType();
    }
    
    @Override
    public EmbeddableMappingType getFetchContainer() {
        return this.fetchContainer;
    }
    
    @Override
    public EmbeddableValuedModelPart getReferencedMappingContainer() {
        return this.getFetchContainer().getEmbeddedValueMapping();
    }
}
