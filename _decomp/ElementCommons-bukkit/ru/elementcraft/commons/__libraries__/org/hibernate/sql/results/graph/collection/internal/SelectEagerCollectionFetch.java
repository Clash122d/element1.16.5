// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;

public class SelectEagerCollectionFetch extends CollectionFetch
{
    private final DomainResult<?> collectionKeyDomainResult;
    
    public SelectEagerCollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final DomainResult<?> collectionKeyDomainResult, final FetchParent fetchParent) {
        super(fetchedPath, fetchedAttribute, fetchParent);
        this.collectionKeyDomainResult = collectionKeyDomainResult;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.DELAYED;
    }
    
    @Override
    public boolean hasTableGroup() {
        return false;
    }
    
    @Override
    public CollectionInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new SelectEagerCollectionInitializer(this.getNavigablePath(), this.getFetchedMapping(), parent, this.collectionKeyDomainResult, creationState);
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.getFetchedMapping().getJavaType();
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        if (this.collectionKeyDomainResult != null) {
            this.collectionKeyDomainResult.collectValueIndexesToCache(valueIndexes);
        }
    }
}
