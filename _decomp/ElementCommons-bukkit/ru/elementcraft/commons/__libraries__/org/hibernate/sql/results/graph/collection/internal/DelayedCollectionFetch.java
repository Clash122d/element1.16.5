// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;

public class DelayedCollectionFetch extends CollectionFetch
{
    private final DomainResult<?> collectionKeyResult;
    private final boolean unfetched;
    
    public DelayedCollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final FetchParent fetchParent, final DomainResult<?> collectionKeyResult, final boolean unfetched) {
        super(fetchedPath, fetchedAttribute, fetchParent);
        this.collectionKeyResult = collectionKeyResult;
        this.unfetched = unfetched;
    }
    
    @Override
    public DomainResultAssembler<?> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        if (this.unfetched) {
            return new UnfetchedCollectionAssembler(this.getFetchedMapping());
        }
        return super.createAssembler(parent, creationState);
    }
    
    @Override
    public CollectionInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new DelayedCollectionInitializer(this.getNavigablePath(), this.getFetchedMapping(), parent, this.collectionKeyResult, creationState);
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
    public JavaType<?> getResultJavaType() {
        return this.getFetchedMapping().getJavaType();
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        if (this.collectionKeyResult != null) {
            this.collectionKeyResult.collectValueIndexesToCache(valueIndexes);
        }
    }
}
