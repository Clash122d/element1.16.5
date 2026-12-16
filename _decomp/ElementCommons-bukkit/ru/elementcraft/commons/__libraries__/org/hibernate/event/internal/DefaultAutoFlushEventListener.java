// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AutoFlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AutoFlushEventListener;

public class DefaultAutoFlushEventListener extends AbstractFlushingEventListener implements AutoFlushEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onAutoFlush(final AutoFlushEvent event) throws HibernateException {
        final EventSource source = event.getSession();
        final SessionEventListenerManager eventListenerManager = source.getEventListenerManager();
        final EventManager eventManager = source.getEventManager();
        final HibernateMonitoringEvent partialFlushEvent = eventManager.beginPartialFlushEvent();
        try {
            eventListenerManager.partialFlushStart();
            if (this.flushMightBeNeeded(source)) {
                final ActionQueue actionQueue = source.getActionQueue();
                final EventSource session = event.getSession();
                final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
                if (!event.isSkipPreFlush()) {
                    this.preFlush(session, persistenceContext);
                }
                final int oldSize = actionQueue.numberOfCollectionRemovals();
                this.flushEverythingToExecutions(event, persistenceContext, session);
                if (this.flushIsReallyNeeded(event, source)) {
                    DefaultAutoFlushEventListener.LOG.trace("Need to execute flush");
                    event.setFlushRequired(true);
                    final HibernateMonitoringEvent flushEvent = eventManager.beginFlushEvent();
                    try {
                        this.performExecutions(source);
                        this.postFlush(source);
                        this.postPostFlush(source);
                    }
                    finally {
                        eventManager.completeFlushEvent(flushEvent, event, true);
                    }
                    final StatisticsImplementor statistics = source.getFactory().getStatistics();
                    if (statistics.isStatisticsEnabled()) {
                        statistics.flush();
                    }
                }
                else {
                    DefaultAutoFlushEventListener.LOG.trace("No need to execute flush");
                    event.setFlushRequired(false);
                    actionQueue.clearFromFlushNeededCheck(oldSize);
                }
            }
        }
        finally {
            eventManager.completePartialFlushEvent(partialFlushEvent, event);
            eventListenerManager.partialFlushEnd(event.getNumberOfEntitiesProcessed(), event.getNumberOfEntitiesProcessed());
        }
    }
    
    @Override
    public void onAutoPreFlush(final EventSource source) throws HibernateException {
        final SessionEventListenerManager eventListenerManager = source.getEventListenerManager();
        eventListenerManager.prePartialFlushStart();
        final EventManager eventManager = source.getEventManager();
        final HibernateMonitoringEvent hibernateMonitoringEvent = eventManager.beginPrePartialFlush();
        try {
            if (this.flushMightBeNeeded(source)) {
                this.preFlush(source, source.getPersistenceContextInternal());
            }
        }
        finally {
            eventManager.completePrePartialFlush(hibernateMonitoringEvent, source);
            eventListenerManager.prePartialFlushEnd();
        }
    }
    
    private boolean flushIsReallyNeeded(final AutoFlushEvent event, final EventSource source) {
        return source.getHibernateFlushMode() == FlushMode.ALWAYS || source.getActionQueue().areTablesToBeUpdated(event.getQuerySpaces());
    }
    
    private boolean flushMightBeNeeded(final EventSource source) {
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        return !source.getHibernateFlushMode().lessThan(FlushMode.AUTO) && (persistenceContext.getNumberOfManagedEntities() > 0 || persistenceContext.getCollectionEntriesSize() > 0);
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, DefaultAutoFlushEventListener.class.getName());
    }
}
