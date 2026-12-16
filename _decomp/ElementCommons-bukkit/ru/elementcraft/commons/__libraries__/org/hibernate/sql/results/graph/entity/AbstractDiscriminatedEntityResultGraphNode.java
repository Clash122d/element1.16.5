// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultGraphNode;

public abstract class AbstractDiscriminatedEntityResultGraphNode implements DomainResultGraphNode, FetchParent
{
    private final NavigablePath navigablePath;
    private final DiscriminatedAssociationModelPart graphedPart;
    private final JavaType<?> baseAssociationJtd;
    private Fetch discriminatorValueFetch;
    private Fetch keyValueFetch;
    private ImmutableFetchList fetches;
    
    public AbstractDiscriminatedEntityResultGraphNode(final NavigablePath navigablePath, final DiscriminatedAssociationModelPart graphedPart, final JavaType<?> baseAssociationJtd) {
        this.navigablePath = navigablePath;
        this.graphedPart = graphedPart;
        this.baseAssociationJtd = baseAssociationJtd;
    }
    
    protected void afterInitialize(final DomainResultCreationState creationState) {
        this.fetches = creationState.visitFetches(this);
        assert this.fetches.size() == 2;
        this.discriminatorValueFetch = this.fetches.get(this.graphedPart.getDiscriminatorPart());
        this.keyValueFetch = this.fetches.get(this.graphedPart.getKeyPart());
    }
    
    public Fetch getDiscriminatorValueFetch() {
        return this.discriminatorValueFetch;
    }
    
    public Fetch getKeyValueFetch() {
        return this.keyValueFetch;
    }
    
    public JavaType<?> getBaseAssociationJtd() {
        return this.baseAssociationJtd;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.baseAssociationJtd;
    }
    
    @Override
    public boolean containsAnyNonScalarResults() {
        return true;
    }
    
    @Override
    public DiscriminatedAssociationModelPart getReferencedMappingContainer() {
        return this.graphedPart;
    }
    
    @Override
    public DiscriminatedAssociationModelPart getReferencedMappingType() {
        return this.graphedPart;
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return this.fetches;
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        if (this.graphedPart.getDiscriminatorPart() == fetchable) {
            return this.discriminatorValueFetch;
        }
        if (this.graphedPart.getKeyPart() == fetchable) {
            return this.keyValueFetch;
        }
        throw new IllegalArgumentException("Given Fetchable [" + fetchable + "] did not match either discriminator nor key mapping");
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
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        super.collectValueIndexesToCache(valueIndexes);
    }
}
