// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Cascade;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CascadePoint;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AbstractEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LockEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LockEventListener;

public class DefaultLockEventListener extends AbstractLockUpgradeEventListener implements LockEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onLock(final LockEvent event) throws HibernateException {
        if (event.getObject() == null) {
            throw new NullPointerException("attempted to lock null");
        }
        if (event.getLockMode() == LockMode.WRITE) {
            throw new HibernateException("Invalid lock mode for lock()");
        }
        if (event.getLockMode() == LockMode.UPGRADE_SKIPLOCKED) {
            DefaultLockEventListener.LOG.explicitSkipLockedLockCombo();
        }
        final SessionImplementor source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final Object entity = persistenceContext.unproxyAndReassociate(event.getObject());
        EntityEntry entry = persistenceContext.getEntry(entity);
        if (entry == null) {
            final EntityPersister persister = source.getEntityPersister(event.getEntityName(), entity);
            final Object id = persister.getIdentifier(entity, source);
            if (!ForeignKeys.isNotTransient(event.getEntityName(), entity, Boolean.FALSE, source)) {
                throw new TransientObjectException("cannot lock an unsaved transient instance: " + persister.getEntityName());
            }
            entry = this.reassociate(event, entity, id, persister);
            this.cascadeOnLock(event, persister, entity);
        }
        this.upgradeLock(entity, entry, event.getLockOptions(), event.getSession());
    }
    
    private void cascadeOnLock(final LockEvent event, final EntityPersister persister, final Object entity) {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        persistenceContext.incrementCascadeLevel();
        try {
            Cascade.cascade(CascadingActions.LOCK, CascadePoint.AFTER_LOCK, source, persister, entity, event.getLockOptions());
        }
        finally {
            persistenceContext.decrementCascadeLevel();
        }
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, DefaultLockEventListener.class.getName());
    }
}
