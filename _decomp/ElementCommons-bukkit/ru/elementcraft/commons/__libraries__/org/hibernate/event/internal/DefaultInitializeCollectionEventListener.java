// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CollectionCacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.InitializeCollectionEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.InitializeCollectionEventListener;

public class DefaultInitializeCollectionEventListener implements InitializeCollectionEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onInitializeCollection(final InitializeCollectionEvent event) throws HibernateException {
        final PersistentCollection<?> collection = event.getCollection();
        final SessionImplementor source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final CollectionEntry ce = persistenceContext.getCollectionEntry(collection);
        if (ce == null) {
            throw new HibernateException("collection was evicted");
        }
        if (!collection.wasInitialized()) {
            final CollectionPersister loadedPersister = ce.getLoadedPersister();
            final Object loadedKey = ce.getLoadedKey();
            if (DefaultInitializeCollectionEventListener.LOG.isTraceEnabled()) {
                DefaultInitializeCollectionEventListener.LOG.tracev("Initializing collection {0}", MessageHelper.collectionInfoString(loadedPersister, collection, loadedKey, source));
                DefaultInitializeCollectionEventListener.LOG.trace("Checking second-level cache");
            }
            final boolean foundInCache = this.initializeCollectionFromCache(loadedKey, loadedPersister, collection, source);
            if (foundInCache) {
                if (DefaultInitializeCollectionEventListener.LOG.isTraceEnabled()) {
                    DefaultInitializeCollectionEventListener.LOG.trace("Collection initialized from cache");
                }
            }
            else {
                if (DefaultInitializeCollectionEventListener.LOG.isTraceEnabled()) {
                    DefaultInitializeCollectionEventListener.LOG.trace("Collection not cached");
                }
                loadedPersister.initialize(loadedKey, source);
                handlePotentiallyEmptyCollection(collection, persistenceContext, loadedKey, loadedPersister);
                if (DefaultInitializeCollectionEventListener.LOG.isTraceEnabled()) {
                    DefaultInitializeCollectionEventListener.LOG.trace("Collection initialized");
                }
                final StatisticsImplementor statistics = source.getFactory().getStatistics();
                if (statistics.isStatisticsEnabled()) {
                    statistics.fetchCollection(loadedPersister.getRole());
                }
            }
        }
    }
    
    public static void handlePotentiallyEmptyCollection(final PersistentCollection<?> collection, final PersistenceContext persistenceContext, final Object loadedKey, final CollectionPersister loadedPersister) {
        if (!collection.wasInitialized()) {
            collection.initializeEmptyCollection(loadedPersister);
            ResultsHelper.finalizeCollectionLoading(persistenceContext, loadedPersister, collection, loadedKey, true);
        }
    }
    
    private boolean initializeCollectionFromCache(final Object id, final CollectionPersister persister, final PersistentCollection<?> collection, final SessionImplementor source) {
        if (source.getLoadQueryInfluencers().hasEnabledFilters() && persister.isAffectedByEnabledFilters(source)) {
            DefaultInitializeCollectionEventListener.LOG.trace("Disregarding cached version (if any) of collection due to enabled filters");
            return false;
        }
        if (!persister.hasCache() || !source.getCacheMode().isGetEnabled()) {
            return false;
        }
        final SessionFactoryImplementor factory = source.getFactory();
        final CollectionDataAccess cacheAccessStrategy = persister.getCacheAccessStrategy();
        final Object ck = cacheAccessStrategy.generateCacheKey(id, persister, factory, source.getTenantIdentifier());
        final Object ce = CacheHelper.fromSharedCache(source, ck, persister, cacheAccessStrategy);
        final StatisticsImplementor statistics = factory.getStatistics();
        if (statistics.isStatisticsEnabled()) {
            final NavigableRole navigableRole = persister.getNavigableRole();
            final String regionName = cacheAccessStrategy.getRegion().getName();
            if (ce == null) {
                statistics.collectionCacheMiss(navigableRole, regionName);
            }
            else {
                statistics.collectionCacheHit(navigableRole, regionName);
            }
        }
        if (ce == null) {
            return false;
        }
        final CollectionCacheEntry cacheEntry = (CollectionCacheEntry)persister.getCacheEntryStructure().destructure(ce, factory);
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        cacheEntry.assemble(collection, persister, persistenceContext.getCollectionOwner(id, persister));
        persistenceContext.getCollectionEntry(collection).postInitialize(collection, source);
        return true;
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultInitializeCollectionEventListener.class);
    }
}
