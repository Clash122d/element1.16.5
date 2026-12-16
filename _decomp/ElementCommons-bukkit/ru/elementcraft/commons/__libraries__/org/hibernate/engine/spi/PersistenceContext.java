// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MarkerObject;
import java.util.Iterator;
import java.util.function.Supplier;
import org.checkerframework.dataflow.qual.SideEffectFree;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Map;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.LoadContexts;

public interface PersistenceContext
{
    public static final Object NO_ROW = new MarkerObject("NO_ROW");
    
    boolean isStateless();
    
    SharedSessionContractImplementor getSession();
    
    LoadContexts getLoadContexts();
    
    default boolean hasLoadContext() {
        this.getLoadContexts();
        return true;
    }
    
    PersistentCollection<?> useUnownedCollection(final CollectionKey p0);
    
    BatchFetchQueue getBatchFetchQueue();
    
    void clear();
    
    void setEntryStatus(final EntityEntry p0, final Status p1);
    
    void afterTransactionCompletion();
    
    Object[] getDatabaseSnapshot(final Object p0, final EntityPersister p1);
    
    Object[] getCachedDatabaseSnapshot(final EntityKey p0);
    
    Object getNaturalIdSnapshot(final Object p0, final EntityPersister p1);
    
    void addEntity(final EntityKey p0, final Object p1);
    
    Object getEntity(final EntityKey p0);
    
    boolean containsEntity(final EntityKey p0);
    
    Object removeEntity(final EntityKey p0);
    
    void addEntity(final EntityUniqueKey p0, final Object p1);
    
    Object getEntity(final EntityUniqueKey p0);
    
    EntityEntry getEntry(final Object p0);
    
    EntityEntry removeEntry(final Object p0);
    
    boolean isEntryFor(final Object p0);
    
    CollectionEntry getCollectionEntry(final PersistentCollection<?> p0);
    
    EntityEntry addEntity(final Object p0, final Status p1, final Object[] p2, final EntityKey p3, final Object p4, final LockMode p5, final boolean p6, final EntityPersister p7, final boolean p8);
    
    EntityEntry addEntry(final Object p0, final Status p1, final Object[] p2, final Object p3, final Object p4, final Object p5, final LockMode p6, final boolean p7, final EntityPersister p8, final boolean p9);
    
    boolean containsCollection(final PersistentCollection<?> p0);
    
    boolean containsProxy(final Object p0);
    
    boolean reassociateIfUninitializedProxy(final Object p0);
    
    void reassociateProxy(final Object p0, final Object p1);
    
    Object unproxy(final Object p0);
    
    Object unproxyAndReassociate(final Object p0);
    
    void checkUniqueness(final EntityKey p0, final Object p1);
    
    Object narrowProxy(final Object p0, final EntityPersister p1, final EntityKey p2, final Object p3);
    
    Object proxyFor(final EntityPersister p0, final EntityKey p1, final Object p2);
    
    Object proxyFor(final Object p0);
    
    Object proxyFor(final EntityHolder p0, final EntityPersister p1);
    
    @Deprecated(forRemoval = true)
    Object proxyFor(final EntityHolder p0);
    
    void addEnhancedProxy(final EntityKey p0, final PersistentAttributeInterceptable p1);
    
    Object getCollectionOwner(final Object p0, final CollectionPersister p1);
    
    Object getLoadedCollectionOwnerOrNull(final PersistentCollection<?> p0);
    
    Object getLoadedCollectionOwnerIdOrNull(final PersistentCollection<?> p0);
    
    void addUninitializedCollection(final CollectionPersister p0, final PersistentCollection<?> p1, final Object p2);
    
    void addUninitializedDetachedCollection(final CollectionPersister p0, final PersistentCollection<?> p1);
    
    void addNewCollection(final CollectionPersister p0, final PersistentCollection<?> p1);
    
    void addInitializedDetachedCollection(final CollectionPersister p0, final PersistentCollection<?> p1);
    
    CollectionEntry addInitializedCollection(final CollectionPersister p0, final PersistentCollection<?> p1, final Object p2);
    
    PersistentCollection<?> getCollection(final CollectionKey p0);
    
    void addNonLazyCollection(final PersistentCollection<?> p0);
    
    void initializeNonLazyCollections() throws HibernateException;
    
