// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.classic.Lifecycle;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TypeHelper;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.OrphanRemovalAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Nullability;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FastSessionServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EmptyInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionRemoveAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.JpaBootstrapSensitive;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteEventListener;

public class DefaultDeleteEventListener implements DeleteEventListener, CallbackRegistryConsumer, JpaBootstrapSensitive
{
    private static final CoreMessageLogger LOG;
    private CallbackRegistry callbackRegistry;
    private boolean jpaBootstrap;
    
    @Override
    public void injectCallbackRegistry(final CallbackRegistry callbackRegistry) {
        this.callbackRegistry = callbackRegistry;
    }
    
    @Override
    public void wasJpaBootstrap(final boolean wasJpaBootstrap) {
        this.jpaBootstrap = wasJpaBootstrap;
    }
    
    @Override
    public void onDelete(final DeleteEvent event) throws HibernateException {
        this.onDelete(event, DeleteContext.create());
    }
    
    @Override
    public void onDelete(final DeleteEvent event, final DeleteContext transientEntities) throws HibernateException {
        if (!this.optimizeUnloadedDelete(event)) {
            this.delete(event, transientEntities);
        }
    }
    
    private boolean optimizeUnloadedDelete(final DeleteEvent event) {
        final Object object = event.getObject();
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null && lazyInitializer.isUninitialized()) {
            final EventSource source = event.getSession();
            final EntityPersister persister = event.getFactory().getMappingMetamodel().findEntityDescriptor(lazyInitializer.getEntityName());
            final Object id = lazyInitializer.getIdentifier();
            final EntityKey key = source.generateEntityKey(id, persister);
            final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
            if (!persistenceContext.containsEntity(key) && this.canBeDeletedWithoutLoading(source, persister)) {
                persistenceContext.reassociateProxy(object, id);
                if (!persistenceContext.containsDeletedUnloadedEntityKey(key)) {
                    persistenceContext.registerDeletedUnloadedEntityKey(key);
                    if (persister.hasOwnedCollections()) {
                        for (final Type type : persister.getPropertyTypes()) {
                            deleteOwnedCollections(type, id, source);
                        }
                    }
                    source.getActionQueue().addAction(new EntityDeleteAction(id, persister, source));
                }
                return true;
            }
        }
        return false;
    }
    
    private static void deleteOwnedCollections(final Type type, final Object key, final EventSource session) {
        final MappingMetamodelImplementor mappingMetamodel = session.getFactory().getMappingMetamodel();
        final ActionQueue actionQueue = session.getActionQueue();
        if (type instanceof CollectionType) {
            final String role = ((CollectionType)type).getRole();
            final CollectionPersister persister = mappingMetamodel.getCollectionDescriptor(role);
            if (!persister.isInverse() && !Collections.skipRemoval(session, persister, key)) {
                actionQueue.addAction(new CollectionRemoveAction(persister, key, session));
            }
        }
        else if (type instanceof ComponentType) {
            final Type[] subtypes2;
            final Type[] subtypes = subtypes2 = ((ComponentType)type).getSubtypes();
            for (final Type subtype : subtypes2) {
                deleteOwnedCollections(subtype, key, session);
            }
        }
    }
    
    private void delete(final DeleteEvent event, final DeleteContext transientEntities) {
        final PersistenceContext persistenceContext = event.getSession().getPersistenceContextInternal();
        final Object entity = persistenceContext.unproxyAndReassociate(event.getObject());
        final EntityEntry entityEntry = persistenceContext.getEntry(entity);
        if (entityEntry == null) {
            this.deleteTransientInstance(event, transientEntities, entity);
        }
        else {
            this.deletePersistentInstance(event, transientEntities, entity, entityEntry);
        }
    }
    
    private void deleteTransientInstance(final DeleteEvent event, final DeleteContext transientEntities, final Object entity) {
        DefaultDeleteEventListener.LOG.trace("Entity was not persistent in delete processing");
        final EventSource source = event.getSession();
        final EntityPersister persister = source.getEntityPersister(event.getEntityName(), entity);
        if (ForeignKeys.isTransient(persister.getEntityName(), entity, null, source)) {
            this.deleteTransientEntity(source, entity, persister, transientEntities);
        }
        else {
            this.performDetachedEntityDeletionCheck(event);
            final Object id = persister.getIdentifier(entity, source);
            if (id == null) {
                throw new TransientObjectException("the detached instance passed to delete() had a null identifier");
            }
            final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
            final EntityKey key = source.generateEntityKey(id, persister);
            persistenceContext.checkUniqueness(key, entity);
            new OnUpdateVisitor(source, id, entity).process(entity, persister);
            final Object version = persister.getVersion(entity);
            final EntityEntry entityEntry = persistenceContext.addEntity(entity, persister.isMutable() ? Status.MANAGED : Status.READ_ONLY, persister.getValues(entity), key, version, LockMode.NONE, true, persister, false);
            persister.afterReassociate(entity, source);
            this.delete(event, transientEntities, source, entity, persister, id, version, entityEntry);
        }
    }
    
    private void deletePersistentInstance(final DeleteEvent event, final DeleteContext transientEntities, final Object entity, final EntityEntry entityEntry) {
        DefaultDeleteEventListener.LOG.trace("Deleting a persistent instance");
        final EventSource source = event.getSession();
        if (entityEntry.getStatus().isDeletedOrGone() || source.getPersistenceContextInternal().containsDeletedUnloadedEntityKey(entityEntry.getEntityKey())) {
            DefaultDeleteEventListener.LOG.trace("Object was already deleted");
        }
        else {
            this.delete(event, transientEntities, source, entity, entityEntry.getPersister(), entityEntry.getId(), entityEntry.getVersion(), entityEntry);
        }
    }
    
    private void delete(final DeleteEvent event, final DeleteContext transientEntities, final EventSource source, final Object entity, final EntityPersister persister, final Object id, final Object version, final EntityEntry entityEntry) {
        this.callbackRegistry.preRemove(entity);
        if (!this.invokeDeleteLifecycle(source, entity, persister)) {
            this.deleteEntity(source, entity, entityEntry, event.isCascadeDeleteEnabled(), event.isOrphanRemovalBeforeUpdates(), persister, transientEntities);
            if (source.getFactory().getSessionFactoryOptions().isIdentifierRollbackEnabled()) {
                persister.resetIdentifier(entity, id, version, source);
            }
        }
    }
    
    private boolean canBeDeletedWithoutLoading(final EventSource source, final EntityPersister persister) {
        return source.getInterceptor() == EmptyInterceptor.INSTANCE && !persister.implementsLifecycle() && !persister.hasSubclasses() && !persister.hasCascadeDelete() && !persister.hasNaturalIdentifier() && !persister.hasCollectionNotReferencingPK() && !this.hasRegisteredRemoveCallbacks(persister) && !hasCustomEventListeners(source);
    }
    
    private static boolean hasCustomEventListeners(final EventSource source) {
        final FastSessionServices fss = source.getFactory().getFastSessionServices();
        return fss.eventListenerGroup_PRE_DELETE.count() > 0 || fss.eventListenerGroup_POST_COMMIT_DELETE.count() > 0 || fss.eventListenerGroup_POST_DELETE.count() > 1 || (fss.eventListenerGroup_POST_DELETE.count() == 1 && !(fss.eventListenerGroup_POST_DELETE.listeners().iterator().next() instanceof PostDeleteEventListenerStandardImpl));
    }
    
    private boolean hasRegisteredRemoveCallbacks(final EntityPersister persister) {
        final Class<?> mappedClass = persister.getMappedClass();
        return this.callbackRegistry.hasRegisteredCallbacks(mappedClass, CallbackType.PRE_REMOVE) || this.callbackRegistry.hasRegisteredCallbacks(mappedClass, CallbackType.POST_REMOVE);
    }
    
    protected void performDetachedEntityDeletionCheck(final DeleteEvent event) {
        if (this.jpaBootstrap) {
            this.disallowDeletionOfDetached(event);
        }
    }
    
    private void disallowDeletionOfDetached(final DeleteEvent event) {
        final EventSource source = event.getSession();
        String entityName = event.getEntityName();
        final EntityPersister persister = source.getEntityPersister(entityName, event.getObject());
        final Object id = persister.getIdentifier(event.getObject(), source);
        entityName = ((entityName == null) ? source.guessEntityName(event.getObject()) : entityName);
        throw new IllegalArgumentException("Removing a detached instance " + entityName + "#" + id);
    }
    
    protected void deleteTransientEntity(final EventSource session, final Object entity, final EntityPersister persister, final DeleteContext transientEntities) {
        DefaultDeleteEventListener.LOG.handlingTransientEntity();
        if (transientEntities.add(entity)) {
            this.cascadeBeforeDelete(session, persister, entity, transientEntities);
            this.cascadeAfterDelete(session, persister, entity, transientEntities);
        }
        else {
            DefaultDeleteEventListener.LOG.trace("Already handled transient entity; skipping");
        }
    }
    
    protected final void deleteEntity(final EventSource session, final Object entity, final EntityEntry entityEntry, final boolean isCascadeDeleteEnabled, final boolean isOrphanRemovalBeforeUpdates, final EntityPersister persister, final DeleteContext transientEntities) {
        if (DefaultDeleteEventListener.LOG.isTraceEnabled()) {
            DefaultDeleteEventListener.LOG.tracev("Deleting {0}", MessageHelper.infoString(persister, entityEntry.getId(), session.getFactory()));
        }
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final Object version = entityEntry.getVersion();
        final Object[] currentState = (entityEntry.getLoadedState() == null) ? persister.getValues(entity) : entityEntry.getLoadedState();
        final Object[] deletedState = this.createDeletedState(persister, entity, currentState, session);
        entityEntry.setDeletedState(deletedState);
        session.getInterceptor().onRemove(entity, entityEntry.getId(), deletedState, persister.getPropertyNames(), persister.getPropertyTypes());
        persistenceContext.setEntryStatus(entityEntry, Status.DELETED);
        final EntityKey key = session.generateEntityKey(entityEntry.getId(), persister);
        this.cascadeBeforeDelete(session, persister, entity, transientEntities);
        new ForeignKeys.Nullifier(entity, true, false, session, persister).nullifyTransientReferences(entityEntry.getDeletedState());
        new Nullability(session).checkNullability(entityEntry.getDeletedState(), persister, Nullability.NullabilityCheckType.DELETE);
        persistenceContext.registerNullifiableEntityKey(key);
        if (isOrphanRemovalBeforeUpdates) {
            session.getActionQueue().addAction(new OrphanRemovalAction(entityEntry.getId(), deletedState, version, entity, persister, isCascadeDeleteEnabled, session));
        }
        else {
            session.getActionQueue().addAction(new EntityDeleteAction(entityEntry.getId(), deletedState, version, entity, persister, isCascadeDeleteEnabled, session));
        }
        this.cascadeAfterDelete(session, persister, entity, transientEntities);
    }
    
    private Object[] createDeletedState(final EntityPersister persister, final Object parent, final Object[] currentState, final EventSource eventSource) {
        final Type[] types = persister.getPropertyTypes();
        final Object[] deletedState = new Object[types.length];
        if (!persister.hasCollections() || !persister.hasUninitializedLazyProperties(parent)) {
            final boolean[] copyability = new boolean[types.length];
            Arrays.fill(copyability, true);
            TypeHelper.deepCopy(currentState, types, copyability, deletedState, eventSource);
            return deletedState;
        }
        final String[] propertyNames = persister.getPropertyNames();
        final BytecodeEnhancementMetadata enhancementMetadata = persister.getBytecodeEnhancementMetadata();
        for (int i = 0; i < types.length; ++i) {
            if (types[i] instanceof CollectionType && !enhancementMetadata.isAttributeLoaded(parent, propertyNames[i])) {
                final CollectionType collectionType = (CollectionType)types[i];
                final CollectionPersister collectionDescriptor = persister.getFactory().getMappingMetamodel().getCollectionDescriptor(collectionType.getRole());
                if (collectionDescriptor.needsRemove() || collectionDescriptor.hasCache()) {
                    final Object keyOfOwner = collectionType.getKeyOfOwner(parent, eventSource.getSession());
                    deletedState[i] = collectionType.getCollection(keyOfOwner, eventSource.getSession(), parent, false);
                }
                else {
                    deletedState[i] = currentState[i];
                }
            }
            else if (currentState[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY || currentState[i] == PropertyAccessStrategyBackRefImpl.UNKNOWN) {
                deletedState[i] = currentState[i];
            }
            else {
                deletedState[i] = types[i].deepCopy(currentState[i], eventSource.getFactory());
            }
        }
        return deletedState;
    }
    
    protected boolean invokeDeleteLifecycle(final EventSource session, final Object entity, final EntityPersister persister) {
        if (persister.implementsLifecycle()) {
            DefaultDeleteEventListener.LOG.debug("Calling onDelete()");
            if (((Lifecycle)entity).onDelete(session)) {
                DefaultDeleteEventListener.LOG.debug("Deletion vetoed by onDelete()");
                return true;
            }
        }
        return false;
    }
    
    protected void cascadeBeforeDelete(final EventSource session, final EntityPersister persister, final Object entity, final DeleteContext transientEntities) throws HibernateException {
        final CacheMode cacheMode = session.getCacheMode();
        session.setCacheMode(CacheMode.GET);
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(CascadingActions.REMOVE, CascadePoint.AFTER_INSERT_BEFORE_DELETE, session, persister, entity, transientEntities);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
            session.setCacheMode(cacheMode);
        }
    }
    
    protected void cascadeAfterDelete(final EventSource session, final EntityPersister persister, final Object entity, final DeleteContext transientEntities) throws HibernateException {
        final CacheMode cacheMode = session.getCacheMode();
        session.setCacheMode(CacheMode.GET);
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(CascadingActions.REMOVE, CascadePoint.BEFORE_INSERT_AFTER_DELETE, session, persister, entity, transientEntities);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
            session.setCacheMode(cacheMode);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultDeleteEventListener.class);
    }
}
