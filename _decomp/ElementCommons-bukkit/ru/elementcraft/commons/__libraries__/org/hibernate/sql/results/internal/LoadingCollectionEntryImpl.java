// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.LoadingCollectionEntry;

public class LoadingCollectionEntryImpl implements LoadingCollectionEntry
{
    private final CollectionPersister collectionDescriptor;
    private final CollectionInitializer<?> initializer;
    private final Object key;
    private final PersistentCollection<?> collectionInstance;
    private final List<Object> loadingState;
    
    public LoadingCollectionEntryImpl(final CollectionPersister collectionDescriptor, final CollectionInitializer<?> initializer, final Object key, final PersistentCollection<?> collectionInstance) {
        this.loadingState = new ArrayList<Object>();
        this.collectionDescriptor = collectionDescriptor;
        this.initializer = initializer;
        this.key = key;
        (this.collectionInstance = collectionInstance).beforeInitialize(collectionDescriptor, -1);
        collectionInstance.beginRead();
    }
    
    @Override
    public CollectionPersister getCollectionDescriptor() {
        return this.collectionDescriptor;
    }
    
    @Override
    public CollectionInitializer<?> getInitializer() {
        return this.initializer;
    }
    
    @Override
    public Object getKey() {
        return this.key;
    }
    
    @Override
    public PersistentCollection<?> getCollectionInstance() {
        return this.collectionInstance;
    }
    
    @Override
    public void load(final Consumer<List<Object>> loadingEntryConsumer) {
        loadingEntryConsumer.accept(this.loadingState);
    }
    
    @Override
    public <T> void load(final T arg1, final BiConsumer<T, List<Object>> loadingEntryConsumer) {
        loadingEntryConsumer.accept(arg1, this.loadingState);
    }
    
    @Override
    public void finishLoading(final ExecutionContext executionContext) {
        this.collectionInstance.injectLoadedState(this.getCollectionDescriptor().getAttributeMapping(), this.loadingState);
        final boolean hasNoQueuedAdds = this.collectionInstance.endRead();
        final SharedSessionContractImplementor session = executionContext.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final CollectionPersister collectionDescriptor = this.getCollectionDescriptor();
        ResultsHelper.finalizeCollectionLoading(persistenceContext, collectionDescriptor, this.collectionInstance, this.getKey(), hasNoQueuedAdds);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getCollectionDescriptor().getNavigableRole().getFullPath() + "#" + this.getKey();
    }
}
