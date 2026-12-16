// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.classic.Lifecycle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AbstractEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.PersistentObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.SaveOrUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.SaveOrUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;

@Deprecated(since = "6")
public class DefaultSaveOrUpdateEventListener extends AbstractSaveEventListener<PersistContext> implements SaveOrUpdateEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onSaveOrUpdate(final SaveOrUpdateEvent event) {
        final Object object = event.getObject();
        final Object requestedId = event.getRequestedId();
        if (requestedId != null) {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
            if (lazyInitializer != null) {
                lazyInitializer.setIdentifier(requestedId);
            }
        }
        final SessionImplementor source = event.getSession();
        if (this.reassociateIfUninitializedProxy(object, source)) {
            DefaultSaveOrUpdateEventListener.LOG.trace("Reassociated uninitialized proxy");
        }
        else {
            final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
            final Object entity = persistenceContext.unproxyAndReassociate(object);
            event.setEntity(entity);
            event.setEntry(persistenceContext.getEntry(entity));
            event.setResultId(this.performSaveOrUpdate(event));
        }
    }
    
    protected boolean reassociateIfUninitializedProxy(final Object object, final SessionImplementor source) {
        return source.getPersistenceContextInternal().reassociateIfUninitializedProxy(object);
    }
    
    protected Object performSaveOrUpdate(final SaveOrUpdateEvent event) {
        final EntityState entityState = EntityState.getEntityState(event.getEntity(), event.getEntityName(), event.getEntry(), event.getSession(), null);
        switch (entityState) {
            case DETACHED: {
                this.entityIsDetached(event);
                return null;
            }
            case PERSISTENT: {
                return this.entityIsPersistent(event);
            }
            default: {
                return this.entityIsTransient(event);
            }
        }
    }
    
    protected Object entityIsPersistent(final SaveOrUpdateEvent event) throws HibernateException {
        if (DefaultSaveOrUpdateEventListener.LOG.isTraceEnabled()) {
            DefaultSaveOrUpdateEventListener.LOG.trace("Ignoring persistent instance");
        }
        final EntityEntry entityEntry = event.getEntry();
        if (entityEntry == null) {
            throw new AssertionFailure("entity was transient or detached");
        }
        if (entityEntry.getStatus() == Status.DELETED) {
            throw new AssertionFailure("entity was deleted");
        }
        final SessionFactoryImplementor factory = event.getFactory();
        final Object requestedId = event.getRequestedId();
        Object savedId;
        if (requestedId == null) {
            savedId = entityEntry.getId();
        }
        else {
            final boolean isEqual = entityEntry.getPersister().getIdentifierType().isEqual(requestedId, entityEntry.getId(), factory);
            if (isEqual) {
                throw new PersistentObjectException("object passed to save() was already persistent: " + MessageHelper.infoString(entityEntry.getPersister(), requestedId, factory));
            }
            savedId = requestedId;
        }
        if (DefaultSaveOrUpdateEventListener.LOG.isTraceEnabled()) {
            DefaultSaveOrUpdateEventListener.LOG.tracev("Object already associated with session: {0}", MessageHelper.infoString(entityEntry.getPersister(), savedId, factory));
        }
        return savedId;
    }
    
    protected Object entityIsTransient(final SaveOrUpdateEvent event) {
        DefaultSaveOrUpdateEventListener.LOG.trace("Saving transient instance");
        final EventSource source = event.getSession();
        final EntityEntry entityEntry = event.getEntry();
        if (entityEntry != null) {
            if (entityEntry.getStatus() != Status.DELETED) {
                throw new AssertionFailure("entity was persistent");
            }
            source.forceFlush(entityEntry);
        }
        if (event.getRequestedId() != null) {
            throw new AssertionFailure("requested id should be null in save");
        }
        final Object id = this.saveWithGeneratedId(event.getEntity(), event.getEntityName(), null, event.getSession(), true);
        source.getPersistenceContextInternal().reassociateProxy(event.getObject(), id);
        return id;
    }
    
    protected void entityIsDetached(final SaveOrUpdateEvent event) {
        DefaultSaveOrUpdateEventListener.LOG.trace("Updating detached instance");
        final EventSource session = event.getSession();
        if (session.getPersistenceContextInternal().isEntryFor(event.getEntity())) {
            throw new AssertionFailure("entity was persistent");
        }
        final Object entity = event.getEntity();
        final EntityPersister persister = session.getEntityPersister(event.getEntityName(), entity);
        event.setRequestedId(this.getUpdateId(entity, persister, event.getRequestedId(), session));
        this.performUpdate(event, entity, persister);
    }
    
    protected Object getUpdateId(final Object entity, final EntityPersister persister, final Object requestedId, final SessionImplementor session) {
        final Object id = persister.getIdentifier(entity, session);
        if (id == null) {
            throw new TransientObjectException("The given object has a null identifier: " + persister.getEntityName());
        }
        return id;
    }
    
    protected void performUpdate(final SaveOrUpdateEvent event, final Object entity, final EntityPersister persister) throws HibernateException {
        final EventSource source = event.getSession();
        if (DefaultSaveOrUpdateEventListener.LOG.isTraceEnabled()) {
            if (!persister.isMutable()) {
                DefaultSaveOrUpdateEventListener.LOG.trace("Immutable instance passed to performUpdate()");
            }
            DefaultSaveOrUpdateEventListener.LOG.tracev("Updating {0}", MessageHelper.infoString(persister, event.getRequestedId(), event.getFactory()));
        }
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final EntityKey key = source.generateEntityKey(event.getRequestedId(), persister);
        persistenceContext.checkUniqueness(key, entity);
        if (this.invokeUpdateLifecycle(entity, persister, source)) {
            this.reassociate(event, event.getObject(), event.getRequestedId(), persister);
        }
        else {
            new OnUpdateVisitor(source, event.getRequestedId(), entity).process(entity, persister);
            persistenceContext.addEntity(entity, persister.isMutable() ? Status.MANAGED : Status.READ_ONLY, null, key, persister.getVersion(entity), LockMode.NONE, true, persister, false);
            persister.afterReassociate(entity, source);
            if (DefaultSaveOrUpdateEventListener.LOG.isTraceEnabled()) {
                DefaultSaveOrUpdateEventListener.LOG.tracev("Updating {0}", MessageHelper.infoString(persister, event.getRequestedId(), event.getFactory()));
            }
            this.cascadeOnUpdate(event, persister, entity);
        }
    }
    
    protected boolean invokeUpdateLifecycle(final Object entity, final EntityPersister persister, final EventSource source) {
        if (persister.implementsLifecycle()) {
            DefaultSaveOrUpdateEventListener.LOG.debug("Calling onUpdate()");
            if (((Lifecycle)entity).onUpdate(source)) {
                DefaultSaveOrUpdateEventListener.LOG.debug("Update vetoed by onUpdate()");
                return true;
            }
        }
        return false;
    }
    
    private void cascadeOnUpdate(final SaveOrUpdateEvent event, final EntityPersister persister, final Object entity) {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(CascadingActions.SAVE_UPDATE, CascadePoint.AFTER_UPDATE, source, persister, entity);
        }
        finally {
            persistenceContext.decrementCascadeLevel();
        }
    }
    
    @Override
    protected CascadingAction<PersistContext> getCascadeAction() {
        return CascadingActions.SAVE_UPDATE;
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultSaveOrUpdateEventListener.class);
    }
}
