// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.ForeignGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectDeletedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.PersistentObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;

public class DefaultPersistEventListener extends AbstractSaveEventListener<PersistContext> implements PersistEventListener, CallbackRegistryConsumer
{
    private static final CoreMessageLogger LOG;
    
    @Override
    protected CascadingAction<PersistContext> getCascadeAction() {
        return CascadingActions.PERSIST;
    }
    
    @Override
    public void onPersist(final PersistEvent event) throws HibernateException {
        this.onPersist(event, PersistContext.create());
    }
    
    @Override
    public void onPersist(final PersistEvent event, final PersistContext createCache) throws HibernateException {
        final Object object = event.getObject();
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            if (lazyInitializer.isUninitialized()) {
                if (lazyInitializer.getSession() != event.getSession()) {
                    throw new PersistentObjectException("uninitialized proxy passed to persist()");
                }
            }
            else {
                this.persist(event, createCache, lazyInitializer.getImplementation());
            }
        }
        else {
            this.persist(event, createCache, object);
        }
    }
    
    private void persist(final PersistEvent event, final PersistContext createCache, final Object entity) {
        final EventSource source = event.getSession();
        final EntityEntry entityEntry = source.getPersistenceContextInternal().getEntry(entity);
        final String entityName = entityName(event, entity, entityEntry);
        switch (entityState(event, entity, entityName, entityEntry)) {
            case DETACHED: {
                throw new PersistentObjectException("detached entity passed to persist: " + EventUtil.getLoggableName(event.getEntityName(), entity));
            }
            case PERSISTENT: {
                this.entityIsPersistent(event, createCache);
                break;
            }
            case TRANSIENT: {
                this.entityIsTransient(event, createCache);
                break;
            }
            case DELETED: {
                entityEntry.setStatus(Status.MANAGED);
                entityEntry.setDeletedState(null);
                source.getActionQueue().unScheduleDeletion(entityEntry, event.getObject());
                this.entityIsDeleted(event, createCache);
                break;
            }
            default: {
                throw new ObjectDeletedException("deleted entity passed to persist", null, EventUtil.getLoggableName(event.getEntityName(), entity));
            }
        }
    }
    
    private static EntityState entityState(final PersistEvent event, final Object entity, final String entityName, final EntityEntry entityEntry) {
        final EventSource source = event.getSession();
        EntityState entityState = EntityState.getEntityState(entity, entityName, entityEntry, source, true);
        if (entityState == EntityState.DETACHED) {
            final EntityPersister persister = event.getFactory().getMappingMetamodel().getEntityDescriptor(entityName);
            if (persister.getGenerator() instanceof ForeignGenerator) {
                if (DefaultPersistEventListener.LOG.isDebugEnabled() && persister.getIdentifier(entity, source) != null) {
                    DefaultPersistEventListener.LOG.debug("Resetting entity id attribute to null for foreign generator");
                }
                persister.setIdentifier(entity, null, source);
                entityState = EntityState.getEntityState(entity, entityName, entityEntry, source, true);
            }
        }
        return entityState;
    }
    
    private static String entityName(final PersistEvent event, final Object entity, final EntityEntry entityEntry) {
        if (event.getEntityName() != null) {
            return event.getEntityName();
        }
        final String entityName = event.getSession().bestGuessEntityName(entity, entityEntry);
        event.setEntityName(entityName);
        return entityName;
    }
    
    protected void entityIsPersistent(final PersistEvent event, final PersistContext createCache) {
        DefaultPersistEventListener.LOG.trace("Ignoring persistent instance");
        final EventSource source = event.getSession();
        final Object entity = source.getPersistenceContextInternal().unproxy(event.getObject());
        if (createCache.add(entity)) {
            this.justCascade(createCache, source, entity, source.getEntityPersister(event.getEntityName(), entity));
        }
    }
    
    private void justCascade(final PersistContext createCache, final EventSource source, final Object entity, final EntityPersister persister) {
        this.cascadeBeforeSave(source, persister, entity, createCache);
        this.cascadeAfterSave(source, persister, entity, createCache);
    }
    
    protected void entityIsTransient(final PersistEvent event, final PersistContext createCache) {
        DefaultPersistEventListener.LOG.trace("Saving transient instance");
        final EventSource source = event.getSession();
        final Object entity = source.getPersistenceContextInternal().unproxy(event.getObject());
        if (createCache.add(entity)) {
            this.saveWithGeneratedId(entity, event.getEntityName(), createCache, source, false);
        }
    }
    
    private void entityIsDeleted(final PersistEvent event, final PersistContext createCache) {
        final EventSource source = event.getSession();
        final Object entity = source.getPersistenceContextInternal().unproxy(event.getObject());
        final EntityPersister persister = source.getEntityPersister(event.getEntityName(), entity);
        if (DefaultPersistEventListener.LOG.isTraceEnabled()) {
            DefaultPersistEventListener.LOG.tracef("un-scheduling entity deletion [%s]", MessageHelper.infoString(persister, persister.getIdentifier(entity, source), event.getFactory()));
        }
        if (createCache.add(entity)) {
            this.justCascade(createCache, source, entity, persister);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultPersistEventListener.class);
    }
}
