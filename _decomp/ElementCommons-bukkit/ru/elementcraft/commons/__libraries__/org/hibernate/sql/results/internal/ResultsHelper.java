// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.QueryableCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CollectionCacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.BatchFetchQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingResolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class ResultsHelper
{
    private static final CoreMessageLogger LOG;
    
    public static <R> RowReader<R> createRowReader(final SessionFactoryImplementor sessionFactory, final RowTransformer<R> rowTransformer, final Class<R> transformedResultJavaType, final JdbcValues jdbcValues) {
        return createRowReader(sessionFactory, rowTransformer, transformedResultJavaType, jdbcValues.getValuesMapping());
    }
    
    public static <R> RowReader<R> createRowReader(final SessionFactoryImplementor sessionFactory, final RowTransformer<R> rowTransformer, final Class<R> transformedResultJavaType, final JdbcValuesMapping jdbcValuesMapping) {
        final JdbcValuesMappingResolution jdbcValuesMappingResolution = jdbcValuesMapping.resolveAssemblers(sessionFactory);
        return new StandardRowReader<R>(jdbcValuesMappingResolution, rowTransformer, transformedResultJavaType);
    }
    
    public static void finalizeCollectionLoading(final PersistenceContext persistenceContext, final CollectionPersister collectionDescriptor, final PersistentCollection<?> collectionInstance, final Object key, final boolean hasNoQueuedAdds) {
        final SharedSessionContractImplementor session = persistenceContext.getSession();
        CollectionEntry collectionEntry = persistenceContext.getCollectionEntry(collectionInstance);
        if (collectionEntry == null) {
            collectionEntry = persistenceContext.addInitializedCollection(collectionDescriptor, collectionInstance, key);
        }
        else {
            collectionEntry.postInitialize(collectionInstance, session);
        }
        if (collectionDescriptor.getCollectionType().hasHolder()) {
            final Object owner = collectionInstance.getOwner();
            final EntityEntry entry = persistenceContext.getEntry(owner);
            final PluralAttributeMapping mapping = collectionDescriptor.getAttributeMapping();
            final int propertyIndex = mapping.getStateArrayPosition();
            final Object[] loadedState = entry.getLoadedState();
            loadedState[propertyIndex] = mapping.getValue(owner);
            persistenceContext.addCollectionHolder(collectionInstance);
        }
        final BatchFetchQueue batchFetchQueue = persistenceContext.getBatchFetchQueue();
        batchFetchQueue.removeBatchLoadableCollection(collectionEntry);
        final boolean addToCache = hasNoQueuedAdds && collectionDescriptor.hasCache() && session.getCacheMode().isPutEnabled() && !collectionEntry.isDoremove();
        if (addToCache) {
            addCollectionToCache(persistenceContext, collectionDescriptor, collectionInstance, key);
        }
        if (ResultsHelper.LOG.isDebugEnabled()) {
            ResultsHelper.LOG.debugf("Collection fully initialized: %s", MessageHelper.collectionInfoString(collectionDescriptor, collectionInstance, key, session));
        }
        final StatisticsImplementor statistics = session.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.loadCollection(collectionDescriptor.getRole());
        }
    }
    
    private static void addCollectionToCache(final PersistenceContext persistenceContext, final CollectionPersister collectionDescriptor, final PersistentCollection<?> collectionInstance, final Object key) {
        final SharedSessionContractImplementor session = persistenceContext.getSession();
        final SessionFactoryImplementor factory = session.getFactory();
        if (ResultsHelper.LOG.isDebugEnabled()) {
            ResultsHelper.LOG.debugf("Caching collection: %s", MessageHelper.collectionInfoString(collectionDescriptor, collectionInstance, key, session));
        }
        if (session.getLoadQueryInfluencers().hasEnabledFilters() && collectionDescriptor.isAffectedByEnabledFilters(session)) {
            ResultsHelper.LOG.debug("Refusing to add to cache due to enabled filters");
            return;
        }
        Object version;
        if (collectionDescriptor.isVersioned()) {
            Object collectionOwner = persistenceContext.getCollectionOwner(key, collectionDescriptor);
            if (collectionOwner == null) {
                if (collectionInstance != null) {
                    final Object linkedOwner = collectionInstance.getOwner();
                    if (linkedOwner != null) {
                        final Object ownerKey = collectionDescriptor.getOwnerEntityPersister().getIdentifier(linkedOwner, session);
                        collectionOwner = persistenceContext.getCollectionOwner(ownerKey, collectionDescriptor);
                    }
                }
                if (collectionOwner == null) {
                    ResultsHelper.LOG.debugf("Unable to resolve owner of loading collection for second level caching. Refusing to add to cache.", new Object[0]);
                    return;
                }
            }
            version = persistenceContext.getEntry(collectionOwner).getVersion();
        }
        else {
            version = null;
        }
        final CollectionCacheEntry entry = new CollectionCacheEntry(collectionInstance, collectionDescriptor);
        final CollectionDataAccess cacheAccess = collectionDescriptor.getCacheAccessStrategy();
        final Object cacheKey = cacheAccess.generateCacheKey(key, collectionDescriptor, session.getFactory(), session.getTenantIdentifier());
        boolean isPutFromLoad = true;
        if (collectionDescriptor.getElementType() instanceof EntityType) {
            final EntityPersister entityPersister = ((QueryableCollection)collectionDescriptor).getElementPersister();
            for (final Object id : entry.getState()) {
                if (persistenceContext.wasInsertedDuringTransaction(entityPersister, id)) {
                    isPutFromLoad = false;
                    break;
                }
            }
        }
        if (isPutFromLoad) {
            final SessionEventListenerManager eventListenerManager = session.getEventListenerManager();
            final EventManager eventManager = session.getEventManager();
            final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
            boolean put = false;
            try {
                eventListenerManager.cachePutStart();
                put = cacheAccess.putFromLoad(session, cacheKey, collectionDescriptor.getCacheEntryStructure().structure(entry), version, factory.getSessionFactoryOptions().isMinimalPutsEnabled() && session.getCacheMode() != CacheMode.REFRESH);
            }
            finally {
                eventManager.completeCachePutEvent(cachePutEvent, session, cacheAccess, collectionDescriptor, put, EventManager.CacheActionDescription.COLLECTION_INSERT);
                eventListenerManager.cachePutEnd();
                final StatisticsImplementor statistics = factory.getStatistics();
                if (put && statistics.isStatisticsEnabled()) {
                    statistics.collectionCachePut(collectionDescriptor.getNavigableRole(), collectionDescriptor.getCacheAccessStrategy().getRegion().getName());
                }
            }
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(ResultsHelper.class);
    }
}
