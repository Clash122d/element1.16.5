// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.LoadingCollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.LoadingCollectionEntryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import java.util.List;
import java.util.function.BiConsumer;

public abstract class AbstractImmediateCollectionInitializer<Data extends ImmediateCollectionInitializerData> extends AbstractCollectionInitializer<Data> implements BiConsumer<Data, List<Object>>
{
    protected final DomainResultAssembler<?> collectionValueKeyResultAssembler;
    
    public AbstractImmediateCollectionInitializer(final NavigablePath collectionPath, final PluralAttributeMapping collectionAttributeMapping, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState) {
        super(collectionPath, collectionAttributeMapping, parent, collectionKeyResult, isResultInitializer, creationState);
        this.collectionValueKeyResultAssembler = ((collectionKeyResult == collectionValueKeyResult) ? null : collectionValueKeyResult.createResultAssembler(this, creationState));
    }
    
    @Override
    protected ImmediateCollectionInitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new ImmediateCollectionInitializerData(this, rowProcessingState);
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        super.forEachSubInitializer(consumer, data);
        if (this.collectionValueKeyResultAssembler != null) {
            final Initializer<?> initializer = this.collectionValueKeyResultAssembler.getInitializer();
            if (initializer != null) {
                consumer.accept(initializer, data.getRowProcessingState());
            }
        }
    }
    
    @Override
    public void resolveKey(final Data data) {
        if (data.getState() != Initializer.State.UNINITIALIZED) {
            return;
        }
        super.resolveKey(data);
        data.collectionValueKey = null;
        if (data.getState() != Initializer.State.MISSING && !data.shallowCached) {
            if (this.collectionValueKeyResultAssembler == null) {
                this.resolveKeySubInitializers(data);
            }
            else {
                this.resolveCollectionContentKey(data);
            }
        }
    }
    
    @Override
    public void resolveState(final Data data) {
        super.resolveState(data);
        if (this.collectionValueKeyResultAssembler != null) {
            this.collectionValueKeyResultAssembler.resolveState(data.getRowProcessingState());
        }
        final DomainResultAssembler<?> indexAssembler = this.getIndexAssembler();
        if (indexAssembler != null) {
            indexAssembler.resolveState(data.getRowProcessingState());
        }
        final DomainResultAssembler<?> elementAssembler = this.getElementAssembler();
        if (elementAssembler != null) {
            elementAssembler.resolveState(data.getRowProcessingState());
        }
    }
    
    @Override
    public void resolveFromPreviousRow(final Data data) {
        super.resolveFromPreviousRow(data);
        if (data.getState() == Initializer.State.RESOLVED) {
            this.resolveKeySubInitializers(data);
        }
    }
    
    private boolean resolveCollectionContentKey(final Data data) {
        assert this.collectionValueKeyResultAssembler != null;
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Initializer<InitializerData> initializer = (Initializer<InitializerData>)this.collectionValueKeyResultAssembler.getInitializer();
        if (initializer != null) {
            final InitializerData subData = initializer.getData(rowProcessingState);
            initializer.resolveKey(subData);
            if (subData.getState() == Initializer.State.MISSING) {
                return true;
            }
        }
        else {
            data.collectionValueKey = this.collectionValueKeyResultAssembler.assemble(rowProcessingState);
            if (data.collectionValueKey == null) {
                return true;
            }
        }
        this.resolveKeySubInitializers(data);
        return false;
    }
    
    private void resolveKeySubInitializers(final Data data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final DomainResultAssembler<?> indexAssembler = this.getIndexAssembler();
        final Initializer<?> indexInitializer;
        if (indexAssembler != null && (indexInitializer = indexAssembler.getInitializer()) != null) {
            indexInitializer.resolveKey(rowProcessingState);
        }
        final Initializer<?> elementInitializer = this.getElementAssembler().getInitializer();
        if (elementInitializer != null) {
            elementInitializer.resolveKey(rowProcessingState);
        }
    }
    
    @Override
    public void resolveInstance(final Data data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        this.resolveCollectionKey(data, this.isResultInitializer);
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        data.setState(Initializer.State.RESOLVED);
        data.responsibility = null;
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final SharedSessionContractImplementor session = rowProcessingState.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final CollectionKey collectionKey = data.collectionKey;
        assert collectionKey != null;
        final LoadingCollectionEntry existingLoadingEntry = persistenceContext.getLoadContexts().findLoadingCollectionEntry(collectionKey);
        if (existingLoadingEntry != null) {
            data.setCollectionInstance(existingLoadingEntry.getCollectionInstance());
            if (existingLoadingEntry.getInitializer() == this) {
                assert !data.shallowCached;
                data.responsibility = (LoadingCollectionEntryImpl)existingLoadingEntry;
            }
            else {
                data.setState(Initializer.State.INITIALIZED);
            }
        }
        else {
            final PersistentCollection<?> existing;
            if ((existing = persistenceContext.getCollection(collectionKey)) != null) {
                data.setCollectionInstance(existing);
                if (existing.wasInitialized()) {
                    data.setState(Initializer.State.INITIALIZED);
                }
                else if (!data.shallowCached) {
                    this.takeResponsibility(data);
                }
            }
            else {
                final PersistentCollection<?> existingUnowned;
                if ((existingUnowned = persistenceContext.useUnownedCollection(collectionKey)) != null) {
                    data.setCollectionInstance(existingUnowned);
                    if (existingUnowned.wasInitialized()) {
                        data.setState(Initializer.State.INITIALIZED);
                    }
                    else if (!data.shallowCached) {
                        this.takeResponsibility(data);
                    }
                }
                else {
                    final CollectionPersister collectionDescriptor = this.getCollectionAttributeMapping().getCollectionDescriptor();
                    final CollectionSemantics<?, ?> collectionSemantics = collectionDescriptor.getCollectionSemantics();
                    final PersistentCollection<?> persistentCollection = collectionSemantics.instantiateWrapper(collectionKey.getKey(), this.getInitializingCollectionDescriptor(), session);
                    data.setCollectionInstance(persistentCollection);
                    if (this.owningEntityInitializer != null) {
                        assert this.owningEntityInitializer.getTargetInstance(rowProcessingState) != null;
                        data.getCollectionInstance().setOwner(this.owningEntityInitializer.getTargetInstance(rowProcessingState));
                    }
                    persistenceContext.addUninitializedCollection(collectionDescriptor, persistentCollection, collectionKey.getKey());
                    if (!data.shallowCached) {
                        this.takeResponsibility(data);
                    }
                }
            }
        }
        if (data.shallowCached) {
            assert data.responsibility == null;
            this.initializeShallowCached(data);
        }
    }
    
    protected void initializeShallowCached(final Data data) {
        assert data.shallowCached;
        final PersistenceContext persistenceContext = data.getRowProcessingState().getSession().getPersistenceContextInternal();
        final PersistentCollection<?> collectionInstance = data.getCollectionInstance();
        assert collectionInstance != null;
        collectionInstance.forceInitialization();
        if (this.collectionAttributeMapping.getCollectionDescriptor().getCollectionSemantics().getCollectionClassification() == CollectionClassification.ARRAY) {
            persistenceContext.addCollectionHolder(collectionInstance);
        }
        data.setState(Initializer.State.INITIALIZED);
        this.initializeSubInstancesFromParent(data);
    }
    
    @Override
    protected void setMissing(final Data data) {
        super.setMissing(data);
        data.collectionValueKey = null;
        data.responsibility = null;
    }
    
    @Override
    public void resolveInstance(final Object instance, final Data data) {
        assert instance == data.getCollectionInstance();
        if (instance == null) {
            this.setMissing(data);
            return;
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        PersistentCollection<?> persistentCollection;
        if (data.getCollectionInstance() != instance) {
            final PersistenceContext persistenceContext = rowProcessingState.getSession().getPersistenceContextInternal();
            if (this.collectionAttributeMapping.getCollectionDescriptor().getCollectionSemantics().getCollectionClassification() == CollectionClassification.ARRAY) {
                persistentCollection = persistenceContext.getCollectionHolder(instance);
            }
            else {
                persistentCollection = (PersistentCollection)instance;
            }
            data.collectionKeyValue = persistentCollection.getKey();
            this.resolveCollectionKey(data, false);
            data.setCollectionInstance(persistentCollection);
            data.responsibility = null;
        }
        else {
            persistentCollection = (PersistentCollection)instance;
        }
        data.collectionValueKey = null;
        if (persistentCollection.wasInitialized()) {
            data.setState(Initializer.State.INITIALIZED);
            if (data.shallowCached) {
                this.initializeShallowCached(data);
            }
            else {
                this.resolveInstanceSubInitializers(data);
            }
            if (rowProcessingState.needsResolveState()) {
                if (this.collectionKeyResultAssembler != null) {
                    this.collectionKeyResultAssembler.resolveState(rowProcessingState);
                }
                if (!this.getInitializingCollectionDescriptor().useShallowQueryCacheLayout()) {
                    if (this.collectionValueKeyResultAssembler != null) {
                        this.collectionValueKeyResultAssembler.resolveState(rowProcessingState);
                    }
                    this.resolveCollectionContentState(rowProcessingState);
                }
            }
        }
        else if (data.shallowCached) {
            data.setState(Initializer.State.INITIALIZED);
            this.initializeShallowCached(data);
        }
        else {
            data.setState(Initializer.State.RESOLVED);
            final boolean rowContainsCollectionContent = this.collectionValueKeyResultAssembler == null || this.resolveCollectionContentKey(data);
            if (data.responsibility == null) {
                final LoadingCollectionEntry existingLoadingEntry = rowProcessingState.getSession().getPersistenceContextInternal().getLoadContexts().findLoadingCollectionEntry(data.collectionKey);
                if (existingLoadingEntry != null) {
                    if (existingLoadingEntry.getInitializer() == this) {
                        data.responsibility = (LoadingCollectionEntryImpl)existingLoadingEntry;
                    }
                    else {
                        data.setState(Initializer.State.INITIALIZED);
                        if (rowContainsCollectionContent && rowProcessingState.needsResolveState() && !this.getInitializingCollectionDescriptor().useShallowQueryCacheLayout()) {
                            this.resolveCollectionContentState(rowProcessingState);
                        }
                    }
                }
                else {
                    this.takeResponsibility(data);
                }
            }
        }
    }
    
    protected abstract void resolveInstanceSubInitializers(final Data p0);
    
    private void resolveCollectionContentState(final RowProcessingState rowProcessingState) {
        final DomainResultAssembler<?> indexAssembler = this.getIndexAssembler();
        if (indexAssembler != null) {
            indexAssembler.resolveState(rowProcessingState);
        }
        this.getElementAssembler().resolveState(rowProcessingState);
    }
    
    protected void takeResponsibility(final Data data) {
        data.responsibility = new LoadingCollectionEntryImpl(this.getCollectionAttributeMapping().getCollectionDescriptor(), this, data.collectionKey.getKey(), data.getCollectionInstance());
        data.getRowProcessingState().getJdbcValuesSourceProcessingState().registerLoadingCollection(data.collectionKey, data.responsibility);
    }
    
    @Override
    public void initializeInstance(final Data data) {
        if (data.getState() != Initializer.State.RESOLVED || data.responsibility == null) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        if (data.collectionValueKey == null && this.collectionValueKeyResultAssembler != null) {
            final Initializer<?> initializer = this.collectionValueKeyResultAssembler.getInitializer();
            if (initializer != null) {
                data.collectionValueKey = this.collectionValueKeyResultAssembler.assemble(data.getRowProcessingState());
            }
        }
        if (this.collectionValueKeyResultAssembler == null || data.collectionValueKey != null) {
            data.responsibility.load(data, this);
        }
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final Data data) {
        data.setCollectionInstance((PersistentCollection<?>)this.getInitializedPart().getValue(parentInstance));
        data.setState(Initializer.State.INITIALIZED);
        this.initializeSubInstancesFromParent(data);
    }
    
    @Override
    public boolean hasLazySubInitializers() {
        final DomainResultAssembler<?> indexAssembler = this.getIndexAssembler();
        if (indexAssembler != null) {
            final Initializer<?> initializer = indexAssembler.getInitializer();
            if (initializer != null && (!initializer.isEager() || initializer.hasLazySubInitializers())) {
                return true;
            }
        }
        final Initializer<?> initializer = this.getElementAssembler().getInitializer();
        return initializer != null && (!initializer.isEager() || initializer.hasLazySubInitializers());
    }
    
    @Override
    public void accept(final Data data, final List<Object> objects) {
        this.readCollectionRow(data, objects);
    }
    
    protected abstract void readCollectionRow(final Data p0, final List<Object> p1);
    
    protected abstract void initializeSubInstancesFromParent(final Data p0);
    
    public abstract DomainResultAssembler<?> getIndexAssembler();
    
    public abstract DomainResultAssembler<?> getElementAssembler();
    
    public static class ImmediateCollectionInitializerData extends CollectionInitializerData
    {
        protected final boolean shallowCached;
        protected Object collectionValueKey;
        protected LoadingCollectionEntryImpl responsibility;
        
        public ImmediateCollectionInitializerData(final AbstractImmediateCollectionInitializer<?> initializer, final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
            this.shallowCached = (rowProcessingState.isQueryCacheHit() && initializer.getInitializingCollectionDescriptor().useShallowQueryCacheLayout());
        }
    }
}
