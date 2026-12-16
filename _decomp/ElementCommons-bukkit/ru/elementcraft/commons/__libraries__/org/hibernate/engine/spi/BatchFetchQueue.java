// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class BatchFetchQueue
{
    private static final Logger LOG;
    private final PersistenceContext context;
    private Map<EntityKey, SubselectFetch> subselectsByEntityKey;
    private Map<String, LinkedHashSet<EntityKey>> batchLoadableEntityKeys;
    private Map<String, LinkedHashMap<CollectionEntry, PersistentCollection<?>>> batchLoadableCollections;
    
    public BatchFetchQueue(final PersistenceContext context) {
        this.context = context;
    }
    
    public void clear() {
        this.batchLoadableEntityKeys = null;
        this.batchLoadableCollections = null;
        this.subselectsByEntityKey = null;
    }
    
    public SubselectFetch getSubselect(final EntityKey key) {
        if (this.subselectsByEntityKey == null) {
            return null;
        }
        return this.subselectsByEntityKey.get(key);
    }
    
    public void addSubselect(final EntityKey key, final SubselectFetch subquery) {
        if (this.subselectsByEntityKey == null) {
            this.subselectsByEntityKey = (Map<EntityKey, SubselectFetch>)CollectionHelper.mapOfSize(12);
        }
        final SubselectFetch previous = this.subselectsByEntityKey.put(key, subquery);
        if (previous != null && BatchFetchQueue.LOG.isDebugEnabled()) {
            BatchFetchQueue.LOG.debugf("SubselectFetch previously registered with BatchFetchQueue for `%s#s`", key.getEntityName(), key.getIdentifier());
        }
    }
    
    public void removeSubselect(final EntityKey key) {
        if (this.subselectsByEntityKey != null) {
            this.subselectsByEntityKey.remove(key);
        }
    }
    
    public void addBatchLoadableEntityKey(final EntityKey key) {
        if (key.isBatchLoadable(this.context.getSession().getLoadQueryInfluencers())) {
            if (this.batchLoadableEntityKeys == null) {
                this.batchLoadableEntityKeys = (Map<String, LinkedHashSet<EntityKey>>)CollectionHelper.mapOfSize(12);
            }
            final LinkedHashSet<EntityKey> keysForEntity = this.batchLoadableEntityKeys.computeIfAbsent(key.getEntityName(), k -> CollectionHelper.linkedSetOfSize(8));
            keysForEntity.add(key);
        }
    }
    
    public void removeBatchLoadableEntityKey(final EntityKey key) {
        if (key.isBatchLoadable(this.context.getSession().getLoadQueryInfluencers()) && this.batchLoadableEntityKeys != null) {
            final LinkedHashSet<EntityKey> set = this.batchLoadableEntityKeys.get(key.getEntityName());
            if (set != null) {
                set.remove(key);
            }
        }
    }
    
    public boolean containsEntityKey(final EntityKey key) {
        if (key.isBatchLoadable(this.context.getSession().getLoadQueryInfluencers()) && this.batchLoadableEntityKeys != null) {
            final LinkedHashSet<EntityKey> set = this.batchLoadableEntityKeys.get(key.getEntityName());
            if (set != null) {
                return set.contains(key);
            }
        }
        return false;
    }
    
    public <T> void collectBatchLoadableEntityIds(final int domainBatchSize, final IndexedConsumer<T> collector, final T loadingId, final EntityMappingType entityDescriptor) {
        collector.accept(0, loadingId);
        if (this.batchLoadableEntityKeys == null) {
            return;
        }
        final LinkedHashSet<EntityKey> set = this.batchLoadableEntityKeys.get(entityDescriptor.getEntityName());
        if (set == null) {
            return;
        }
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        int batchPosition = 1;
        int end = -1;
        boolean checkForEnd = false;
        for (final EntityKey key : set) {
            if (checkForEnd && batchPosition == end) {
                return;
            }
            if (identifierMapping.areEqual(loadingId, key.getIdentifier(), this.context.getSession())) {
                end = batchPosition;
            }
            else if (!this.isCached(key, entityDescriptor.getEntityPersister())) {
                collector.accept(batchPosition++, (T)key.getIdentifier());
            }
            if (batchPosition != domainBatchSize) {
                continue;
            }
            batchPosition = 1;
            if (end == -1) {
                continue;
            }
            checkForEnd = true;
        }
    }
    
    public Object[] getBatchLoadableEntityIds(final EntityMappingType entityDescriptor, final Object loadingId, final int maxBatchSize) {
        final Object[] ids = new Object[maxBatchSize];
        ids[0] = loadingId;
        if (this.batchLoadableEntityKeys == null) {
            return ids;
        }
        int i = 1;
        int end = -1;
        boolean checkForEnd = false;
        final LinkedHashSet<EntityKey> set = this.batchLoadableEntityKeys.get(entityDescriptor.getEntityName());
        final EntityPersister entityPersister = entityDescriptor.getEntityPersister();
        final Type identifierType = entityPersister.getIdentifierType();
        if (set != null) {
            for (final EntityKey key : set) {
                if (checkForEnd && i == end) {
                    return ids;
                }
                if (identifierType.isEqual(loadingId, key.getIdentifier())) {
                    end = i;
                }
                else if (!this.isCached(key, entityPersister)) {
                    ids[i++] = key.getIdentifier();
                }
                if (i != maxBatchSize) {
                    continue;
                }
                i = 1;
                if (end == -1) {
                    continue;
                }
                checkForEnd = true;
            }
        }
        return ids;
    }
    
    private boolean isCached(final EntityKey entityKey, final EntityPersister persister) {
        final SharedSessionContractImplementor session = this.context.getSession();
        if (this.context.getSession().getCacheMode().isGetEnabled() && persister.canReadFromCache()) {
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final Object key = cache.generateCacheKey(entityKey.getIdentifier(), persister, session.getFactory(), session.getTenantIdentifier());
            return CacheHelper.fromSharedCache(session, key, persister, cache) != null;
        }
        return false;
    }
    
    public void addBatchLoadableCollection(final PersistentCollection<?> collection, final CollectionEntry ce) {
        final CollectionPersister persister = ce.getLoadedPersister();
        if (this.batchLoadableCollections == null) {
            this.batchLoadableCollections = (Map<String, LinkedHashMap<CollectionEntry, PersistentCollection<?>>>)CollectionHelper.mapOfSize(12);
        }
        assert persister != null : "@AssumeAssertion(nullness)";
        final LinkedHashMap<CollectionEntry, PersistentCollection<?>> map = this.batchLoadableCollections.computeIfAbsent(persister.getRole(), k -> CollectionHelper.linkedMapOfSize(16));
        map.put(ce, collection);
    }
    
    public void removeBatchLoadableCollection(final CollectionEntry ce) {
        final CollectionPersister persister = ce.getLoadedPersister();
        if (this.batchLoadableCollections == null) {
            return;
        }
        assert persister != null : "@AssumeAssertion(nullness)";
        final LinkedHashMap<CollectionEntry, PersistentCollection<?>> map = this.batchLoadableCollections.get(persister.getRole());
        if (map != null) {
            map.remove(ce);
        }
    }
    
    public <T> void collectBatchLoadableCollectionKeys(final int batchSize, final IndexedConsumer<T> collector, final T keyBeingLoaded, final PluralAttributeMapping pluralAttributeMapping) {
        collector.accept(0, keyBeingLoaded);
        if (this.batchLoadableCollections == null) {
            return;
        }
        final LinkedHashMap<CollectionEntry, PersistentCollection<?>> map = this.batchLoadableCollections.get(pluralAttributeMapping.getNavigableRole().getFullPath());
        if (map == null) {
            return;
        }
        int i = 1;
        int end = -1;
        boolean checkForEnd = false;
        for (final Map.Entry<CollectionEntry, PersistentCollection<?>> me : map.entrySet()) {
            final CollectionEntry ce = me.getKey();
            final Object loadedKey = ce.getLoadedKey();
            final PersistentCollection<?> collection = me.getValue();
            if (loadedKey == null) {
                continue;
            }
            if (collection.wasInitialized()) {
                BatchFetchQueue.LOG.warn("Encountered initialized collection in BatchFetchQueue, this should not happen.");
            }
            else {
                if (checkForEnd && i == end) {
                    return;
                }
                final boolean isEqual = pluralAttributeMapping.getKeyDescriptor().areEqual(keyBeingLoaded, loadedKey, this.context.getSession());
                if (isEqual) {
                    end = i;
                }
                else if (!this.isCached(loadedKey, pluralAttributeMapping.getCollectionDescriptor())) {
                    collector.accept(i++, (T)loadedKey);
                }
                if (i != batchSize) {
                    continue;
                }
                i = 1;
                if (end == -1) {
                    continue;
                }
                checkForEnd = true;
            }
        }
    }
    
    public Object[] getCollectionBatch(final CollectionPersister collectionPersister, final Object id, final int batchSize) {
        final Object[] keys = new Object[batchSize];
        keys[0] = id;
        if (this.batchLoadableCollections == null) {
            return keys;
        }
        int i = 1;
        int end = -1;
        boolean checkForEnd = false;
        final LinkedHashMap<CollectionEntry, PersistentCollection<?>> map = this.batchLoadableCollections.get(collectionPersister.getRole());
        if (map != null) {
            for (final Map.Entry<CollectionEntry, PersistentCollection<?>> me : map.entrySet()) {
                final CollectionEntry ce = me.getKey();
                final Object loadedKey = ce.getLoadedKey();
                final PersistentCollection<?> collection = me.getValue();
                if (loadedKey == null) {
                    continue;
                }
                if (collection.wasInitialized()) {
                    BatchFetchQueue.LOG.warn("Encountered initialized collection in BatchFetchQueue, this should not happen.");
                }
                else {
                    if (checkForEnd && i == end) {
                        return keys;
                    }
                    final boolean isEqual = collectionPersister.getKeyType().isEqual(id, loadedKey, collectionPersister.getFactory());
                    if (isEqual) {
                        end = i;
                    }
                    else if (!this.isCached(loadedKey, collectionPersister)) {
                        keys[i++] = loadedKey;
                    }
                    if (i != batchSize) {
                        continue;
                    }
                    i = 1;
                    if (end == -1) {
                        continue;
                    }
                    checkForEnd = true;
                }
            }
        }
        return keys;
    }
    
    private boolean isCached(final Object collectionKey, final CollectionPersister persister) {
        final SharedSessionContractImplementor session = this.context.getSession();
        if (session.getCacheMode().isGetEnabled() && persister.hasCache()) {
            final CollectionDataAccess cache = persister.getCacheAccessStrategy();
            final Object cacheKey = cache.generateCacheKey(collectionKey, persister, session.getFactory(), session.getTenantIdentifier());
            return CacheHelper.fromSharedCache(session, cacheKey, persister, cache) != null;
        }
        return false;
    }
    
    public SharedSessionContractImplementor getSession() {
        return this.context.getSession();
    }
    
    static {
        LOG = CoreLogging.logger(BatchFetchQueue.class);
    }
}
