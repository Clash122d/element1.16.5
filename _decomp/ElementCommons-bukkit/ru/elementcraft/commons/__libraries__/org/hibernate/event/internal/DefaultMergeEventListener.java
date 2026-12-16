// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.WrongClassException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CascadingFetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectDeletedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EntityCopyObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeEvent;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;

public class DefaultMergeEventListener extends AbstractSaveEventListener<MergeContext> implements MergeEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    protected Map<Object, Object> getMergeMap(final MergeContext context) {
        return context.invertMap();
    }
    
    @Override
    public void onMerge(final MergeEvent event) throws HibernateException {
        final EventSource session = event.getSession();
        final EntityCopyObserver entityCopyObserver = this.createEntityCopyObserver(session);
        final MergeContext mergeContext = new MergeContext(session, entityCopyObserver);
        try {
            this.onMerge(event, mergeContext);
            entityCopyObserver.topLevelMergeComplete(session);
        }
        finally {
            entityCopyObserver.clear();
            mergeContext.clear();
        }
    }
    
    private EntityCopyObserver createEntityCopyObserver(final EventSource session) {
        return session.getFactory().getFastSessionServices().entityCopyObserverFactory.createEntityCopyObserver();
    }
    
    @Override
    public void onMerge(final MergeEvent event, final MergeContext copiedAlready) throws HibernateException {
        final Object original = event.getOriginal();
        if (original != null) {
            final EventSource source = event.getSession();
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(original);
            if (lazyInitializer != null) {
                if (lazyInitializer.isUninitialized()) {
                    DefaultMergeEventListener.LOG.trace("Ignoring uninitialized proxy");
                    event.setResult(source.load(lazyInitializer.getEntityName(), lazyInitializer.getInternalIdentifier()));
                }
                else {
                    this.doMerge(event, copiedAlready, lazyInitializer.getImplementation());
                }
            }
            else if (ManagedTypeHelper.isPersistentAttributeInterceptable(original)) {
                final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(original).$$_hibernate_getInterceptor();
                if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                    final EnhancementAsProxyLazinessInterceptor proxyInterceptor = (EnhancementAsProxyLazinessInterceptor)interceptor;
                    DefaultMergeEventListener.LOG.trace("Ignoring uninitialized enhanced-proxy");
                    event.setResult(source.load(proxyInterceptor.getEntityName(), proxyInterceptor.getIdentifier()));
                }
                else {
                    this.doMerge(event, copiedAlready, original);
                }
            }
            else {
                this.doMerge(event, copiedAlready, original);
            }
        }
    }
    
    private void doMerge(final MergeEvent event, final MergeContext copiedAlready, final Object entity) {
        if (copiedAlready.containsKey(entity) && copiedAlready.isOperatedOn(entity)) {
            DefaultMergeEventListener.LOG.trace("Already in merge process");
            event.setResult(entity);
        }
        else {
            if (copiedAlready.containsKey(entity)) {
                DefaultMergeEventListener.LOG.trace("Already in copyCache; setting in merge process");
                copiedAlready.setOperatedOn(entity, true);
            }
            event.setEntity(entity);
            this.merge(event, copiedAlready, entity);
        }
    }
    
    private void merge(final MergeEvent event, final MergeContext copiedAlready, final Object entity) {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        EntityEntry entry = persistenceContext.getEntry(entity);
        Object originalId;
        Object copiedId;
        EntityState entityState;
        if (entry == null) {
            final EntityPersister persister = source.getEntityPersister(event.getEntityName(), entity);
            originalId = persister.getIdentifier(entity, copiedAlready);
            if (originalId != null) {
                EntityKey entityKey;
                if (persister.getIdentifierType() instanceof ComponentType) {
                    copiedId = copyCompositeTypeId(originalId, (CompositeType)persister.getIdentifierType(), source, copiedAlready);
                    entityKey = source.generateEntityKey(copiedId, persister);
                }
                else {
                    copiedId = null;
                    entityKey = source.generateEntityKey(originalId, persister);
                }
                final Object managedEntity = persistenceContext.getEntity(entityKey);
                entry = persistenceContext.getEntry(managedEntity);
                if (entry != null) {
                    entityState = EntityState.DETACHED;
                }
                else {
                    entityState = EntityState.getEntityState(entity, event.getEntityName(), entry, source, false);
                }
            }
            else {
                copiedId = null;
                entityState = EntityState.getEntityState(entity, event.getEntityName(), entry, source, false);
            }
        }
        else {
            copiedId = null;
            originalId = null;
            entityState = EntityState.getEntityState(entity, event.getEntityName(), entry, source, false);
        }
        switch (entityState) {
            case DETACHED: {
                this.entityIsDetached(event, copiedId, originalId, copiedAlready);
                break;
            }
            case TRANSIENT: {
                this.entityIsTransient(event, (copiedId != null) ? copiedId : originalId, copiedAlready);
                break;
            }
            case PERSISTENT: {
                this.entityIsPersistent(event, copiedAlready);
                break;
            }
            default: {
                if (persistenceContext.getEntry(entity) != null) {
                    throw new ObjectDeletedException("deleted instance passed to merge", null, EventUtil.getLoggableName(event.getEntityName(), entity));
                }
                assert persistenceContext.containsDeletedUnloadedEntityKey(source.generateEntityKey(source.getEntityPersister(event.getEntityName(), entity).getIdentifier(entity, event.getSession()), source.getEntityPersister(event.getEntityName(), entity)));
                source.getActionQueue().unScheduleUnloadedDeletion(entity);
                this.entityIsDetached(event, copiedId, originalId, copiedAlready);
                break;
            }
        }
    }
    
    private static Object copyCompositeTypeId(final Object id, final CompositeType compositeType, final EventSource session, final MergeContext mergeContext) {
        final SessionFactoryImplementor sessionFactory = session.getSessionFactory();
        final Object idCopy = compositeType.deepCopy(id, sessionFactory);
        final Type[] subtypes = compositeType.getSubtypes();
        final Object[] propertyValues = compositeType.getPropertyValues(id);
        final Object[] copyValues = compositeType.getPropertyValues(idCopy);
        for (int i = 0; i < subtypes.length; ++i) {
            final Type subtype = subtypes[i];
            if (subtype instanceof EntityType) {
                final Object o = mergeContext.get(propertyValues[i]);
                if (o != null) {
                    copyValues[i] = o;
                }
                else {
                    copyValues[i] = subtype.deepCopy(propertyValues[i], sessionFactory);
                }
            }
            else if (subtype instanceof AnyType) {
                copyValues[i] = copyCompositeTypeId(propertyValues[i], (CompositeType)subtype, session, mergeContext);
            }
            else if (subtype instanceof ComponentType) {
                copyValues[i] = copyCompositeTypeId(propertyValues[i], (CompositeType)subtype, session, mergeContext);
            }
            else {
                copyValues[i] = subtype.deepCopy(propertyValues[i], sessionFactory);
            }
        }
        return compositeType.replacePropertyValues(idCopy, copyValues, session);
    }
    
    protected void entityIsPersistent(final MergeEvent event, final MergeContext copyCache) {
        DefaultMergeEventListener.LOG.trace("Ignoring persistent instance");
        final Object entity = event.getEntity();
        final EventSource source = event.getSession();
        final EntityPersister persister = source.getEntityPersister(event.getEntityName(), entity);
        copyCache.put(entity, entity, true);
        this.cascadeOnMerge(source, persister, entity, copyCache);
        this.copyValues(persister, entity, entity, source, copyCache);
        event.setResult(entity);
    }
    
    protected void entityIsTransient(final MergeEvent event, final Object id, final MergeContext copyCache) {
        DefaultMergeEventListener.LOG.trace("Merging transient instance");
        final Object entity = event.getEntity();
        final EventSource session = event.getSession();
        final String entityName = event.getEntityName();
        final EntityPersister persister = session.getEntityPersister(entityName, entity);
        final Object copy = copyEntity(copyCache, entity, session, persister, id);
        super.cascadeBeforeSave(session, persister, entity, copyCache);
        this.copyValues(persister, entity, copy, session, copyCache, ForeignKeyDirection.FROM_PARENT);
        this.saveTransientEntity(copy, entityName, event.getRequestedId(), session, copyCache);
        super.cascadeAfterSave(session, persister, entity, copyCache);
        this.copyValues(persister, entity, copy, session, copyCache, ForeignKeyDirection.TO_PARENT);
        new CollectionVisitor(copy, id, session).processEntityPropertyValues(persister.getPropertyValuesToInsert(copy, this.getMergeMap(copyCache), session), persister.getPropertyTypes());
        event.setResult(copy);
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(copy)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(copy).$$_hibernate_getInterceptor();
            if (interceptor == null) {
                persister.getBytecodeEnhancementMetadata().injectInterceptor(copy, id, session);
            }
        }
    }
    
    private static Object copyEntity(final MergeContext copyCache, final Object entity, final EventSource session, final EntityPersister persister, final Object id) {
        final Object existingCopy = copyCache.get(entity);
        if (existingCopy != null) {
            persister.setIdentifier(existingCopy, id, session);
            return existingCopy;
        }
        final Object copy = session.instantiate(persister, id);
        copyCache.put(entity, copy, true);
        return copy;
    }
    
    private void saveTransientEntity(final Object entity, final String entityName, final Object requestedId, final EventSource source, final MergeContext copyCache) {
        if (requestedId == null) {
            this.saveWithGeneratedId(entity, entityName, copyCache, source, false);
        }
        else {
            this.saveWithRequestedId(entity, requestedId, entityName, copyCache, source);
        }
    }
    
    protected void entityIsDetached(final MergeEvent event, final Object copiedId, Object originalId, final MergeContext copyCache) {
        DefaultMergeEventListener.LOG.trace("Merging detached instance");
        final Object entity = event.getEntity();
        final EventSource source = event.getSession();
        final EntityPersister persister = source.getEntityPersister(event.getEntityName(), entity);
        final String entityName = persister.getEntityName();
        if (originalId == null) {
            originalId = persister.getIdentifier(entity, source);
        }
        Object clonedIdentifier;
        if (copiedId == null) {
            clonedIdentifier = persister.getIdentifierType().deepCopy(originalId, event.getFactory());
        }
        else {
            clonedIdentifier = copiedId;
        }
        final Object id = getDetachedEntityId(event, originalId, persister);
        final Object result = source.getLoadQueryInfluencers().fromInternalFetchProfile(CascadingFetchProfile.MERGE, () -> source.get(entityName, clonedIdentifier));
        if (result == null) {
            DefaultMergeEventListener.LOG.trace("Detached instance not found in database");
            final Boolean knownTransient = persister.isTransient(entity, source);
            if (knownTransient == Boolean.FALSE) {
                throw new StaleObjectStateException(entityName, id);
            }
            this.entityIsTransient(event, clonedIdentifier, copyCache);
        }
        else {
            copyCache.put(entity, result, true);
            final Object target = targetEntity(event, entity, persister, id, result);
            this.cascadeOnMerge(source, persister, entity, copyCache);
            this.copyValues(persister, entity, target, source, copyCache);
            markInterceptorDirty(entity, target);
            event.setResult(result);
        }
    }
    
    private static Object targetEntity(final MergeEvent event, final Object entity, final EntityPersister persister, final Object id, final Object result) {
        final EventSource source = event.getSession();
        final String entityName = persister.getEntityName();
        final Object target = unproxyManagedForDetachedMerging(entity, result, persister, source);
        if (target == entity) {
            throw new AssertionFailure("entity was not detached");
        }
        if (!source.getEntityName(target).equals(entityName)) {
            throw new WrongClassException("class of the given object did not match class of persistent copy", event.getRequestedId(), entityName);
        }
        if (isVersionChanged(entity, source, persister, target)) {
            final StatisticsImplementor statistics = source.getFactory().getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.optimisticFailure(entityName);
            }
            throw new StaleObjectStateException(entityName, id);
        }
        return target;
    }
    
    private static Object getDetachedEntityId(final MergeEvent event, final Object originalId, final EntityPersister persister) {
        final EventSource source = event.getSession();
        final Object id = event.getRequestedId();
        if (id == null) {
            return originalId;
        }
        final Object entityId = originalId;
        if (!persister.getIdentifierType().isEqual(id, entityId, source.getFactory())) {
            throw new HibernateException("merge requested with id not matching id of passed entity");
        }
        return id;
    }
    
    private static Object unproxyManagedForDetachedMerging(final Object incoming, final Object managed, final EntityPersister persister, final EventSource source) {
        if (ManagedTypeHelper.isHibernateProxy(managed)) {
            return source.getPersistenceContextInternal().unproxy(managed);
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(incoming) && persister.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading()) {
            final PersistentAttributeInterceptor incomingInterceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(incoming).$$_hibernate_getInterceptor();
            final PersistentAttributeInterceptor managedInterceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(managed).$$_hibernate_getInterceptor();
            if (!(managedInterceptor instanceof EnhancementAsProxyLazinessInterceptor)) {
                return managed;
            }
            if (incomingInterceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                return managed;
            }
            persister.initializeEnhancedEntityUsedAsProxy(managed, null, source);
        }
        return managed;
    }
    
    private static void markInterceptorDirty(final Object entity, final Object target) {
        if (ManagedTypeHelper.isSelfDirtinessTracker(entity) && ManagedTypeHelper.isSelfDirtinessTracker(target)) {
            final ManagedEntity managedEntity = ManagedTypeHelper.asManagedEntity(target);
            final boolean useTracker = ManagedTypeHelper.asManagedEntity(entity).$$_hibernate_useTracker();
            final SelfDirtinessTracker selfDirtinessTrackerTarget = ManagedTypeHelper.asSelfDirtinessTracker(target);
            if (!selfDirtinessTrackerTarget.$$_hibernate_hasDirtyAttributes() && !useTracker) {
                managedEntity.$$_hibernate_setUseTracker(false);
            }
            else {
                managedEntity.$$_hibernate_setUseTracker(true);
                selfDirtinessTrackerTarget.$$_hibernate_clearDirtyAttributes();
                for (final String fieldName : ManagedTypeHelper.asSelfDirtinessTracker(entity).$$_hibernate_getDirtyAttributes()) {
                    selfDirtinessTrackerTarget.$$_hibernate_trackChange(fieldName);
                }
            }
        }
    }
    
    private static boolean isVersionChanged(final Object entity, final EventSource source, final EntityPersister persister, final Object target) {
        if (persister.isVersioned()) {
            final boolean changed = !persister.getVersionType().isSame(persister.getVersion(target), persister.getVersion(entity));
            return changed && existsInDatabase(target, source, persister);
        }
        return false;
    }
    
    private static boolean existsInDatabase(final Object entity, final EventSource source, final EntityPersister persister) {
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        EntityEntry entry = persistenceContext.getEntry(entity);
        if (entry == null) {
            final Object id = persister.getIdentifier(entity, source);
            if (id != null) {
                final EntityKey key = source.generateEntityKey(id, persister);
                final Object managedEntity = persistenceContext.getEntity(key);
                entry = persistenceContext.getEntry(managedEntity);
            }
        }
        return entry != null && entry.isExistsInDatabase();
    }
    
    protected void copyValues(final EntityPersister persister, final Object entity, final Object target, final SessionImplementor source, final MergeContext copyCache) {
        if (entity == target) {
            TypeHelper.replace(persister, entity, source, entity, copyCache);
        }
        else {
            final Object[] copiedValues = TypeHelper.replace(persister.getValues(entity), persister.getValues(target), persister.getPropertyTypes(), source, target, copyCache);
            persister.setValues(target, copiedValues);
        }
    }
    
    protected void copyValues(final EntityPersister persister, final Object entity, final Object target, final SessionImplementor source, final MergeContext copyCache, final ForeignKeyDirection foreignKeyDirection) {
        Object[] copiedValues;
        if (foreignKeyDirection == ForeignKeyDirection.TO_PARENT) {
            copiedValues = TypeHelper.replaceAssociations(persister.getValues(entity), persister.getValues(target), persister.getPropertyTypes(), source, target, copyCache, foreignKeyDirection);
        }
        else {
            copiedValues = TypeHelper.replace(persister.getValues(entity), persister.getValues(target), persister.getPropertyTypes(), source, target, copyCache, foreignKeyDirection);
        }
        persister.setValues(target, copiedValues);
    }
    
    protected void cascadeOnMerge(final EventSource source, final EntityPersister persister, final Object entity, final MergeContext copyCache) {
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(this.getCascadeAction(), CascadePoint.BEFORE_MERGE, source, persister, entity, copyCache);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
        }
    }
    
    @Override
    protected CascadingAction<MergeContext> getCascadeAction() {
        return CascadingActions.MERGE;
    }
    
    @Override
    protected void cascadeAfterSave(final EventSource source, final EntityPersister persister, final Object entity, final MergeContext anything) throws HibernateException {
    }
    
    @Override
    protected void cascadeBeforeSave(final EventSource source, final EntityPersister persister, final Object entity, final MergeContext anything) throws HibernateException {
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultMergeEventListener.class);
    }
    
    private static class CollectionVisitor extends WrapVisitor
    {
        CollectionVisitor(final Object entity, final Object id, final EventSource session) {
            super(entity, id, session);
        }
        
        @Override
        protected Object processCollection(final Object collection, final CollectionType collectionType) throws HibernateException {
            if (collection instanceof PersistentCollection) {
                final PersistentCollection<?> coll = (PersistentCollection<?>)collection;
                final CollectionPersister persister = this.getSession().getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(collectionType.getRole());
                final CollectionEntry collectionEntry = this.getSession().getPersistenceContextInternal().getCollectionEntry(coll);
                if (!coll.equalsSnapshot(persister)) {
                    collectionEntry.resetStoredSnapshot(coll, coll.getSnapshot(persister));
                }
            }
            return null;
        }
        
        @Override
        Object processEntity(final Object value, final EntityType entityType) throws HibernateException {
            return null;
        }
    }
}
