// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.NaturalIdResolutions;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.io.InvalidObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.Collection;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import java.util.function.BiConsumer;
import java.util.NoSuchElementException;
import java.util.Collections;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.LazyInitializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.NonUniqueObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.PersistentObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.EventListenerGroup;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.BatchFetchQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.LoadContexts;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.AssociationKey;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.IdentityMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityUniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;

public class StatefulPersistenceContext implements PersistenceContext
{
    private static final CoreMessageLogger LOG;
    private static final int INIT_COLL_SIZE = 8;
    private final SharedSessionContractImplementor session;
    private EntityEntryContext entityEntryContext;
    private HashMap<EntityKey, EntityHolderImpl> entitiesByKey;
    private HashMap<EntityUniqueKey, Object> entitiesByUniqueKey;
    private HashMap<EntityKey, Object> entitySnapshotsByKey;
    private IdentityHashMap<Object, PersistentCollection<?>> arrayHolders;
    private IdentityMap<PersistentCollection<?>, CollectionEntry> collectionEntries;
    private HashMap<CollectionKey, PersistentCollection<?>> collectionsByKey;
    private HashSet<EntityKey> nullifiableEntityKeys;
    private HashSet<EntityKey> deletedUnloadedEntityKeys;
    private HashSet<AssociationKey> nullAssociations;
    private ArrayList<PersistentCollection<?>> nonlazyCollections;
    private HashMap<CollectionKey, PersistentCollection<?>> unownedCollections;
    private IdentityHashMap<Object, Object> parentsByChild;
    private int cascading;
    private int loadCounter;
    private int removeOrphanBeforeUpdatesCounter;
    private boolean flushing;
    private boolean defaultReadOnly;
    private boolean hasNonReadOnlyEntities;
    private LoadContexts loadContexts;
    private BatchFetchQueue batchFetchQueue;
    private HashMap<String, HashSet<Object>> insertedKeysMap;
    private NaturalIdResolutionsImpl naturalIdResolutions;
    
    public StatefulPersistenceContext(final SharedSessionContractImplementor session) {
        this.session = session;
        this.entityEntryContext = new EntityEntryContext(this);
    }
    
    private Map<EntityKey, EntityHolderImpl> getOrInitializeEntitiesByKey() {
        if (this.entitiesByKey == null) {
            this.entitiesByKey = CollectionHelper.mapOfSize(8);
        }
        return this.entitiesByKey;
    }
    
    @Override
    public boolean isStateless() {
        return false;
    }
    
    @Override
    public SharedSessionContractImplementor getSession() {
        return this.session;
    }
    
    @Override
    public LoadContexts getLoadContexts() {
        if (this.loadContexts == null) {
            this.loadContexts = new LoadContexts(this);
        }
        return this.loadContexts;
    }
    
    @Override
    public boolean hasLoadContext() {
        return this.loadContexts != null;
    }
    
    @Override
    public PersistentCollection<?> useUnownedCollection(final CollectionKey key) {
        return (this.unownedCollections == null) ? null : this.unownedCollections.remove(key);
    }
    
    @Override
    public BatchFetchQueue getBatchFetchQueue() {
        if (this.batchFetchQueue == null) {
            this.batchFetchQueue = new BatchFetchQueue(this);
        }
        return this.batchFetchQueue;
    }
    
    @Override
    public void clear() {
        if (this.entitiesByKey != null) {
            for (final EntityHolderImpl value : this.entitiesByKey.values()) {
                if (value != null) {
                    value.state = EntityHolderState.DETACHED;
                    if (value.proxy == null) {
                        continue;
                    }
                    final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(value.proxy);
                    if (lazyInitializer == null) {
                        continue;
                    }
                    lazyInitializer.unsetSession();
                }
            }
        }
        final SharedSessionContractImplementor session = this.getSession();
        if (this.collectionEntries != null) {
            IdentityMap.onEachKey(this.collectionEntries, k -> k.unsetSession(session));
        }
        this.arrayHolders = null;
        this.entitiesByKey = null;
        this.entitiesByUniqueKey = null;
        this.entityEntryContext.clear();
        this.parentsByChild = null;
        this.entitySnapshotsByKey = null;
        this.collectionsByKey = null;
        this.nonlazyCollections = null;
        this.collectionEntries = null;
        this.unownedCollections = null;
        this.nullifiableEntityKeys = null;
        this.deletedUnloadedEntityKeys = null;
        if (this.batchFetchQueue != null) {
            this.batchFetchQueue.clear();
        }
        this.hasNonReadOnlyEntities = false;
        if (this.loadContexts != null) {
            this.loadContexts.cleanup();
        }
        this.naturalIdResolutions = null;
    }
    
    @Override
    public boolean isDefaultReadOnly() {
        return this.defaultReadOnly;
    }
    
    @Override
    public void setDefaultReadOnly(final boolean defaultReadOnly) {
        this.defaultReadOnly = defaultReadOnly;
    }
    
    @Override
    public void setEntryStatus(final EntityEntry entry, final Status status) {
        entry.setStatus(status);
        this.setHasNonReadOnlyEnties(status);
    }
    
    private void setHasNonReadOnlyEnties(final Status status) {
        if (status == Status.DELETED || status == Status.MANAGED || status == Status.SAVING) {
            this.hasNonReadOnlyEntities = true;
        }
    }
    
    @Override
    public void afterTransactionCompletion() {
        this.cleanUpInsertedKeysAfterTransaction();
        this.entityEntryContext.downgradeLocks();
    }
    
    @Override
    public Object[] getDatabaseSnapshot(final Object id, final EntityPersister persister) throws HibernateException {
        final EntityKey key = this.session.generateEntityKey(id, persister);
        final Object cached = (this.entitySnapshotsByKey == null) ? null : this.entitySnapshotsByKey.get(key);
        if (cached != null) {
            return (Object[])((cached == StatefulPersistenceContext.NO_ROW) ? null : cached);
        }
        final Object[] snapshot = persister.getDatabaseSnapshot(id, this.session);
        if (this.entitySnapshotsByKey == null) {
            this.entitySnapshotsByKey = CollectionHelper.mapOfSize(8);
        }
        this.entitySnapshotsByKey.put(key, (snapshot == null) ? StatefulPersistenceContext.NO_ROW : snapshot);
        return snapshot;
    }
    
    @Override
    public Object getNaturalIdSnapshot(final Object id, EntityPersister persister) throws HibernateException {
        if (!persister.hasNaturalIdentifier()) {
            return null;
        }
        persister = this.locateProperPersister(persister);
        final Object cachedValue = this.getNaturalIdResolutions().findCachedNaturalIdById(id, persister);
        if (cachedValue != null) {
            return cachedValue;
        }
        if (persister.getEntityMetamodel().hasImmutableNaturalId()) {
            final Object naturalIdFromDb = persister.getNaturalIdentifierSnapshot(id, this.session);
            this.naturalIdResolutions.cacheResolutionFromLoad(id, naturalIdFromDb, persister);
            return naturalIdFromDb;
        }
        final int[] props = persister.getNaturalIdentifierProperties();
        final Object[] entitySnapshot = this.getDatabaseSnapshot(id, persister);
        if (entitySnapshot == StatefulPersistenceContext.NO_ROW || entitySnapshot == null) {
            return null;
        }
        final Object[] naturalIdSnapshotSubSet = new Object[props.length];
        for (int i = 0; i < props.length; ++i) {
            naturalIdSnapshotSubSet[i] = entitySnapshot[props[i]];
        }
        this.naturalIdResolutions.cacheResolutionFromLoad(id, naturalIdSnapshotSubSet, persister);
        return naturalIdSnapshotSubSet;
    }
    
    private EntityPersister locateProperPersister(final EntityPersister persister) {
        return persister.getRootEntityDescriptor().getEntityPersister();
    }
    
    @Override
    public Object[] getCachedDatabaseSnapshot(final EntityKey key) {
        final Object snapshot = (this.entitySnapshotsByKey == null) ? null : this.entitySnapshotsByKey.get(key);
        if (snapshot == StatefulPersistenceContext.NO_ROW) {
            throw new IllegalStateException("persistence context reported no row snapshot for " + MessageHelper.infoString(key.getEntityName(), key.getIdentifier()));
        }
        return (Object[])snapshot;
    }
    
