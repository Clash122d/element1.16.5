// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.LoadingCollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public abstract class AbstractNonJoinCollectionInitializer<Data extends CollectionInitializerData> extends AbstractCollectionInitializer<Data>
{
    public AbstractNonJoinCollectionInitializer(final NavigablePath collectionPath, final PluralAttributeMapping collectionAttributeMapping, final InitializerParent<?> parent, final DomainResult<?> collectionKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState) {
        super(collectionPath, collectionAttributeMapping, parent, collectionKeyResult, isResultInitializer, creationState);
    }
    
    protected void resolveInstance(final Data data, final boolean isEager) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        this.resolveCollectionKey(data, false);
        if (data.getState() == Initializer.State.KEY_RESOLVED) {
            assert this.owningEntityInitializer != null;
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final InitializerData owningEntityData = this.owningEntityInitializer.getData(rowProcessingState);
            if (owningEntityData.getState() == Initializer.State.INITIALIZED) {
                data.setState(Initializer.State.MISSING);
                return;
            }
            data.setState(Initializer.State.INITIALIZED);
            final SharedSessionContractImplementor session = rowProcessingState.getSession();
            final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
            final CollectionKey collectionKey = data.collectionKey;
            assert collectionKey != null;
            final LoadingCollectionEntry loadingEntry = persistenceContext.getLoadContexts().findLoadingCollectionEntry(collectionKey);
            if (loadingEntry != null) {
                final PersistentCollection<?> collectionInstance = loadingEntry.getCollectionInstance();
                data.setCollectionInstance(collectionInstance);
                if (collectionInstance.getOwner() == null) {
                    assert this.owningEntityInitializer.getTargetInstance(owningEntityData) != null;
                    collectionInstance.setOwner(this.owningEntityInitializer.getTargetInstance(owningEntityData));
                }
                return;
            }
            final PersistentCollection<?> existing = persistenceContext.getCollection(collectionKey);
            if (existing != null) {
                data.setCollectionInstance(existing);
                if (existing.getOwner() == null) {
                    assert this.owningEntityInitializer.getTargetInstance(owningEntityData) != null;
                    existing.setOwner(this.owningEntityInitializer.getTargetInstance(owningEntityData));
                }
                return;
            }
            final CollectionPersister collectionDescriptor = this.collectionAttributeMapping.getCollectionDescriptor();
            final CollectionSemantics<?, ?> collectionSemantics = collectionDescriptor.getCollectionSemantics();
            final Object key = collectionKey.getKey();
            final PersistentCollection<?> persistentCollection = collectionSemantics.instantiateWrapper(key, collectionDescriptor, session);
            data.setCollectionInstance(persistentCollection);
            assert this.owningEntityInitializer.getTargetInstance(owningEntityData) != null;
            persistentCollection.setOwner(this.owningEntityInitializer.getTargetInstance(owningEntityData));
            persistenceContext.addUninitializedCollection(collectionDescriptor, persistentCollection, key);
            if (isEager) {
                persistenceContext.addNonLazyCollection(persistentCollection);
            }
            if (collectionSemantics.getCollectionClassification() == CollectionClassification.ARRAY) {
                persistenceContext.addCollectionHolder(persistentCollection);
            }
        }
    }
    
    protected void resolveInstance(final Object instance, final Data data, final boolean isEager) {
        if (instance == null) {
            this.setMissing(data);
        }
        else {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final PersistenceContext persistenceContext = rowProcessingState.getSession().getPersistenceContextInternal();
            PersistentCollection<?> persistentCollection;
            if (this.collectionAttributeMapping.getCollectionDescriptor().getCollectionSemantics().getCollectionClassification() == CollectionClassification.ARRAY) {
                persistentCollection = persistenceContext.getCollectionHolder(instance);
            }
            else {
                persistentCollection = (PersistentCollection)instance;
            }
            data.setCollectionInstance(persistentCollection);
            data.setState(Initializer.State.INITIALIZED);
            if (isEager && !persistentCollection.wasInitialized()) {
                persistenceContext.addNonLazyCollection(persistentCollection);
            }
            if (this.collectionKeyResultAssembler != null && rowProcessingState.needsResolveState()) {
                this.collectionKeyResultAssembler.resolveState(rowProcessingState);
            }
        }
    }
}
