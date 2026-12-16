// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.classic.Lifecycle;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityVerifyVersionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.spi.BeforeTransactionCompletionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.EntityIncrementVersionProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackRegistryConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEventListener;

public class DefaultPostLoadEventListener implements PostLoadEventListener, CallbackRegistryConsumer
{
    private CallbackRegistry callbackRegistry;
    
    @Override
    public void injectCallbackRegistry(final CallbackRegistry callbackRegistry) {
        this.callbackRegistry = callbackRegistry;
    }
    
    @Override
    public void onPostLoad(final PostLoadEvent event) {
        final Object entity = event.getEntity();
        this.callbackRegistry.postLoad(entity);
        final EventSource session = event.getSession();
        final EntityEntry entry = session.getPersistenceContextInternal().getEntry(entity);
        if (entry == null) {
            throw new AssertionFailure("possible non-threadsafe access to the session");
        }
        final LockMode lockMode = entry.getLockMode();
        if (lockMode.requiresVersion()) {
            final EntityPersister persister = entry.getPersister();
            if (!persister.isVersioned()) {
                throw new HibernateException("[" + lockMode + "] not supported for non-versioned entities [" + persister.getEntityName());
            }
            switch (lockMode) {
                case PESSIMISTIC_FORCE_INCREMENT: {
                    final Object nextVersion = persister.forceVersionIncrement(entry.getId(), entry.getVersion(), false, session);
                    entry.forceLocked(entity, nextVersion);
                    break;
                }
                case OPTIMISTIC_FORCE_INCREMENT: {
                    session.getActionQueue().registerProcess(new EntityIncrementVersionProcess(entity));
                    break;
                }
                case OPTIMISTIC: {
                    session.getActionQueue().registerProcess(new EntityVerifyVersionProcess(entity));
                    break;
                }
            }
        }
        this.invokeLoadLifecycle(event, session);
    }
    
    protected void invokeLoadLifecycle(final PostLoadEvent event, final EventSource session) {
        if (event.getPersister().implementsLifecycle()) {
            ((Lifecycle)event.getEntity()).onLoad(session, event.getId());
        }
    }
}
