// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.SoftLock;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CascadingFetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnresolvableObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.NonUniqueObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshEventListener;

public class DefaultRefreshEventListener implements RefreshEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onRefresh(final RefreshEvent event) throws HibernateException {
        this.onRefresh(event, RefreshContext.create());
    }
    
    @Override
    public void onRefresh(final RefreshEvent event, final RefreshContext refreshedAlready) {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final Object object = event.getObject();
        if (persistenceContext.reassociateIfUninitializedProxy(object)) {
            final boolean isTransient = isTransient(event, source, object);
            if (refreshedAlready.isEmpty()) {
                final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
                EntityPersister persister;
                if (lazyInitializer != null) {
                    persister = source.getEntityPersister(lazyInitializer.getEntityName(), object);
                }
                else if (!isTransient) {
                    final EntityEntry entry = persistenceContext.getEntry(object);
                    persister = entry.getPersister();
                }
                else {
                    persister = source.getEntityPersister(source.guessEntityName(object), object);
                }
                refresh(event, null, source, persister, lazyInitializer, null, persister.getIdentifier(object, event.getSession()), persistenceContext);
                if (lazyInitializer != null) {
                    refreshedAlready.add(lazyInitializer.getImplementation());
                }
            }
            if (isTransient) {
                source.setReadOnly(object, source.isDefaultReadOnly());
            }
        }
        else {
            final Object entity = persistenceContext.unproxyAndReassociate(object);
            if (refreshedAlready.add(entity)) {
                refresh(event, refreshedAlready, entity);
            }
            else {
                DefaultRefreshEventListener.LOG.trace("Already refreshed");
            }
        }
    }
    
    private static boolean isTransient(final RefreshEvent event, final EventSource source, final Object object) {
        final String entityName = event.getEntityName();
        return (entityName != null) ? (!source.contains(entityName, object)) : (!source.contains(object));
    }
    
    private static void refresh(final RefreshEvent event, final RefreshContext refreshedAlready, final Object object) {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final EntityEntry entry = persistenceContext.getEntry(object);
        EntityPersister persister;
        Object id;
        if (entry == null) {
            persister = source.getEntityPersister(event.getEntityName(), object);
            id = persister.getIdentifier(object, event.getSession());
            if (id == null) {
                throw new TransientObjectException("transient instance passed to refresh");
            }
            if (DefaultRefreshEventListener.LOG.isTraceEnabled()) {
                DefaultRefreshEventListener.LOG.tracev("Refreshing transient {0}", MessageHelper.infoString(persister, id, event.getFactory()));
            }
            if (persistenceContext.getEntry(source.generateEntityKey(id, persister)) != null) {
                throw new NonUniqueObjectException(id, persister.getEntityName());
            }
        }
        else {
            if (DefaultRefreshEventListener.LOG.isTraceEnabled()) {
                DefaultRefreshEventListener.LOG.tracev("Refreshing ", MessageHelper.infoString(entry.getPersister(), entry.getId(), event.getFactory()));
            }
            if (!entry.isExistsInDatabase()) {
                throw new UnresolvableObjectException(entry.getId(), "this instance does not yet exist as a row in the database");
            }
            persister = entry.getPersister();
            id = entry.getId();
        }
        Cascade.cascade(CascadingActions.REFRESH, CascadePoint.BEFORE_REFRESH, source, persister, object, refreshedAlready);
        if (entry != null) {
            persistenceContext.removeEntityHolder(entry.getEntityKey());
            if (persister.hasCollections()) {
                new EvictVisitor(source, object).process(object, persister);
            }
            persistenceContext.removeEntry(object);
        }
        evictEntity(object, persister, id, source);
        evictCachedCollections(persister, id, source);
        refresh(event, object, source, persister, null, entry, id, persistenceContext);
    }
    
    private static void refresh(final RefreshEvent event, final Object object, final EventSource source, final EntityPersister persister, final LazyInitializer lazyInitializer, final EntityEntry entry, final Object id, final PersistenceContext persistenceContext) {
        final BytecodeEnhancementMetadata instrumentationMetadata = persister.getInstrumentationMetadata();
        if (object != null && instrumentationMetadata.isEnhancedForLazyLoading()) {
            final LazyAttributeLoadingInterceptor interceptor = instrumentationMetadata.extractInterceptor(object);
            if (interceptor != null) {
                interceptor.clearInitializedLazyFields();
            }
        }
        final Object result = source.getLoadQueryInfluencers().fromInternalFetchProfile(CascadingFetchProfile.REFRESH, () -> doRefresh(event, source, object, entry, persister, lazyInitializer, id, persistenceContext));
        UnresolvableObjectException.throwIfNull(result, id, persister.getEntityName());
    }
    
    private static void evictEntity(final Object object, final EntityPersister persister, final Object id, final EventSource source) {
        if (persister.canWriteToCache()) {
            Object previousVersion = null;
            if (persister.isVersionPropertyGenerated()) {
                previousVersion = persister.getVersion(object);
            }
            final EntityDataAccess cache = persister.getCacheAccessStrategy();
            final Object ck = cache.generateCacheKey(id, persister, source.getFactory(), source.getTenantIdentifier());
            final SoftLock lock = cache.lockItem(source, ck, previousVersion);
            cache.remove(source, ck);
            source.getActionQueue().registerProcess((success, session) -> cache.unlockItem(session, ck, lock));
        }
    }
    
    private static Object doRefresh(final RefreshEvent event, final EventSource source, final Object object, final EntityEntry entry, final EntityPersister persister, final LazyInitializer lazyInitializer, final Object id, final PersistenceContext persistenceContext) {
        LockOptions lockOptionsToUse = event.getLockOptions();
        final LockMode requestedLockMode = lockOptionsToUse.getLockMode();
        LockMode postRefreshLockMode;
        if (entry != null) {
            final LockMode currentLockMode = entry.getLockMode();
            if (currentLockMode.greaterThan(requestedLockMode)) {
                lockOptionsToUse = event.getLockOptions().makeCopy();
                if (currentLockMode == LockMode.WRITE || currentLockMode == LockMode.PESSIMISTIC_WRITE || currentLockMode == LockMode.PESSIMISTIC_READ) {
                    lockOptionsToUse.setLockMode(LockMode.READ);
                    postRefreshLockMode = currentLockMode;
                }
                else {
                    lockOptionsToUse.setLockMode(currentLockMode);
                    postRefreshLockMode = null;
                }
            }
            else {
                postRefreshLockMode = null;
            }
        }
        else {
            postRefreshLockMode = null;
        }
        final Object result = persister.load(id, object, lockOptionsToUse, source);
        if (result != null) {
            if (postRefreshLockMode != null) {
                persistenceContext.getEntry(result).setLockMode(postRefreshLockMode);
            }
            source.setReadOnly(result, isReadOnly(entry, persister, lazyInitializer, source));
        }
        return result;
    }
    
    private static boolean isReadOnly(final EntityEntry entry, final EntityPersister persister, final LazyInitializer lazyInitializer, final EventSource source) {
        if (!persister.isMutable()) {
            return true;
        }
        if (entry != null) {
            return entry.isReadOnly();
        }
        if (lazyInitializer != null) {
            return lazyInitializer.isReadOnly();
        }
        return source.isDefaultReadOnly();
    }
    
    private static void evictCachedCollections(final EntityPersister persister, final Object id, final EventSource source) {
        evictCachedCollections(persister.getPropertyTypes(), id, source);
    }
    
    private static void evictCachedCollections(final Type[] types, final Object id, final EventSource source) throws HibernateException {
        final ActionQueue actionQueue = source.getActionQueue();
        final SessionFactoryImplementor factory = source.getFactory();
        final MappingMetamodelImplementor metamodel = factory.getRuntimeMetamodels().getMappingMetamodel();
        for (final Type type : types) {
            if (type instanceof CollectionType) {
                final String role = ((CollectionType)type).getRole();
                final CollectionPersister collectionPersister = metamodel.getCollectionDescriptor(role);
                if (collectionPersister.hasCache()) {
                    final CollectionDataAccess cache = collectionPersister.getCacheAccessStrategy();
                    final Object ck = cache.generateCacheKey(id, collectionPersister, factory, source.getTenantIdentifier());
                    final SoftLock lock = cache.lockItem(source, ck, null);
                    cache.remove(source, ck);
                    actionQueue.registerProcess((success, session) -> cache.unlockItem(session, ck, lock));
                }
            }
            else if (type instanceof ComponentType) {
                final ComponentType compositeType = (ComponentType)type;
                evictCachedCollections(compositeType.getSubtypes(), id, source);
            }
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultRefreshEventListener.class);
    }
}
