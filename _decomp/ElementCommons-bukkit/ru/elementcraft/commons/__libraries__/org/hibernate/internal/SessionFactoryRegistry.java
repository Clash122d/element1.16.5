// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import javax.naming.Reference;
import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.Name;
import javax.naming.spi.ObjectFactory;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.JndiException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.JndiNameException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi.JndiService;
import javax.naming.event.NamingExceptionEvent;
import javax.naming.event.NamingEvent;
import javax.naming.event.NamespaceChangeListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.concurrent.ConcurrentHashMap;

public class SessionFactoryRegistry
{
    private static final CoreMessageLogger LOG;
    public static final SessionFactoryRegistry INSTANCE;
    private final ConcurrentHashMap<String, SessionFactoryImplementor> sessionFactoryMap;
    private final ConcurrentHashMap<String, String> nameUuidXref;
    private final NamespaceChangeListener listener;
    
    private SessionFactoryRegistry() {
        this.sessionFactoryMap = new ConcurrentHashMap<String, SessionFactoryImplementor>();
        this.nameUuidXref = new ConcurrentHashMap<String, String>();
        this.listener = new NamespaceChangeListener() {
            @Override
            public void objectAdded(final NamingEvent evt) {
                if (SessionFactoryRegistry.LOG.isDebugEnabled()) {
                    SessionFactoryRegistry.LOG.debugf("A factory was successfully bound to name: %s", evt.getNewBinding().getName());
                }
            }
            
            @Override
            public void objectRemoved(final NamingEvent evt) {
                final String jndiName = evt.getOldBinding().getName();
                SessionFactoryRegistry.LOG.factoryUnboundFromName(jndiName);
                final String uuid = SessionFactoryRegistry.this.nameUuidXref.remove(jndiName);
                if (uuid != null) {
                    SessionFactoryRegistry.this.sessionFactoryMap.remove(uuid);
                }
            }
            
            @Override
            public void objectRenamed(final NamingEvent evt) {
                final String oldJndiName = evt.getOldBinding().getName();
                final String newJndiName = evt.getNewBinding().getName();
                SessionFactoryRegistry.LOG.factoryJndiRename(oldJndiName, newJndiName);
                final String uuid = SessionFactoryRegistry.this.nameUuidXref.remove(oldJndiName);
                SessionFactoryRegistry.this.nameUuidXref.put(newJndiName, uuid);
            }
            
            @Override
            public void namingExceptionThrown(final NamingExceptionEvent evt) {
                SessionFactoryRegistry.LOG.namingExceptionAccessingFactory(evt.getException());
            }
        };
        SessionFactoryRegistry.LOG.debugf("Initializing SessionFactoryRegistry : %s", this);
    }
    
    public void addSessionFactory(final String uuid, final String name, final boolean isNameAlsoJndiName, final SessionFactoryImplementor instance, final JndiService jndiService) {
        if (uuid == null) {
            throw new IllegalArgumentException("SessionFactory UUID cannot be null");
        }
        SessionFactoryRegistry.LOG.debugf("Registering SessionFactory: %s (%s)", uuid, (name == null) ? "<unnamed>" : name);
        this.sessionFactoryMap.put(uuid, instance);
        if (name != null) {
            this.nameUuidXref.put(name, uuid);
        }
        if (name == null || !isNameAlsoJndiName) {
            SessionFactoryRegistry.LOG.debug("Not binding SessionFactory to JNDI, no JNDI name configured");
            return;
        }
        SessionFactoryRegistry.LOG.debugf("Attempting to bind SessionFactory [%s] to JNDI", name);
        try {
            jndiService.bind(name, instance);
            SessionFactoryRegistry.LOG.factoryBoundToJndiName(name);
            try {
                jndiService.addListener(name, this.listener);
            }
            catch (final Exception e) {
                SessionFactoryRegistry.LOG.couldNotBindJndiListener();
            }
        }
        catch (final JndiNameException e2) {
            SessionFactoryRegistry.LOG.invalidJndiName(name, e2);
        }
        catch (final JndiException e3) {
            SessionFactoryRegistry.LOG.unableToBindFactoryToJndi(e3);
        }
    }
    
    public void removeSessionFactory(final String uuid, final String name, final boolean isNameAlsoJndiName, final JndiService jndiService) {
        if (name != null) {
            this.nameUuidXref.remove(name);
            if (isNameAlsoJndiName) {
                try {
                    SessionFactoryRegistry.LOG.tracef("Unbinding SessionFactory from JNDI : %s", name);
                    jndiService.unbind(name);
                    SessionFactoryRegistry.LOG.factoryUnboundFromJndiName(name);
                }
                catch (final JndiNameException e) {
                    SessionFactoryRegistry.LOG.invalidJndiName(name, e);
                }
                catch (final JndiException e2) {
                    SessionFactoryRegistry.LOG.unableToUnbindFactoryFromJndi(e2);
                }
            }
        }
        this.sessionFactoryMap.remove(uuid);
    }
    
    public SessionFactoryImplementor getNamedSessionFactory(final String name) {
        SessionFactoryRegistry.LOG.debugf("Lookup: name=%s", name);
        final String uuid = this.nameUuidXref.get(name);
        return (uuid == null) ? null : this.getSessionFactory(uuid);
    }
    
    public SessionFactoryImplementor getSessionFactory(final String uuid) {
        SessionFactoryRegistry.LOG.debugf("Lookup: uid=%s", uuid);
        final SessionFactoryImplementor sessionFactory = this.sessionFactoryMap.get(uuid);
        if (sessionFactory == null && SessionFactoryRegistry.LOG.isDebugEnabled()) {
            SessionFactoryRegistry.LOG.debugf("Not found: %s", uuid);
            SessionFactoryRegistry.LOG.debug(this.sessionFactoryMap.toString());
        }
        return sessionFactory;
    }
    
    public SessionFactoryImplementor findSessionFactory(final String uuid, final String name) {
        SessionFactoryImplementor sessionFactory = this.getSessionFactory(uuid);
        if (sessionFactory == null && StringHelper.isNotEmpty(name)) {
            sessionFactory = this.getNamedSessionFactory(name);
        }
        return sessionFactory;
    }
    
    public boolean hasRegistrations() {
        return !this.sessionFactoryMap.isEmpty();
    }
    
    public void clearRegistrations() {
        this.nameUuidXref.clear();
        for (final SessionFactory factory : this.sessionFactoryMap.values()) {
            try {
                factory.close();
            }
            catch (final Exception ex) {}
        }
        this.sessionFactoryMap.clear();
    }
    
    static {
        LOG = CoreLogging.messageLogger(SessionFactoryRegistry.class);
        INSTANCE = new SessionFactoryRegistry();
    }
    
    public static class ObjectFactoryImpl implements ObjectFactory
    {
        @Override
        public Object getObjectInstance(final Object reference, final Name name, final Context nameCtx, final Hashtable<?, ?> environment) {
            SessionFactoryRegistry.LOG.debugf("JNDI lookup: %s", name);
            final String uuid = (String)((Reference)reference).get(0).getContent();
            SessionFactoryRegistry.LOG.tracef("Resolved to UUID = %s", uuid);
            return SessionFactoryRegistry.INSTANCE.getSessionFactory(uuid);
        }
    }
}
