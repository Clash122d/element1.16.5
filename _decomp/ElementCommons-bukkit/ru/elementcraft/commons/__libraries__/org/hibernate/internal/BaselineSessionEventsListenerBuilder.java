// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.StatisticalLoggingSessionEventListener;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;

public class BaselineSessionEventsListenerBuilder
{
    private static final SessionEventListener[] EMPTY;
    private final boolean logSessionMetrics;
    private final Class<? extends SessionEventListener> autoListener;
    
    public BaselineSessionEventsListenerBuilder(final boolean logSessionMetrics, final Class<? extends SessionEventListener> autoListener) {
        this.logSessionMetrics = logSessionMetrics;
        this.autoListener = autoListener;
    }
    
    public boolean isLogSessionMetrics() {
        return this.logSessionMetrics;
    }
    
    public Class<? extends SessionEventListener> getAutoListener() {
        return this.autoListener;
    }
    
    public List<SessionEventListener> buildBaselineList() {
        final SessionEventListener[] sessionEventListeners = this.buildBaseline();
        final ArrayList<SessionEventListener> list = new ArrayList<SessionEventListener>(sessionEventListeners.length + 3);
        Collections.addAll(list, sessionEventListeners);
        return list;
    }
    
    public SessionEventListener[] buildBaseline() {
        final boolean addStats = this.logSessionMetrics && StatisticalLoggingSessionEventListener.isLoggingEnabled();
        final boolean addAutoListener = this.autoListener != null;
        SessionEventListener[] arr;
        if (addStats && addAutoListener) {
            arr = new SessionEventListener[] { buildStatsListener(), buildAutoListener(this.autoListener) };
        }
        else if (!addStats && addAutoListener) {
            arr = new SessionEventListener[] { buildAutoListener(this.autoListener) };
        }
        else if (addStats && !addAutoListener) {
            arr = new SessionEventListener[] { buildStatsListener() };
        }
        else {
            arr = BaselineSessionEventsListenerBuilder.EMPTY;
        }
        return arr;
    }
    
    private static SessionEventListener buildAutoListener(final Class<? extends SessionEventListener> autoListener) {
        try {
            return (SessionEventListener)autoListener.newInstance();
        }
        catch (final Exception e) {
            throw new HibernateException("Unable to instantiate specified auto SessionEventListener : " + autoListener.getName(), (Throwable)e);
        }
    }
    
    private static SessionEventListener buildStatsListener() {
        return new StatisticalLoggingSessionEventListener();
    }
    
    static {
        EMPTY = new SessionEventListener[0];
    }
}
