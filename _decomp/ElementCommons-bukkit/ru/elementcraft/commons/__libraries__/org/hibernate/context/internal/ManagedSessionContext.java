// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.context.internal;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.AbstractCurrentSessionContext;

public class ManagedSessionContext extends AbstractCurrentSessionContext
{
    private static final ThreadLocal<Map<SessionFactory, Session>> CONTEXT_TL;
    
    public ManagedSessionContext(final SessionFactoryImplementor factory) {
        super(factory);
    }
    
    @Override
    public Session currentSession() {
        final Session current = existingSession(this.factory());
        if (current == null) {
            throw new HibernateException("No session currently bound to execution context");
        }
        this.validateExistingSession(current);
        return current;
    }
    
    public static boolean hasBind(final SessionFactory factory) {
        return existingSession(factory) != null;
    }
    
    public static Session bind(final Session session) {
        return sessionMap(true).put(session.getSessionFactory(), session);
    }
    
    public static Session unbind(final SessionFactory factory) {
        final Map<SessionFactory, Session> sessionMap = sessionMap();
        Session existing = null;
        if (sessionMap != null) {
            existing = sessionMap.remove(factory);
            doCleanup();
        }
        return existing;
    }
    
    private static Session existingSession(final SessionFactory factory) {
        final Map<SessionFactory, Session> sessionMap = sessionMap();
        if (sessionMap == null) {
            return null;
        }
        return sessionMap.get(factory);
    }
    
    protected static Map<SessionFactory, Session> sessionMap() {
        return sessionMap(false);
    }
    
    private static Map<SessionFactory, Session> sessionMap(final boolean createMap) {
        Map<SessionFactory, Session> sessionMap = ManagedSessionContext.CONTEXT_TL.get();
        if (sessionMap == null && createMap) {
            sessionMap = new HashMap<SessionFactory, Session>();
            ManagedSessionContext.CONTEXT_TL.set(sessionMap);
        }
        return sessionMap;
    }
    
    private static void doCleanup() {
        final Map<SessionFactory, Session> sessionMap = sessionMap(false);
        if (sessionMap != null && sessionMap.isEmpty()) {
            ManagedSessionContext.CONTEXT_TL.remove();
        }
    }
    
    static {
        CONTEXT_TL = new ThreadLocal<Map<SessionFactory, Session>>();
    }
}
