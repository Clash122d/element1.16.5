// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public abstract class AbstractFetchParent implements FetchParent
{
    private final NavigablePath navigablePath;
    private ImmutableFetchList fetches;
    private boolean hasJoinFetches;
    private boolean containsCollectionFetches;
    
    public AbstractFetchParent(final NavigablePath navigablePath) {
        this.fetches = ImmutableFetchList.EMPTY;
        this.navigablePath = navigablePath;
    }
    
    public AbstractFetchParent(final AbstractFetchParent original) {
        this.fetches = ImmutableFetchList.EMPTY;
        this.navigablePath = original.navigablePath;
        this.fetches = original.fetches;
        this.hasJoinFetches = original.hasJoinFetches;
        this.containsCollectionFetches = original.containsCollectionFetches;
    }
    
    public void afterInitialize(final FetchParent fetchParent, final DomainResultCreationState creationState) {
        assert this.fetches == ImmutableFetchList.EMPTY;
        this.resetFetches(creationState.visitFetches(fetchParent));
    }
    
    protected void resetFetches(final ImmutableFetchList newFetches) {
        this.fetches = newFetches;
        this.hasJoinFetches = newFetches.hasJoinFetches();
        this.containsCollectionFetches = newFetches.containsCollectionFetches();
    }
    
    public abstract FetchableContainer getFetchContainer();
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.getFetchContainer().getJavaType();
    }
    
    @Override
    public FetchableContainer getReferencedMappingContainer() {
        return this.getFetchContainer();
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return this.fetches;
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        if (fetchable instanceof EntityVersionMapping) {
            return this.fetches.get(((EntityVersionMapping)fetchable).getVersionAttribute());
        }
        return this.fetches.get(fetchable);
    }
    
    @Override
    public boolean hasJoinFetches() {
        return this.hasJoinFetches;
    }
    
    @Override
    public boolean containsCollectionFetches() {
        return this.containsCollectionFetches;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        super.collectValueIndexesToCache(valueIndexes);
    }
}
