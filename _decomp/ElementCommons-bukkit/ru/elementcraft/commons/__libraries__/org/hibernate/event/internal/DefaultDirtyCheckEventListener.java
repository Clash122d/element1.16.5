// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DirtyCheckEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DirtyCheckEventListener;

public class DefaultDirtyCheckEventListener extends AbstractFlushingEventListener implements DirtyCheckEventListener
{
    private static final CoreMessageLogger LOG;
    
    @Override
    public void onDirtyCheck(final DirtyCheckEvent event) throws HibernateException {
        final ActionQueue actionQueue = event.getSession().getActionQueue();
        final int oldSize = actionQueue.numberOfCollectionRemovals();
        try {
            this.flushEverythingToExecutions(event);
            final boolean wasNeeded = actionQueue.hasAnyQueuedActions();
            if (wasNeeded) {
                DefaultDirtyCheckEventListener.LOG.debug("Session dirty");
            }
            else {
                DefaultDirtyCheckEventListener.LOG.debug("Session not dirty");
            }
            event.setDirty(wasNeeded);
        }
        finally {
            actionQueue.clearFromFlushNeededCheck(oldSize);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(DefaultDirtyCheckEventListener.class);
    }
}
