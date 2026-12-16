// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.Iterator;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.ImmutableFetchList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.PluralTableGroup;

public class EagerCollectionFetch extends CollectionFetch
{
    private final PluralTableGroup collectionTableGroup;
    private final DomainResult<?> collectionKeyResult;
    private final DomainResult<?> collectionValueKeyResult;
    private final Fetch elementFetch;
    private final Fetch indexFetch;
    private final ImmutableFetchList fetches;
    private final CollectionInitializerProducer initializerProducer;
    
    public EagerCollectionFetch(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedAttribute, final TableGroup collectionTableGroup, final boolean needsCollectionKeyResult, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        super(fetchedPath, fetchedAttribute, fetchParent);
        this.collectionTableGroup = (PluralTableGroup)collectionTableGroup;
        final FromClauseAccess fromClauseAccess = creationState.getSqlAstCreationState().getFromClauseAccess();
        final NavigablePath parentPath = fetchedPath.getParent();
        final TableGroup parentTableGroup = fromClauseAccess.findTableGroup(parentPath);
        final ForeignKeyDescriptor keyDescriptor = fetchedAttribute.getKeyDescriptor();
        if (needsCollectionKeyResult) {
            this.collectionKeyResult = keyDescriptor.createTargetDomainResult(fetchedPath, parentTableGroup, fetchParent, creationState);
        }
        else {
            this.collectionKeyResult = null;
        }
        this.collectionValueKeyResult = keyDescriptor.createKeyDomainResult(fetchedPath, collectionTableGroup, ForeignKeyDescriptor.Nature.TARGET, fetchParent, creationState);
        this.fetches = creationState.visitFetches(this);
        if (fetchedAttribute.getIndexDescriptor() != null) {
            assert this.fetches.size() == 2;
            this.indexFetch = this.fetches.get(fetchedAttribute.getIndexDescriptor());
            this.elementFetch = this.fetches.get(fetchedAttribute.getElementDescriptor());
        }
        else if (!this.fetches.isEmpty()) {
            assert this.fetches.size() == 1;
            this.indexFetch = null;
            this.elementFetch = this.fetches.get(fetchedAttribute.getElementDescriptor());
        }
        else {
            this.indexFetch = null;
            this.elementFetch = null;
        }
        final CollectionSemantics<?, ?> collectionSemantics = this.getFetchedMapping().getCollectionDescriptor().getCollectionSemantics();
        this.initializerProducer = collectionSemantics.createInitializerProducer(fetchedPath, fetchedAttribute, fetchParent, true, null, this.indexFetch, this.elementFetch, creationState);
    }
    
    @Override
    public NavigablePath resolveNavigablePath(final Fetchable fetchable) {
        return this.getNavigablePath().append(fetchable.getFetchableName());
    }
    
    @Override
    public CollectionInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return this.initializerProducer.produceInitializer(this.getNavigablePath(), this.getFetchedMapping(), parent, null, this.collectionKeyResult, this.collectionValueKeyResult, false, creationState);
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public boolean hasTableGroup() {
        return true;
    }
    
    @Override
    public ImmutableFetchList getFetches() {
        return this.fetches;
    }
    
    @Override
    public Fetch findFetch(final Fetchable fetchable) {
        if (CollectionPart.Nature.ELEMENT.getName().equals(fetchable.getFetchableName())) {
            return this.elementFetch;
        }
        if (CollectionPart.Nature.INDEX.getName().equals(fetchable.getFetchableName())) {
            return this.indexFetch;
        }
        throw new IllegalArgumentException("Unknown fetchable [" + this.getFetchedMapping().getCollectionDescriptor().getRole() + " -> " + fetchable.getFetchableName());
    }
    
    @Override
    public boolean hasJoinFetches() {
        return true;
    }
    
    @Override
    public boolean containsCollectionFetches() {
        return true;
    }
    
    @Override
    public int getCollectionFetchesCount() {
        return 1 + super.getCollectionFetchesCount();
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.getFetchedMapping().getJavaType();
    }
    
    @Override
    public FetchParent asFetchParent() {
        return this;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        if (this.collectionKeyResult != null) {
            this.collectionKeyResult.collectValueIndexesToCache(valueIndexes);
        }
        if (!this.getFetchedMapping().getCollectionDescriptor().useShallowQueryCacheLayout()) {
            this.collectionValueKeyResult.collectValueIndexesToCache(valueIndexes);
            for (final Fetch fetch : this.fetches) {
                fetch.collectValueIndexesToCache(valueIndexes);
            }
        }
    }
}
