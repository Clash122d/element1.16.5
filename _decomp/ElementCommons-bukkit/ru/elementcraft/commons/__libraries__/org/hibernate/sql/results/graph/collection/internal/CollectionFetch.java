// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;

public abstract class CollectionFetch implements FetchParent, Fetch, InitializerProducer<CollectionFetch>
{
    private final NavigablePath fetchedPath;
    private final PluralAttributeMapping fetchedAttribute;
    private final FetchParent fetchParent;
    
    public CollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final FetchParent fetchParent) {
        this.fetchedPath = fetchedPath;
        this.fetchedAttribute = fetchedAttribute;
        this.fetchParent = fetchParent;
    }
    
    @Override
    public FetchParent getFetchParent() {
        return this.fetchParent;
    }
    
    @Override
    public PluralAttributeMapping getFetchedMapping() {
        return this.fetchedAttribute;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.fetchedPath;
    }
    
    @Override
    public PluralAttributeMapping getReferencedMappingContainer() {
        return this.getFetchedMapping();
    }
    
    @Override
    public PluralAttributeMapping getReferencedMappingType() {
        return this.getFetchedMapping();
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return ImmutableFetchList.EMPTY;
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        return null;
    }
    
    @Override
    public boolean hasJoinFetches() {
        return false;
    }
    
    @Override
    public boolean containsCollectionFetches() {
        return false;
    }
    
    @Override
    public DomainResultAssembler<?> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new CollectionAssembler(this.getFetchedMapping(), creationState.resolveInitializer(this, parent, this).asCollectionInitializer());
    }
    
    @Override
    public Initializer<?> createInitializer(final CollectionFetch resultGraphNode, final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return resultGraphNode.createInitializer(parent, creationState);
    }
}
