// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEventListener;

public class DefaultFlushEventListener extends AbstractFlushingEventListener implements FlushEventListener
{
    @Override
    public void onFlush(final FlushEvent event) throws HibernateException {
        final EventSource source = event.getSession();
        final PersistenceContext persistenceContext = source.getPersistenceContextInternal();
        final EventManager eventManager = source.getEventManager();
        if (persistenceContext.getNumberOfManagedEntities() > 0 || persistenceContext.getCollectionEntriesSize() > 0) {
            final HibernateMonitoringEvent flushEvent = eventManager.beginFlushEvent();
            try {
                source.getEventListenerManager().flushStart();
                this.flushEverythingToExecutions(event);
                this.performExecutions(source);
                this.postFlush(source);
            }
            finally {
                eventManager.completeFlushEvent(flushEvent, event);
                source.getEventListenerManager().flushEnd(event.getNumberOfEntitiesProcessed(), event.getNumberOfCollectionsProcessed());
            }
            this.postPostFlush(source);
            final StatisticsImplementor statistics = source.getFactory().getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.flush();
            }
        }
        else if (source.getActionQueue().hasAnyQueuedActions()) {
            this.performExecutions(source);
        }
    }
}