    PersistentCollection<?> getCollectionHolder(final Object p0);
    
    void addCollectionHolder(final PersistentCollection<?> p0);
    
    PersistentCollection<?> removeCollectionHolder(final Object p0);
    
    Serializable getSnapshot(final PersistentCollection<?> p0);
    
    Object getProxy(final EntityKey p0);
    
    void addProxy(final EntityKey p0, final Object p1);
    
    Object removeProxy(final EntityKey p0);
    
    @Incubating
    EntityHolder claimEntityHolderIfPossible(final EntityKey p0, final Object p1, final JdbcValuesSourceProcessingState p2, final EntityInitializer<?> p3);
    
    @Incubating
    EntityHolder addEntityHolder(final EntityKey p0, final Object p1);
    
    EntityHolder getEntityHolder(final EntityKey p0);
    
    boolean containsEntityHolder(final EntityKey p0);
    
    EntityHolder removeEntityHolder(final EntityKey p0);
    
    @Incubating
    void postLoad(final JdbcValuesSourceProcessingState p0, final Consumer<EntityHolder> p1);
    
    @Internal
    Map<EntityKey, Object> getEntitiesByKey();
    
    @Internal
    Map<EntityKey, EntityHolder> getEntityHoldersByKey();
    
    Map.Entry<Object, EntityEntry>[] reentrantSafeEntityEntries();
    
    int getNumberOfManagedEntities();
    
    @Internal
    Map<PersistentCollection<?>, CollectionEntry> getCollectionEntries();
    
    void forEachCollectionEntry(final BiConsumer<PersistentCollection<?>, CollectionEntry> p0, final boolean p1);
    
    @Deprecated
    Map<CollectionKey, PersistentCollection<?>> getCollectionsByKey();
    
    int getCascadeLevel();
    
    int incrementCascadeLevel();
    
    int decrementCascadeLevel();
    
    boolean isFlushing();
    
    void setFlushing(final boolean p0);
    
    void beforeLoad();
    
    void afterLoad();
    
    boolean isLoadFinished();
    
    @SideEffectFree
    String toString();
    
    Object getOwnerId(final String p0, final String p1, final Object p2, final Map p3);
    
    Object getIndexInOwner(final String p0, final String p1, final Object p2, final Map p3);
    
    void addNullProperty(final EntityKey p0, final String p1);
    
    boolean isPropertyNull(final EntityKey p0, final String p1);
    
    boolean isDefaultReadOnly();
    
    void setDefaultReadOnly(final boolean p0);
    
    boolean isReadOnly(final Object p0);
    
    void setReadOnly(final Object p0, final boolean p1);
    
    void replaceDelayedEntityIdentityInsertKeys(final EntityKey p0, final Object p1);
    
    @Internal
    void replaceEntityEntryRowId(final Object p0, final Object p1);
    
    void addChildParent(final Object p0, final Object p1);
    
    void removeChildParent(final Object p0);
    
    void registerInsertedKey(final EntityPersister p0, final Object p1);
    
    boolean wasInsertedDuringTransaction(final EntityPersister p0, final Object p1);
    
    boolean containsNullifiableEntityKey(final Supplier<EntityKey> p0);
    
    void registerNullifiableEntityKey(final EntityKey p0);
    
    boolean isNullifiableEntityKeysEmpty();
    
    boolean containsDeletedUnloadedEntityKey(final EntityKey p0);
    
    void registerDeletedUnloadedEntityKey(final EntityKey p0);
    
    void removeDeletedUnloadedEntityKey(final EntityKey p0);
    
    boolean containsDeletedUnloadedEntityKeys();
    
    int getCollectionEntriesSize();
    
    CollectionEntry removeCollectionEntry(final PersistentCollection<?> p0);
    
    void clearCollectionsByKey();
    
    PersistentCollection<?> addCollectionByKey(final CollectionKey p0, final PersistentCollection<?> p1);
    
    void removeCollectionByKey(final CollectionKey p0);
    
    Iterator<Object> managedEntitiesIterator();
    
    NaturalIdResolutions getNaturalIdResolutions();
    
    default EntityHolder detachEntity(final EntityKey key) {
        final EntityHolder entityHolder = this.removeEntityHolder(key);
        return entityHolder;
    }
}
