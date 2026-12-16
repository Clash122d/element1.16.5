// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.AbstractDiscriminatedEntityResultGraphNode;

public class DiscriminatedEntityFetch extends AbstractDiscriminatedEntityResultGraphNode implements Fetch, InitializerProducer<DiscriminatedEntityFetch>
{
    private final FetchTiming fetchTiming;
    private final FetchParent fetchParent;
    
    public DiscriminatedEntityFetch(final NavigablePath navigablePath, final JavaType<?> baseAssociationJtd, final DiscriminatedAssociationModelPart fetchedPart, final FetchTiming fetchTiming, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        super(navigablePath, fetchedPart, baseAssociationJtd);
        this.fetchTiming = fetchTiming;
        this.fetchParent = fetchParent;
        this.afterInitialize(creationState);
    }
    
    @Override
    public FetchParent getFetchParent() {
        return this.fetchParent;
    }
    
    @Override
    public DiscriminatedAssociationModelPart getFetchedMapping() {
        return this.getReferencedMappingContainer();
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.fetchTiming;
    }
    
    @Override
    public boolean hasTableGroup() {
        return false;
    }
    
    @Override
    public DomainResultAssembler<?> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EntityAssembler(this.getReferencedMappingContainer().getJavaType(), creationState.resolveInitializer(this, parent, this).asEntityInitializer());
    }
    
    @Override
    public Initializer<?> createInitializer(final DiscriminatedEntityFetch resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
    
    @Override
    public Initializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new DiscriminatedEntityInitializer(parent, this.getReferencedMappingType(), this.getNavigablePath(), this.getDiscriminatorValueFetch(), this.getKeyValueFetch(), this.fetchTiming == FetchTiming.IMMEDIATE, false, creationState);
    }
    
    @Override
    public FetchParent asFetchParent() {
        return this;
    }
}