    @Override
    public EntityHolder claimEntityHolderIfPossible(final EntityKey key, final Object entity, final JdbcValuesSourceProcessingState processingState, final EntityInitializer<?> initializer) {
        final Map<EntityKey, EntityHolderImpl> entityHolderMap = this.getOrInitializeEntitiesByKey();
        final EntityHolderImpl oldHolder = entityHolderMap.get(key);
        EntityHolderImpl holder;
        if (oldHolder != null) {
            if (entity != null) {
                assert oldHolder.entity == entity;
                oldHolder.entity = entity;
            }
            if (oldHolder.entityInitializer != null || (oldHolder.entity != null && oldHolder.state != EntityHolderState.ENHANCED_PROXY && (processingState.getProcessingOptions().getEffectiveOptionalObject() == null || oldHolder.entity != processingState.getProcessingOptions().getEffectiveOptionalObject()))) {
                return oldHolder;
            }
            holder = oldHolder;
        }
        else {
            entityHolderMap.put(key, holder = EntityHolderImpl.forEntity(key, key.getPersister(), entity));
        }
        assert holder.entityInitializer == initializer;
        holder.entityInitializer = initializer;
        processingState.registerLoadingEntityHolder(holder);
        return holder;
    }
    
    @Override
    public EntityHolderImpl getEntityHolder(final EntityKey key) {
        return (this.entitiesByKey == null) ? null : this.entitiesByKey.get(key);
    }
    
    @Override
    public boolean containsEntityHolder(final EntityKey key) {
        return this.entitiesByKey != null && this.entitiesByKey.get(key) != null;
    }
    
    @Override
    public void postLoad(final JdbcValuesSourceProcessingState processingState, final Consumer<EntityHolder> holderConsumer) {
        final Callback callback = processingState.getExecutionContext().getCallback();
        if (processingState.getLoadingEntityHolders() != null) {
            final EventListenerGroup<PostLoadEventListener> listenerGroup = this.getSession().getFactory().getFastSessionServices().eventListenerGroup_POST_LOAD;
            final PostLoadEvent postLoadEvent = processingState.getPostLoadEvent();
            for (final EntityHolder holder : processingState.getLoadingEntityHolders()) {
                this.processLoadedEntityHolder(holder, listenerGroup, postLoadEvent, callback, holderConsumer);
            }
            processingState.getLoadingEntityHolders().clear();
        }
        if (processingState.getReloadedEntityHolders() != null) {
            for (final EntityHolder holder2 : processingState.getReloadedEntityHolders()) {
                this.processLoadedEntityHolder(holder2, null, null, callback, holderConsumer);
            }
            processingState.getReloadedEntityHolders().clear();
        }
    }
    
    private void processLoadedEntityHolder(final EntityHolder holder, final EventListenerGroup<PostLoadEventListener> listenerGroup, final PostLoadEvent postLoadEvent, final Callback callback, final Consumer<EntityHolder> holderConsumer) {
        if (holderConsumer != null) {
            holderConsumer.accept(holder);
        }
        if (holder.getEntity() == null) {
            this.entitiesByKey.remove(holder.getEntityKey());
            return;
        }
        if (postLoadEvent != null) {
            postLoadEvent.reset();
            postLoadEvent.setEntity(holder.getEntity()).setId(holder.getEntityKey().getIdentifier()).setPersister(holder.getDescriptor());
            listenerGroup.fireEventOnEachListener(postLoadEvent, PostLoadEventListener::onPostLoad);
        }
        if (callback != null) {
            callback.invokeAfterLoadActions(holder.getEntity(), holder.getDescriptor(), this.getSession());
        }
        ((EntityHolderImpl)holder).entityInitializer = null;
    }
    
    @Override
    public void addEntity(final EntityKey key, final Object entity) {
        this.addEntityHolder(key, entity);
    }
    
    @Override
    public EntityHolder addEntityHolder(final EntityKey key, final Object entity) {
        final Map<EntityKey, EntityHolderImpl> entityHolderMap = this.getOrInitializeEntitiesByKey();
        final EntityHolderImpl oldHolder = entityHolderMap.get(key);
        EntityHolderImpl holder;
        if (oldHolder != null) {
            oldHolder.entity = entity;
            holder = oldHolder;
        }
        else {
            entityHolderMap.put(key, holder = EntityHolderImpl.forEntity(key, key.getPersister(), entity));
        }
        holder.state = EntityHolderState.INITIALIZED;
        final BatchFetchQueue fetchQueue = this.batchFetchQueue;
        if (fetchQueue != null) {
            fetchQueue.removeBatchLoadableEntityKey(key);
        }
        return holder;
    }
    
    @Override
    public Object getEntity(final EntityKey key) {
        final EntityHolderImpl holder = (this.entitiesByKey == null) ? null : this.entitiesByKey.get(key);
        return (holder == null || holder.state == EntityHolderState.UNINITIALIZED) ? null : holder.entity;
    }
    
    @Override
    public boolean containsEntity(final EntityKey key) {
        final EntityHolderImpl holder = (this.entitiesByKey == null) ? null : this.entitiesByKey.get(key);
        return holder != null && holder.entity != null && holder.state != EntityHolderState.UNINITIALIZED;
    }
    
    @Override
    public Object removeEntity(final EntityKey key) {
        final EntityHolderImpl holder = this.removeEntityHolder(key);
        if (holder != null) {
            final Object entity = holder.entity;
            if (holder.proxy != null) {
                holder.entity = null;
                holder.state = EntityHolderState.UNINITIALIZED;
                this.entitiesByKey.put(key, holder);
            }
            return entity;
        }
        return null;
    }
    
    @Override
    public EntityHolderImpl removeEntityHolder(final EntityKey key) {
        EntityHolderImpl holder;
        if (this.entitiesByKey != null) {
            holder = this.entitiesByKey.remove(key);
            if (this.entitiesByUniqueKey != null) {
                final Object entity = (holder == null) ? null : holder.entity;
                final Iterator<?> itr = this.entitiesByUniqueKey.values().iterator();
                while (itr.hasNext()) {
                    if (itr.next() == entity) {
                        itr.remove();
                    }
                }
            }
        }
        else {
            holder = null;
        }
        this.parentsByChild = null;
        if (this.entitySnapshotsByKey != null) {
            this.entitySnapshotsByKey.remove(key);
        }
        if (this.nullifiableEntityKeys != null) {
            this.nullifiableEntityKeys.remove(key);
        }
        final BatchFetchQueue fetchQueue = this.batchFetchQueue;
        if (fetchQueue != null) {
            fetchQueue.removeBatchLoadableEntityKey(key);
            fetchQueue.removeSubselect(key);
        }
        return holder;
    }
    
    @Override
    public Object getEntity(final EntityUniqueKey euk) {
        return (this.entitiesByUniqueKey == null) ? null : this.entitiesByUniqueKey.get(euk);
    }
    
    @Override
    public void addEntity(final EntityUniqueKey euk, final Object entity) {
        if (this.entitiesByUniqueKey == null) {
            this.entitiesByUniqueKey = CollectionHelper.mapOfSize(8);
        }
        this.entitiesByUniqueKey.put(euk, entity);
    }
    
    @Override
    public EntityEntry getEntry(final Object entity) {
        return this.entityEntryContext.getEntityEntry(entity);
    }
    
    @Override
    public EntityEntry removeEntry(final Object entity) {
        return this.entityEntryContext.removeEntityEntry(entity);
    }
    
    @Override
    public boolean isEntryFor(final Object entity) {
        return this.entityEntryContext.hasEntityEntry(entity);
    }
    
    @Override
    public CollectionEntry getCollectionEntry(final PersistentCollection<?> coll) {
        return (this.collectionEntries == null) ? null : this.collectionEntries.get(coll);
    }
    
    @Override
    public EntityEntry addEntity(final Object entity, final Status status, final Object[] loadedState, final EntityKey entityKey, final Object version, final LockMode lockMode, final boolean existsInDatabase, final EntityPersister persister, final boolean disableVersionIncrement) {
        final EntityHolder entityHolder = this.addEntityHolder(entityKey, entity);
        final EntityEntry entityEntry = this.addEntry(entity, status, loadedState, null, entityKey.getIdentifier(), version, lockMode, existsInDatabase, persister, disableVersionIncrement);
        entityHolder.setEntityEntry(entityEntry);
        return entityEntry;
    }
    
    @Override
    public EntityEntry addEntry(final Object entity, final Status status, final Object[] loadedState, final Object rowId, final Object id, final Object version, final LockMode lockMode, final boolean existsInDatabase, final EntityPersister persister, final boolean disableVersionIncrement) {
        assert lockMode != null;
        EntityEntry e;
        if (persister.getEntityEntryFactory() instanceof MutableEntityEntryFactory) {
            e = ((MutableEntityEntryFactory)persister.getEntityEntryFactory()).createEntityEntry(status, loadedState, rowId, id, version, lockMode, existsInDatabase, persister, disableVersionIncrement, this);
        }
        else {
            e = ((ImmutableEntityEntryFactory)persister.getEntityEntryFactory()).createEntityEntry(status, loadedState, rowId, id, version, lockMode, existsInDatabase, persister, disableVersionIncrement, this);
        }
        this.entityEntryContext.addEntityEntry(entity, e);
        this.setHasNonReadOnlyEnties(status);
        return e;
    }
    
    public EntityEntry addReferenceEntry(final Object entity, final Status status) {
        final EntityEntry entityEntry = ManagedTypeHelper.asManagedEntity(entity).$$_hibernate_getEntityEntry();
        entityEntry.setStatus(status);
        this.entityEntryContext.addEntityEntry(entity, entityEntry);
        this.setHasNonReadOnlyEnties(status);
        return entityEntry;
    }
    
    @Override
    public boolean containsCollection(final PersistentCollection<?> collection) {
        return this.collectionEntries != null && this.collectionEntries.containsKey(collection);
    }
    
    @Override
    public boolean containsProxy(final Object entity) {
        if (this.entitiesByKey != null) {
            for (final EntityHolderImpl holder : this.entitiesByKey.values()) {
                if (holder.proxy == entity) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean reassociateIfUninitializedProxy(final Object value) throws MappingException {
        if (!Hibernate.isInitialized(value)) {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(value);
            if (lazyInitializer != null) {
                this.reassociateProxy(lazyInitializer, ManagedTypeHelper.asHibernateProxy(value));
                return true;
            }
            if (ManagedTypeHelper.isPersistentAttributeInterceptable(value)) {
                final PersistentAttributeInterceptable bytecodeProxy = ManagedTypeHelper.asPersistentAttributeInterceptable(value);
                final BytecodeLazyAttributeInterceptor interceptor = (BytecodeLazyAttributeInterceptor)bytecodeProxy.$$_hibernate_getInterceptor();
                if (interceptor != null) {
                    interceptor.setSession(this.getSession());
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void reassociateProxy(final Object value, final Object id) throws MappingException {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(value);
        if (lazyInitializer != null) {
            StatefulPersistenceContext.LOG.debugf("Setting proxy identifier: %s", id);
            lazyInitializer.setIdentifier(id);
            this.reassociateProxy(lazyInitializer, ManagedTypeHelper.asHibernateProxy(value));
        }
    }
    
    private void reassociateProxy(final LazyInitializer li, final HibernateProxy proxy) {
        if (li.getSession() != this.getSession()) {
            final EntityPersister persister = this.session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(li.getEntityName());
            final EntityKey key = this.session.generateEntityKey(li.getInternalIdentifier(), persister);
            final Map<EntityKey, EntityHolderImpl> entityHolderMap = this.getOrInitializeEntitiesByKey();
            final EntityHolderImpl oldHolder = entityHolderMap.get(key);
            if (oldHolder != null) {
                if (oldHolder.proxy == null) {
                    oldHolder.proxy = proxy;
                }
            }
            else {
                entityHolderMap.put(key, EntityHolderImpl.forProxy(key, persister, proxy));
            }
            proxy.getHibernateLazyInitializer().setSession(this.session);
        }
    }
    
    @Override
    public Object unproxy(final Object maybeProxy) throws HibernateException {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(maybeProxy);
        if (lazyInitializer == null) {
            return maybeProxy;
        }
        if (lazyInitializer.isUninitialized()) {
            throw new PersistentObjectException("object was an uninitialized proxy for " + lazyInitializer.getEntityName());
        }
        return lazyInitializer.getImplementation();
    }
    
    @Override
    public Object unproxyAndReassociate(final Object maybeProxy) throws HibernateException {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(maybeProxy);
        if (lazyInitializer != null) {
            this.reassociateProxy(lazyInitializer, ManagedTypeHelper.asHibernateProxy(maybeProxy));
            return lazyInitializer.getImplementation();
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(maybeProxy)) {
            final PersistentAttributeInterceptable interceptable = ManagedTypeHelper.asPersistentAttributeInterceptable(maybeProxy);
            final PersistentAttributeInterceptor interceptor = interceptable.$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                ((EnhancementAsProxyLazinessInterceptor)interceptor).forceInitialize(maybeProxy, null);
            }
            return maybeProxy;
        }
        return maybeProxy;
    }
    
    @Override
    public void checkUniqueness(final EntityKey key, final Object object) throws HibernateException {
        final Object entity = this.getEntity(key);
        if (entity == object) {
            throw new AssertionFailure("object already associated, but no entry was found");
        }
        if (entity != null) {
            throw new NonUniqueObjectException(key.getIdentifier(), key.getEntityName());
        }
    }
    
    @Override
    public Object narrowProxy(final Object proxy, final EntityPersister persister, final EntityKey key, final Object object) throws HibernateException {
        final Class<?> concreteProxyClass = persister.getConcreteProxyClass();
        final boolean alreadyNarrow = concreteProxyClass.isInstance(proxy);
        if (alreadyNarrow) {
            if (object != null) {
                HibernateProxy.extractLazyInitializer(proxy).setImplementation(object);
            }
            return proxy;
        }
        StatefulPersistenceContext.LOG.narrowingProxy(concreteProxyClass);
        if (object != null) {
            this.removeProxyByKey(key);
            return object;
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
        if (!lazyInitializer.isUninitialized()) {
            final Object impl = lazyInitializer.getImplementation();
            if (concreteProxyClass.isInstance(impl)) {
                this.removeProxyByKey(key);
                return impl;
            }
        }
        final HibernateProxy narrowedProxy = ManagedTypeHelper.asHibernateProxy(persister.createProxy(key.getIdentifier(), this.session));
        final boolean readOnlyOrig = lazyInitializer.isReadOnly();
        narrowedProxy.getHibernateLazyInitializer().setReadOnly(readOnlyOrig);
        return narrowedProxy;
    }
    
    private Object removeProxyByKey(final EntityKey key) {
        final EntityHolderImpl entityHolder;
        if (this.entitiesByKey != null && (entityHolder = this.entitiesByKey.get(key)) != null) {
            final Object proxy = entityHolder.proxy;
            entityHolder.proxy = null;
            return proxy;
        }
        return null;
    }
    
    @Override
    public Object proxyFor(final EntityPersister persister, final EntityKey key, final Object impl) throws HibernateException {
        if (!persister.hasProxy()) {
            return impl;
        }
        final Object proxy = this.getProxy(key);
        return (proxy != null) ? this.narrowProxy(proxy, persister, key, impl) : impl;
    }
    
    @Override
    public Object proxyFor(final Object impl) throws HibernateException {
        final EntityEntry e = this.getEntry(impl);
        if (e == null) {
            return impl;
        }
        return this.proxyFor(e.getPersister(), e.getEntityKey(), impl);
    }
    
    @Override
    public Object proxyFor(final EntityHolder holder) throws HibernateException {
        return this.proxyFor(holder, holder.getDescriptor());
    }
    
    @Override
    public Object proxyFor(final EntityHolder holder, final EntityPersister persister) {
        final Object proxy = holder.getProxy();
        return (proxy != null && persister.hasProxy()) ? this.narrowProxy(proxy, persister, holder.getEntityKey(), holder.getEntity()) : holder.getEntity();
    }
    
    @Override
    public void addEnhancedProxy(final EntityKey key, final PersistentAttributeInterceptable entity) {
        final Map<EntityKey, EntityHolderImpl> entityHolderMap = this.getOrInitializeEntitiesByKey();
        final EntityHolderImpl oldHolder = entityHolderMap.get(key);
        EntityHolderImpl holder;
        if (oldHolder != null) {
            oldHolder.entity = entity;
            holder = oldHolder;
        }
        else {
            entityHolderMap.put(key, holder = EntityHolderImpl.forEntity(key, key.getPersister(), entity));
        }
        holder.state = EntityHolderState.ENHANCED_PROXY;
    }
    
    @Override
    public Object getCollectionOwner(final Object key, final CollectionPersister collectionPersister) throws MappingException {
        final EntityPersister ownerPersister = collectionPersister.getOwnerEntityPersister();
        if (ownerPersister.getIdentifierType().getReturnedClass().isInstance(key)) {
            return this.getEntity(this.session.generateEntityKey(key, collectionPersister.getOwnerEntityPersister()));
        }
        if (ownerPersister.isInstance(key)) {
            final Object ownerId = ownerPersister.getIdentifier(key, this.session);
            if (ownerId == null) {
                return null;
            }
            return this.getEntity(this.session.generateEntityKey(ownerId, ownerPersister));
        }
        else {
            final CollectionType collectionType = collectionPersister.getCollectionType();
            if (collectionType.getLHSPropertyName() == null) {
                return this.getEntity(this.session.generateEntityKey(key, collectionPersister.getOwnerEntityPersister()));
            }
            final Object owner = this.getEntity(new EntityUniqueKey(ownerPersister.getEntityName(), collectionType.getLHSPropertyName(), key, collectionPersister.getKeyType(), this.session.getFactory()));
            if (owner != null) {
                return owner;
            }
            final Object ownerId2 = ownerPersister.getIdByUniqueKey(key, collectionType.getLHSPropertyName(), this.session);
            return this.getEntity(this.session.generateEntityKey(ownerId2, ownerPersister));
        }
    }
    
    @Override
    public Object getLoadedCollectionOwnerOrNull(final PersistentCollection<?> collection) {
        final CollectionEntry ce = this.getCollectionEntry(collection);
        if (ce == null || ce.getLoadedPersister() == null) {
            return null;
        }
        Object loadedOwner = null;
        final Object entityId = this.getLoadedCollectionOwnerIdOrNull(ce);
        if (entityId != null) {
            loadedOwner = this.getCollectionOwner(entityId, ce.getLoadedPersister());
        }
        return loadedOwner;
    }
    
    @Override
    public Object getLoadedCollectionOwnerIdOrNull(final PersistentCollection<?> collection) {
        return this.getLoadedCollectionOwnerIdOrNull(this.getCollectionEntry(collection));
    }
    
    private Object getLoadedCollectionOwnerIdOrNull(final CollectionEntry ce) {
        if (ce == null || ce.getLoadedKey() == null || ce.getLoadedPersister() == null) {
            return null;
        }
        return ce.getLoadedPersister().getCollectionType().getIdOfOwnerOrNull(ce.getLoadedKey(), this.session);
    }
    
    @Override
    public void addUninitializedCollection(final CollectionPersister persister, final PersistentCollection<?> collection, final Object id) {
        final CollectionEntry ce = new CollectionEntry(collection, persister, id, this.flushing);
        this.addCollection(collection, ce, id);
        if (this.session.getLoadQueryInfluencers().effectivelyBatchLoadable(persister)) {
            this.getBatchFetchQueue().addBatchLoadableCollection(collection, ce);
        }
    }
    
    @Override
    public void addUninitializedDetachedCollection(final CollectionPersister persister, final PersistentCollection<?> collection) {
        final Object key = collection.getKey();
        assert key != null;
        final CollectionEntry ce = new CollectionEntry(persister, key);
        this.addCollection(collection, ce, key);
        if (this.session.getLoadQueryInfluencers().effectivelyBatchLoadable(persister)) {
            this.getBatchFetchQueue().addBatchLoadableCollection(collection, ce);
        }
    }
    
    @Override
    public void addNewCollection(final CollectionPersister persister, final PersistentCollection<?> collection) throws HibernateException {
        this.addCollection(collection, persister);
    }
    
    private void addCollection(final PersistentCollection<?> coll, final CollectionEntry entry, final Object key) {
        this.getOrInitializeCollectionEntries().put(coll, entry);
        final CollectionKey collectionKey = new CollectionKey(entry.getLoadedPersister(), key);
        final PersistentCollection<?> old = this.addCollectionByKey(collectionKey, coll);
        if (old != null) {
            if (old == coll) {
                throw new AssertionFailure("bug adding collection twice");
            }
            old.unsetSession(this.session);
            if (this.collectionEntries != null) {
                this.collectionEntries.remove(old);
            }
        }
    }
    
    private IdentityMap<PersistentCollection<?>, CollectionEntry> getOrInitializeCollectionEntries() {
        if (this.collectionEntries == null) {
            this.collectionEntries = IdentityMap.instantiateSequenced(8);
        }
        return this.collectionEntries;
    }
    
    private void addCollection(final PersistentCollection<?> collection, final CollectionPersister persister) {
        final CollectionEntry ce = new CollectionEntry(persister, collection);
        this.getOrInitializeCollectionEntries().put(collection, ce);
    }
    
    @Override
    public void addInitializedDetachedCollection(final CollectionPersister collectionPersister, final PersistentCollection<?> collection) throws HibernateException {
        if (collection.isUnreferenced() || collection.getKey() == null) {
            this.addCollection(collection, collectionPersister);
        }
        else {
            final CollectionEntry ce = new CollectionEntry(collection, this.session.getFactory());
            this.addCollection(collection, ce, collection.getKey());
        }
    }
    
    @Override
    public CollectionEntry addInitializedCollection(final CollectionPersister persister, final PersistentCollection<?> collection, final Object id) throws HibernateException {
        final CollectionEntry ce = new CollectionEntry(collection, persister, id, this.flushing);
        ce.postInitialize(collection, this.session);
        this.addCollection(collection, ce, id);
        return ce;
    }
    
    @Override
    public PersistentCollection<?> getCollection(final CollectionKey collectionKey) {
        return (this.collectionsByKey == null) ? null : this.collectionsByKey.get(collectionKey);
    }
    
    @Override
    public void addNonLazyCollection(final PersistentCollection<?> collection) {
        if (this.nonlazyCollections == null) {
            this.nonlazyCollections = new ArrayList<PersistentCollection<?>>(8);
        }
        this.nonlazyCollections.add(collection);
    }
    
    @Override
    public void initializeNonLazyCollections() throws HibernateException {
        this.initializeNonLazyCollections(LazyInitializable::forceInitialization);
    }
    
    protected void initializeNonLazyCollections(final Consumer<PersistentCollection<?>> initializeAction) {
        if (this.loadCounter == 0) {
            StatefulPersistenceContext.LOG.trace("Initializing non-lazy collections");
            ++this.loadCounter;
            try {
                int size;
                while (this.nonlazyCollections != null && (size = this.nonlazyCollections.size()) > 0) {
                    initializeAction.accept(this.nonlazyCollections.remove(size - 1));
                }
            }
            finally {
                --this.loadCounter;
                this.clearNullProperties();
            }
        }
    }
    
    @Override
    public PersistentCollection<?> getCollectionHolder(final Object array) {
        return (this.arrayHolders == null) ? null : this.arrayHolders.get(array);
    }
    
    @Override
    public void addCollectionHolder(final PersistentCollection<?> holder) {
        if (this.arrayHolders == null) {
            this.arrayHolders = new IdentityHashMap<Object, PersistentCollection<?>>(8);
        }
        this.arrayHolders.put(holder.getValue(), holder);
    }
    
    @Override
    public PersistentCollection<?> removeCollectionHolder(final Object array) {
        return (this.arrayHolders != null) ? this.arrayHolders.remove(array) : null;
    }
    
    @Override
    public Serializable getSnapshot(final PersistentCollection<?> coll) {
        return this.getCollectionEntry(coll).getSnapshot();
    }
    
    @Override
    public Object getProxy(final EntityKey key) {
        final EntityHolderImpl holder = (this.entitiesByKey == null) ? null : this.entitiesByKey.get(key);
        return (holder == null) ? null : holder.proxy;
    }
    
    @Override
    public void addProxy(final EntityKey key, final Object proxy) {
        final Map<EntityKey, EntityHolderImpl> entityHolderMap = this.getOrInitializeEntitiesByKey();
        final EntityHolderImpl holder = entityHolderMap.get(key);
        if (holder != null) {
            holder.proxy = proxy;
        }
        else {
            entityHolderMap.put(key, EntityHolderImpl.forProxy(key, key.getPersister(), proxy));
        }
    }
    
    @Override
    public Object removeProxy(final EntityKey key) {
        final BatchFetchQueue fetchQueue = this.batchFetchQueue;
        if (fetchQueue != null) {
            fetchQueue.removeBatchLoadableEntityKey(key);
            fetchQueue.removeSubselect(key);
        }
        return this.removeProxyByKey(key);
    }
    
    @Deprecated
    @Override
    public Map<EntityKey, Object> getEntitiesByKey() {
        if (this.entitiesByKey == null) {
            return Collections.emptyMap();
        }
        final HashMap<EntityKey, Object> result = CollectionHelper.mapOfSize(this.entitiesByKey.size());
        for (final Map.Entry<EntityKey, EntityHolderImpl> entry : this.entitiesByKey.entrySet()) {
            if (entry.getValue().entity != null) {
                result.put(entry.getKey(), entry.getValue().entity);
            }
        }
        return result;
    }
    
    @Override
    public Map<EntityKey, EntityHolder> getEntityHoldersByKey() {
        return (Map<EntityKey, EntityHolder>)this.entitiesByKey;
    }
    
    @Override
    public Iterator<Object> managedEntitiesIterator() {
        if (this.entitiesByKey == null) {
            return Collections.emptyIterator();
        }
        final Iterator<EntityHolderImpl> iterator = this.entitiesByKey.values().iterator();
        final Iterator<Object> iter = new Iterator<Object>() {
            Object next;
            
            void prepareNext() {
                this.next = null;
                while (iterator.hasNext()) {
                    final EntityHolderImpl next = iterator.next();
                    if (next.entity != null) {
                        this.next = next.entity;
                        break;
                    }
                }
            }
            
            @Override
            public boolean hasNext() {
                return this.next != null;
            }
            
            @Override
            public Object next() {
                final Object next = this.next;
                if (next == null) {
                    throw new NoSuchElementException();
                }
                this.prepareNext();
                return next;
            }
        };
        iter.prepareNext();
        return iter;
    }
    
    @Override
    public int getNumberOfManagedEntities() {
        return this.entityEntryContext.getNumberOfManagedEntities();
    }
    
    @Deprecated
    @Override
    public Map<PersistentCollection<?>, CollectionEntry> getCollectionEntries() {
        return this.collectionEntries;
    }
    
    @Override
    public void forEachCollectionEntry(final BiConsumer<PersistentCollection<?>, CollectionEntry> action, final boolean concurrent) {
        if (this.collectionEntries != null) {
            if (concurrent) {
                for (final Map.Entry<PersistentCollection<?>, CollectionEntry> entry : IdentityMap.concurrentEntries(this.collectionEntries)) {
                    action.accept(entry.getKey(), entry.getValue());
                }
            }
            else {
                this.collectionEntries.forEach(action);
            }
        }
    }
    
    @Override
    public Map<CollectionKey, PersistentCollection<?>> getCollectionsByKey() {
        return (this.collectionsByKey == null) ? Collections.emptyMap() : this.collectionsByKey;
    }
    
    @Override
    public int getCascadeLevel() {
        return this.cascading;
    }
    
    @Override
    public int incrementCascadeLevel() {
        return ++this.cascading;
    }
    
    @Override
    public int decrementCascadeLevel() {
        return --this.cascading;
    }
    
    @Override
    public boolean isFlushing() {
        return this.flushing;
    }
    
    @Override
    public void setFlushing(final boolean flushing) {
        final boolean afterFlush = this.flushing && !flushing;
        this.flushing = flushing;
        if (afterFlush) {
            this.getNaturalIdResolutions().cleanupFromSynchronizations();
        }
    }
    
    public boolean isRemovingOrphanBeforeUpates() {
        return this.removeOrphanBeforeUpdatesCounter > 0;
    }
    
    public void beginRemoveOrphanBeforeUpdates() {
        if (this.getCascadeLevel() < 1) {
            throw new IllegalStateException("Attempt to remove orphan when not cascading.");
        }
        if (this.removeOrphanBeforeUpdatesCounter >= this.getCascadeLevel()) {
            throw new IllegalStateException(String.format("Cascade level [%d] is out of sync with removeOrphanBeforeUpdatesCounter [%d] before incrementing removeOrphanBeforeUpdatesCounter", this.getCascadeLevel(), this.removeOrphanBeforeUpdatesCounter));
        }
        ++this.removeOrphanBeforeUpdatesCounter;
    }
    
    public void endRemoveOrphanBeforeUpdates() {
        if (this.getCascadeLevel() < 1) {
            throw new IllegalStateException("Finished removing orphan when not cascading.");
        }
        if (this.removeOrphanBeforeUpdatesCounter > this.getCascadeLevel()) {
            throw new IllegalStateException(String.format("Cascade level [%d] is out of sync with removeOrphanBeforeUpdatesCounter [%d] before decrementing removeOrphanBeforeUpdatesCounter", this.getCascadeLevel(), this.removeOrphanBeforeUpdatesCounter));
        }
        --this.removeOrphanBeforeUpdatesCounter;
    }
    
    @Override
    public void beforeLoad() {
        ++this.loadCounter;
    }
    
    @Override
    public void afterLoad() {
        --this.loadCounter;
    }
    
    @Override
    public boolean isLoadFinished() {
        return this.loadCounter == 0;
    }
    
    @Override
    public String toString() {
        final String entityKeySet = (this.entitiesByKey == null) ? "[]" : this.entitiesByKey.keySet().toString();
        final String collectionsKeySet = (this.collectionsByKey == null) ? "[]" : this.collectionsByKey.keySet().toString();
        return "PersistenceContext[entityKeys=" + entityKeySet + ", collectionKeys=" + collectionsKeySet;
    }
    
    @Override
    public Map.Entry<Object, EntityEntry>[] reentrantSafeEntityEntries() {
        return this.entityEntryContext.reentrantSafeEntityEntries();
    }
    
    @Override
    public Object getOwnerId(final String entityName, final String propertyName, final Object childEntity, final Map mergeMap) {
        final String collectionRole = entityName + "." + propertyName;
        final MappingMetamodelImplementor mappingMetamodel = this.session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        final EntityPersister persister = mappingMetamodel.getEntityDescriptor(entityName);
        final CollectionPersister collectionPersister = mappingMetamodel.getCollectionDescriptor(collectionRole);
        final Object parent = this.getParentsByChild(childEntity);
        if (parent != null) {
            final EntityEntry entityEntry = this.entityEntryContext.getEntityEntry(parent);
            if (persister.isSubclassEntityName(entityEntry.getEntityName()) && this.isFoundInParent(propertyName, childEntity, persister, collectionPersister, parent)) {
                return this.getEntry(parent).getId();
            }
            this.removeChildParent(childEntity);
        }
        for (final Map.Entry<Object, EntityEntry> me : this.reentrantSafeEntityEntries()) {
            final EntityEntry entityEntry2 = me.getValue();
            if (persister.isSubclassEntityName(entityEntry2.getEntityName())) {
                final Object entityEntryInstance = me.getKey();
                boolean found = this.isFoundInParent(propertyName, childEntity, persister, collectionPersister, entityEntryInstance);
                if (!found && mergeMap != null) {
                    final Object unmergedInstance = mergeMap.get(entityEntryInstance);
                    final Object unmergedChild = mergeMap.get(childEntity);
                    if (unmergedInstance != null && unmergedChild != null) {
                        found = this.isFoundInParent(propertyName, unmergedChild, persister, collectionPersister, unmergedInstance);
                        StatefulPersistenceContext.LOG.debugf("Detached object being merged (corresponding with a managed entity) has a collection that [%s] the detached child.", found ? "contains" : "does not contain");
                    }
                }
                if (found) {
                    return entityEntry2.getId();
                }
            }
        }
        if (mergeMap != null) {
            for (final Object o : mergeMap.entrySet()) {
                final Map.Entry<?, ?> mergeMapEntry = (Map.Entry<?, ?>)o;
                final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(mergeMapEntry.getKey());
                if (lazyInitializer != null && persister.isSubclassEntityName(lazyInitializer.getEntityName())) {
                    final HibernateProxy proxy = ManagedTypeHelper.asHibernateProxy(mergeMapEntry.getKey());
                    boolean found2 = this.isFoundInParent(propertyName, childEntity, persister, collectionPersister, mergeMap.get(proxy));
                    StatefulPersistenceContext.LOG.debugf("Detached proxy being merged has a collection that [%s] the managed child.", found2 ? "contains" : "does not contain");
                    if (!found2) {
                        found2 = this.isFoundInParent(propertyName, mergeMap.get(childEntity), persister, collectionPersister, mergeMap.get(proxy));
                        StatefulPersistenceContext.LOG.debugf("Detached proxy being merged has a collection that [%s] the detached child being merged..", found2 ? "contains" : "does not contain");
                    }
                    if (found2) {
                        return proxy.getHibernateLazyInitializer().getInternalIdentifier();
                    }
                    continue;
                }
            }
        }
        return null;
    }
    
    private Object getParentsByChild(final Object childEntity) {
        if (this.parentsByChild != null) {
            return this.parentsByChild.get(childEntity);
        }
        return null;
    }
    
    private boolean isFoundInParent(final String property, final Object childEntity, final EntityPersister persister, final CollectionPersister collectionPersister, final Object potentialParent) {
        final Object collection = persister.getPropertyValue(potentialParent, property);
        return collection != null && Hibernate.isInitialized(collection) && collectionPersister.getCollectionType().contains(collection, childEntity, this.session);
    }
    
    @Override
    public Object getIndexInOwner(final String entity, final String property, final Object childEntity, final Map mergeMap) {
        final MappingMetamodelImplementor metamodel = this.session.getFactory().getRuntimeMetamodels().getMappingMetamodel();
        final EntityPersister persister = metamodel.getEntityDescriptor(entity);
        final CollectionPersister cp = metamodel.getCollectionDescriptor(entity + "." + property);
        final boolean debugEnabled = StatefulPersistenceContext.LOG.isDebugEnabled();
        final Object parent = this.getParentsByChild(childEntity);
        if (parent != null) {
            final EntityEntry entityEntry = this.entityEntryContext.getEntityEntry(parent);
            if (persister.isSubclassEntityName(entityEntry.getEntityName())) {
                Object index = this.getIndexInParent(property, childEntity, persister, cp, parent);
                if (index == null && mergeMap != null) {
                    final Object unMergedInstance = mergeMap.get(parent);
                    final Object unMergedChild = mergeMap.get(childEntity);
                    if (unMergedInstance != null && unMergedChild != null) {
                        index = this.getIndexInParent(property, unMergedChild, persister, cp, unMergedInstance);
                        if (debugEnabled) {
                            StatefulPersistenceContext.LOG.debugf("A detached object being merged (corresponding to a parent in parentsByChild) has an indexed collection that [%s] the detached child being merged. ", (index != null) ? "contains" : "does not contain");
                        }
                    }
                }
                if (index != null) {
                    return index;
                }
            }
            else {
                this.removeChildParent(childEntity);
            }
        }
        for (final Map.Entry<Object, EntityEntry> me : this.reentrantSafeEntityEntries()) {
            final EntityEntry ee = me.getValue();
            if (persister.isSubclassEntityName(ee.getEntityName())) {
                final Object instance = me.getKey();
                Object index2 = this.getIndexInParent(property, childEntity, persister, cp, instance);
                if (index2 == null && mergeMap != null) {
                    final Object unMergedInstance2 = mergeMap.get(instance);
                    final Object unMergedChild2 = mergeMap.get(childEntity);
                    if (unMergedInstance2 != null && unMergedChild2 != null) {
                        index2 = this.getIndexInParent(property, unMergedChild2, persister, cp, unMergedInstance2);
                        if (debugEnabled) {
                            StatefulPersistenceContext.LOG.debugf("A detached object being merged (corresponding to a managed entity) has an indexed collection that [%s] the detached child being merged. ", (index2 != null) ? "contains" : "does not contain");
                        }
                    }
                }
                if (index2 != null) {
                    return index2;
                }
            }
        }
        return null;
    }
    
    private Object getIndexInParent(final String property, final Object childEntity, final EntityPersister persister, final CollectionPersister collectionPersister, final Object potentialParent) {
        final Object collection = persister.getPropertyValue(potentialParent, property);
        if (collection != null && Hibernate.isInitialized(collection)) {
            return collectionPersister.getCollectionType().indexOf(collection, childEntity);
        }
        return null;
    }
    
    @Override
    public void addNullProperty(final EntityKey ownerKey, final String propertyName) {
        if (this.nullAssociations == null) {
            this.nullAssociations = CollectionHelper.setOfSize(8);
        }
        this.nullAssociations.add(new AssociationKey(ownerKey, propertyName));
    }
    
    @Override
    public boolean isPropertyNull(final EntityKey ownerKey, final String propertyName) {
        return this.nullAssociations != null && this.nullAssociations.contains(new AssociationKey(ownerKey, propertyName));
    }
    
    private void clearNullProperties() {
        this.nullAssociations = null;
    }
    
    @Override
    public boolean isReadOnly(final Object entityOrProxy) {
        if (entityOrProxy == null) {
            throw new AssertionFailure("object must be non-null.");
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entityOrProxy);
        boolean isReadOnly;
        if (lazyInitializer != null) {
            isReadOnly = lazyInitializer.isReadOnly();
        }
        else {
            final EntityEntry ee = this.getEntry(entityOrProxy);
            if (ee == null) {
                throw new TransientObjectException("Instance was not associated with this persistence context");
            }
            isReadOnly = ee.isReadOnly();
        }
        return isReadOnly;
    }
    
    @Override
    public void setReadOnly(final Object object, final boolean readOnly) {
        if (object == null) {
            throw new AssertionFailure("object must be non-null.");
        }
        if (this.isReadOnly(object) == readOnly) {
            return;
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            this.setProxyReadOnly(lazyInitializer, readOnly);
            if (!lazyInitializer.isUninitialized()) {
                this.setEntityReadOnly(lazyInitializer.getImplementation(), readOnly);
            }
        }
        else {
            this.setEntityReadOnly(object, readOnly);
            final Object maybeProxy = this.getSession().getPersistenceContextInternal().proxyFor(object);
            final LazyInitializer lazyInitializer2 = HibernateProxy.extractLazyInitializer(maybeProxy);
            if (lazyInitializer2 != null) {
                this.setProxyReadOnly(lazyInitializer2, readOnly);
            }
        }
    }
    
    private void setProxyReadOnly(final LazyInitializer hibernateLazyInitializer, final boolean readOnly) {
        if (hibernateLazyInitializer.getSession() != this.getSession()) {
            throw new AssertionFailure("Attempt to set a proxy to read-only that is associated with a different session");
        }
        hibernateLazyInitializer.setReadOnly(readOnly);
    }
    
    private void setEntityReadOnly(final Object entity, final boolean readOnly) {
        final EntityEntry entry = this.getEntry(entity);
        if (entry == null) {
            throw new TransientObjectException("Instance was not associated with this persistence context");
        }
        entry.setReadOnly(readOnly, entity);
        this.hasNonReadOnlyEntities = (this.hasNonReadOnlyEntities || !readOnly);
    }
    
    @Override
    public void replaceDelayedEntityIdentityInsertKeys(final EntityKey oldKey, final Object generatedId) {
        final EntityHolderImpl holder = (this.entitiesByKey == null) ? null : this.entitiesByKey.remove(oldKey);
        final Object entity = (holder == null) ? null : holder.entity;
        final EntityEntry oldEntry = this.entityEntryContext.removeEntityEntry(entity);
        this.parentsByChild = null;
        final EntityKey newKey = this.session.generateEntityKey(generatedId, oldEntry.getPersister());
        final EntityHolder entityHolder = this.addEntityHolder(newKey, entity);
        final EntityEntry entityEntry = this.addEntry(entity, oldEntry.getStatus(), oldEntry.getLoadedState(), oldEntry.getRowId(), generatedId, oldEntry.getVersion(), oldEntry.getLockMode(), oldEntry.isExistsInDatabase(), oldEntry.getPersister(), oldEntry.isBeingReplicated());
        entityHolder.setEntityEntry(entityEntry);
    }
    
    @Override
    public void replaceEntityEntryRowId(final Object entity, final Object rowId) {
        final EntityEntry oldEntry = this.entityEntryContext.removeEntityEntry(entity);
        final EntityEntry entityEntry = this.addEntry(entity, oldEntry.getStatus(), oldEntry.getLoadedState(), rowId, oldEntry.getId(), oldEntry.getVersion(), oldEntry.getLockMode(), oldEntry.isExistsInDatabase(), oldEntry.getPersister(), oldEntry.isBeingReplicated());
        this.getEntityHolder(oldEntry.getEntityKey()).setEntityEntry(entityEntry);
    }
    
    public void serialize(final ObjectOutputStream oos) throws IOException {
        StatefulPersistenceContext.LOG.trace("Serializing persistence-context");
        oos.writeBoolean(this.defaultReadOnly);
        oos.writeBoolean(this.hasNonReadOnlyEntities);
        this.writeMapToStream(this.entitiesByUniqueKey, oos, "entitiesByUniqueKey", (entry, stream) -> {
            entry.getKey().serialize(stream);
            stream.writeObject(entry.getValue());
            return;
        });
        this.writeMapToStream(this.entitySnapshotsByKey, oos, "entitySnapshotsByKey", (entry, stream) -> {
            entry.getKey().serialize(stream);
            stream.writeObject(entry.getValue());
            return;
        });
        this.entityEntryContext.serialize(oos);
        this.writeMapToStream(this.entitiesByKey, oos, "entitiesByKey", (entry, stream) -> {
            entry.getKey().serialize(stream);
            final EntityHolderImpl holder = entry.getValue();
            stream.writeObject(holder.descriptor.getEntityName());
            stream.writeObject(holder.entity);
            stream.writeObject(holder.proxy);
            stream.writeObject(holder.state);
            return;
        });
        this.writeMapToStream(this.collectionsByKey, oos, "collectionsByKey", (entry, stream) -> {
            entry.getKey().serialize(stream);
            stream.writeObject(entry.getValue());
            return;
        });
        this.writeMapToStream(this.collectionEntries, oos, "collectionEntries", (entry, stream) -> {
            stream.writeObject(entry.getKey());
            entry.getValue().serialize(stream);
            return;
        });
        this.writeMapToStream(this.arrayHolders, oos, "arrayHolders", (entry, stream) -> {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
            return;
        });
        this.writeCollectionToStream(this.nullifiableEntityKeys, oos, "nullifiableEntityKey", EntityKey::serialize);
        this.writeCollectionToStream(this.deletedUnloadedEntityKeys, oos, "deletedUnloadedEntityKeys", EntityKey::serialize);
    }
    
    private <K, V> void writeMapToStream(final Map<K, V> map, final ObjectOutputStream oos, final String keysName, final Serializer<Map.Entry<K, V>> serializer) throws IOException {
        if (map == null) {
            oos.writeInt(0);
        }
        else {
            this.writeCollectionToStream(map.entrySet(), oos, keysName, serializer);
        }
    }
    
    private <E> void writeCollectionToStream(final Collection<E> collection, final ObjectOutputStream oos, final String keysName, final Serializer<E> serializer) throws IOException {
        if (collection == null) {
            oos.writeInt(0);
        }
        else {
            oos.writeInt(collection.size());
            if (StatefulPersistenceContext.LOG.isTraceEnabled()) {
                StatefulPersistenceContext.LOG.trace("Starting serialization of [" + collection.size() + "] " + keysName + " entries");
            }
            for (final E entry : collection) {
                serializer.serialize(entry, oos);
            }
        }
    }
    
    public static StatefulPersistenceContext deserialize(final ObjectInputStream ois, final SessionImplementor session) throws IOException, ClassNotFoundException {
        StatefulPersistenceContext.LOG.trace("Deserializing persistence-context");
        final StatefulPersistenceContext rtn = new StatefulPersistenceContext(session);
        final SessionFactoryImplementor sfi = session.getFactory();
        try {
            rtn.defaultReadOnly = ois.readBoolean();
            rtn.hasNonReadOnlyEntities = ois.readBoolean();
            int count = ois.readInt();
            final boolean traceEnabled = StatefulPersistenceContext.LOG.isTraceEnabled();
            if (traceEnabled) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] entitiesByUniqueKey entries");
            }
            if (count != 0) {
                rtn.entitiesByUniqueKey = CollectionHelper.mapOfSize(Math.max(count, 8));
                for (int i = 0; i < count; ++i) {
                    rtn.entitiesByUniqueKey.put(EntityUniqueKey.deserialize(ois, session), ois.readObject());
                }
            }
            count = ois.readInt();
            if (traceEnabled) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] entitySnapshotsByKey entries");
            }
            rtn.entitySnapshotsByKey = CollectionHelper.mapOfSize(Math.max(count, 8));
            for (int i = 0; i < count; ++i) {
                rtn.entitySnapshotsByKey.put(EntityKey.deserialize(ois, sfi), ois.readObject());
            }
            rtn.entityEntryContext = EntityEntryContext.deserialize(ois, rtn);
            count = ois.readInt();
            if (traceEnabled) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] entitiesByKey entries");
            }
            rtn.entitiesByKey = CollectionHelper.mapOfSize(Math.max(count, 8));
            for (int i = 0; i < count; ++i) {
                final EntityKey ek = EntityKey.deserialize(ois, sfi);
                final EntityPersister persister = sfi.getMappingMetamodel().getEntityDescriptor((String)ois.readObject());
                final Object entity = ois.readObject();
                final Object proxy = ois.readObject();
                final EntityHolderState state = (EntityHolderState)ois.readObject();
                final EntityHolderImpl holder = EntityHolderImpl.forEntity(ek, persister, entity);
                holder.state = state;
                if (proxy != null) {
                    final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
                    if (lazyInitializer != null) {
                        lazyInitializer.setSession(session);
                        holder.proxy = proxy;
                    }
                    else if (traceEnabled) {
                        StatefulPersistenceContext.LOG.trace("Encountered pruned proxy");
                    }
                }
                holder.setEntityEntry(rtn.entityEntryContext.getEntityEntry(entity));
                rtn.entitiesByKey.put(ek, holder);
            }
            count = ois.readInt();
            if (traceEnabled) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] collectionsByKey entries");
            }
            rtn.collectionsByKey = CollectionHelper.mapOfSize(Math.max(count, 8));
            for (int i = 0; i < count; ++i) {
                rtn.collectionsByKey.put(CollectionKey.deserialize(ois, session), (PersistentCollection)ois.readObject());
            }
            count = ois.readInt();
            if (traceEnabled) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] collectionEntries entries");
            }
            for (int i = 0; i < count; ++i) {
                final PersistentCollection<?> pc = (PersistentCollection<?>)ois.readObject();
                final CollectionEntry ce = CollectionEntry.deserialize(ois, session);
                pc.setCurrentSession(session);
                rtn.getOrInitializeCollectionEntries().put(pc, ce);
            }
            count = ois.readInt();
            if (traceEnabled) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] arrayHolders entries");
            }
            if (count != 0) {
                rtn.arrayHolders = new IdentityHashMap<Object, PersistentCollection<?>>(Math.max(count, 8));
                for (int i = 0; i < count; ++i) {
                    rtn.arrayHolders.put(ois.readObject(), (PersistentCollection)ois.readObject());
                }
            }
            count = ois.readInt();
            if (traceEnabled) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] nullifiableEntityKey entries");
            }
            rtn.nullifiableEntityKeys = new HashSet<EntityKey>();
            for (int i = 0; i < count; ++i) {
                rtn.nullifiableEntityKeys.add(EntityKey.deserialize(ois, sfi));
            }
            count = ois.readInt();
            if (StatefulPersistenceContext.LOG.isTraceEnabled()) {
                StatefulPersistenceContext.LOG.trace("Starting deserialization of [" + count + "] deletedUnloadedEntityKeys entries");
            }
            rtn.deletedUnloadedEntityKeys = new HashSet<EntityKey>();
            for (int i = 0; i < count; ++i) {
                rtn.deletedUnloadedEntityKeys.add(EntityKey.deserialize(ois, sfi));
            }
        }
        catch (final HibernateException he) {
            throw new InvalidObjectException(he.getMessage());
        }
        return rtn;
    }
    
    @Override
    public void addChildParent(final Object child, final Object parent) {
        if (this.parentsByChild == null) {
            this.parentsByChild = new IdentityHashMap<Object, Object>(8);
        }
        this.parentsByChild.put(child, parent);
    }
    
    @Override
    public void removeChildParent(final Object child) {
        if (this.parentsByChild != null) {
            this.parentsByChild.remove(child);
        }
    }
    
    @Override
    public void registerInsertedKey(final EntityPersister persister, final Object id) {
        if (persister.canWriteToCache()) {
            if (this.insertedKeysMap == null) {
                this.insertedKeysMap = new HashMap<String, HashSet<Object>>();
            }
            final String rootEntityName = persister.getRootEntityName();
            final HashSet<Object> insertedEntityIds = this.insertedKeysMap.computeIfAbsent(rootEntityName, k -> new HashSet());
            insertedEntityIds.add(id);
        }
    }
    
    @Override
    public boolean wasInsertedDuringTransaction(final EntityPersister persister, final Object id) {
        if (persister.canWriteToCache() && this.insertedKeysMap != null) {
            final HashSet<Object> insertedEntityIds = this.insertedKeysMap.get(persister.getRootEntityName());
            if (insertedEntityIds != null) {
                return insertedEntityIds.contains(id);
            }
        }
        return false;
    }
    
    @Override
    public boolean containsNullifiableEntityKey(final Supplier<EntityKey> sek) {
        return this.nullifiableEntityKeys != null && this.nullifiableEntityKeys.size() != 0 && this.nullifiableEntityKeys.contains(sek.get());
    }
    
    @Override
    public void registerNullifiableEntityKey(final EntityKey key) {
        if (this.nullifiableEntityKeys == null) {
            this.nullifiableEntityKeys = new HashSet<EntityKey>();
        }
        this.nullifiableEntityKeys.add(key);
    }
    
    @Override
    public boolean isNullifiableEntityKeysEmpty() {
        return this.nullifiableEntityKeys == null || this.nullifiableEntityKeys.size() == 0;
    }
    
    @Override
    public boolean containsDeletedUnloadedEntityKey(final EntityKey ek) {
        return this.deletedUnloadedEntityKeys != null && this.deletedUnloadedEntityKeys.contains(ek);
    }
    
    @Override
    public void registerDeletedUnloadedEntityKey(final EntityKey key) {
        if (this.deletedUnloadedEntityKeys == null) {
            this.deletedUnloadedEntityKeys = new HashSet<EntityKey>();
        }
        this.deletedUnloadedEntityKeys.add(key);
    }
    
    @Override
    public void removeDeletedUnloadedEntityKey(final EntityKey key) {
        assert this.deletedUnloadedEntityKeys != null;
        this.deletedUnloadedEntityKeys.remove(key);
    }
    
    @Override
    public boolean containsDeletedUnloadedEntityKeys() {
        return this.deletedUnloadedEntityKeys != null && !this.deletedUnloadedEntityKeys.isEmpty();
    }
    
    @Override
    public int getCollectionEntriesSize() {
        return (this.collectionEntries == null) ? 0 : this.collectionEntries.size();
    }
    
    @Override
    public CollectionEntry removeCollectionEntry(final PersistentCollection<?> collection) {
        return (this.collectionEntries == null) ? null : this.collectionEntries.remove(collection);
    }
    
    @Override
    public void clearCollectionsByKey() {
        if (this.collectionsByKey != null) {
            this.collectionsByKey.clear();
        }
    }
    
    @Override
    public PersistentCollection<?> addCollectionByKey(final CollectionKey collectionKey, final PersistentCollection<?> persistentCollection) {
        if (this.collectionsByKey == null) {
            this.collectionsByKey = CollectionHelper.mapOfSize(8);
        }
        return this.collectionsByKey.put(collectionKey, persistentCollection);
    }
    
    @Override
    public void removeCollectionByKey(final CollectionKey collectionKey) {
        if (this.collectionsByKey != null) {
            this.collectionsByKey.remove(collectionKey);
        }
    }
    
    private void cleanUpInsertedKeysAfterTransaction() {
        if (this.insertedKeysMap != null) {
            this.insertedKeysMap.clear();
        }
    }
    
    @Override
    public NaturalIdResolutions getNaturalIdResolutions() {
        if (this.naturalIdResolutions == null) {
            this.naturalIdResolutions = new NaturalIdResolutionsImpl(this);
        }
        return this.naturalIdResolutions;
    }
    
    @Override
    public EntityHolder detachEntity(final EntityKey key) {
        final EntityHolderImpl entityHolder = this.removeEntityHolder(key);
        if (entityHolder != null) {
            entityHolder.state = EntityHolderState.DETACHED;
        }
        return entityHolder;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, StatefulPersistenceContext.class.getName());
    }
    
    private static class EntityHolderImpl implements EntityHolder, Serializable
    {
        private final EntityKey entityKey;
        private final EntityPersister descriptor;
        Object entity;
        Object proxy;
        EntityEntry entityEntry;
        EntityInitializer<?> entityInitializer;
        EntityHolderState state;
        
        private EntityHolderImpl(final EntityKey entityKey, final EntityPersister descriptor, final Object entity, final Object proxy) {
            assert entityKey != null && descriptor != null;
            this.entityKey = entityKey;
            this.descriptor = descriptor;
            this.entity = entity;
            this.proxy = proxy;
            this.state = EntityHolderState.UNINITIALIZED;
        }
        
        @Override
        public EntityEntry getEntityEntry() {
            return this.entityEntry;
        }
        
        @Override
        public void setEntityEntry(final EntityEntry entityEntry) {
            this.entityEntry = entityEntry;
        }
        
        @Override
        public EntityKey getEntityKey() {
            return this.entityKey;
        }
        
        @Override
        public EntityPersister getDescriptor() {
            return this.descriptor;
        }
        
        @Override
        public Object getEntity() {
            return this.entity;
        }
        
        @Override
        public Object getProxy() {
            return this.proxy;
        }
        
        @Override
        public EntityInitializer<?> getEntityInitializer() {
            return this.entityInitializer;
        }
        
        @Override
        public void markAsReloaded(final JdbcValuesSourceProcessingState processingState) {
            processingState.registerReloadedEntityHolder(this);
        }
        
        @Override
        public boolean isInitialized() {
            return this.state == EntityHolderState.INITIALIZED;
        }
        
        @Override
        public boolean isEventuallyInitialized() {
            return this.state == EntityHolderState.INITIALIZED || this.entityInitializer != null;
        }
        
        @Override
        public boolean isDetached() {
            return this.state == EntityHolderState.DETACHED;
        }
        
        public static EntityHolderImpl forProxy(final EntityKey entityKey, final EntityPersister descriptor, final Object proxy) {
            return new EntityHolderImpl(entityKey, descriptor, null, proxy);
        }
        
        public static EntityHolderImpl forEntity(final EntityKey entityKey, final EntityPersister descriptor, final Object entity) {
            return new EntityHolderImpl(entityKey, descriptor, entity, null);
        }
    }
    
    enum EntityHolderState
    {
        UNINITIALIZED, 
        ENHANCED_PROXY, 
        INITIALIZED, 
        DETACHED;
    }
    
    private interface Serializer<E>
    {
        void serialize(final E p0, final ObjectOutputStream p1) throws IOException;
    }
}
