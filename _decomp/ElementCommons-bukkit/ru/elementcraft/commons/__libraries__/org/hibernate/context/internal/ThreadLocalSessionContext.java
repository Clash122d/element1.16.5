// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.context.internal;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import java.lang.reflect.Method;
import java.io.Serializable;
import java.util.function.Supplier;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.lang.reflect.Proxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.AbstractCurrentSessionContext;

public class ThreadLocalSessionContext extends AbstractCurrentSessionContext
{
    private static final CoreMessageLogger LOG;
    private static final Class<?>[] SESSION_PROXY_INTERFACES;
    private static final ThreadLocal<Map<SessionFactory, Session>> CONTEXT_TL;
    
    public ThreadLocalSessionContext(final SessionFactoryImplementor factory) {
        super(factory);
    }
    
    @Override
    public final Session currentSession() throws HibernateException {
        Session current = existingSession(this.factory());
        if (current == null) {
            current = this.buildOrObtainSession();
            current.getTransaction().registerSynchronization(this.buildCleanupSynch());
            if (this.needsWrapping(current)) {
                current = this.wrap(current);
            }
            doBind(current, this.factory());
        }
        else {
            this.validateExistingSession(current);
        }
        return current;
    }
    
    private boolean needsWrapping(final Session session) {
        return !Proxy.isProxyClass(session.getClass()) || !(Proxy.getInvocationHandler(session) instanceof TransactionProtectionWrapper);
    }
    
    protected SessionFactoryImplementor getFactory() {
        return this.factory();
    }
    
    protected Session buildOrObtainSession() {
        return this.baseSessionBuilder().autoClose(this.isAutoCloseEnabled()).connectionHandlingMode(this.getConnectionHandlingMode()).flushMode(this.isAutoFlushEnabled() ? FlushMode.AUTO : FlushMode.MANUAL).openSession();
    }
    
    protected CleanupSync buildCleanupSynch() {
        return new CleanupSync(this.factory());
    }
    
    protected boolean isAutoCloseEnabled() {
        return true;
    }
    
    protected boolean isAutoFlushEnabled() {
        return true;
    }
    
    protected PhysicalConnectionHandlingMode getConnectionHandlingMode() {
        return this.factory().getSessionFactoryOptions().getPhysicalConnectionHandlingMode();
    }
    
    protected Session wrap(final Session session) {
        final TransactionProtectionWrapper wrapper = new TransactionProtectionWrapper(session);
        final Session wrapped = (Session)Proxy.newProxyInstance(Session.class.getClassLoader(), ThreadLocalSessionContext.SESSION_PROXY_INTERFACES, wrapper);
        wrapper.setWrapped(wrapped);
        return wrapped;
    }
    
    public static void bind(final Session session) {
        doBind(session, session.getSessionFactory());
    }
    
    private static void terminateOrphanedSession(final Session orphan) {
        if (orphan != null) {
            ThreadLocalSessionContext.LOG.alreadySessionBound();
            try {
                final Transaction orphanTransaction = orphan.getTransaction();
                if (orphanTransaction != null && orphanTransaction.getStatus() == TransactionStatus.ACTIVE) {
                    try {
                        orphanTransaction.rollback();
                    }
                    catch (final Throwable t) {
                        ThreadLocalSessionContext.LOG.debug("Unable to rollback transaction for orphaned session", t);
                    }
                }
            }
            finally {
                try {
                    orphan.close();
                }
                catch (final Throwable t2) {
                    ThreadLocalSessionContext.LOG.debug("Unable to close orphaned session", t2);
                }
            }
        }
    }
    
    public static Session unbind(final SessionFactory factory) {
        return doUnbind(factory);
    }
    
    private static Session existingSession(final SessionFactory factory) {
        return sessionMap().get(factory);
    }
    
    protected static Map<SessionFactory, Session> sessionMap() {
        return ThreadLocalSessionContext.CONTEXT_TL.get();
    }
    
    private static void doBind(final Session session, final SessionFactory factory) {
        final Session orphanedPreviousSession = sessionMap().put(factory, session);
        terminateOrphanedSession(orphanedPreviousSession);
    }
    
    private static Session doUnbind(final SessionFactory factory) {
        final Map<SessionFactory, Session> sessionMap = sessionMap();
        final Session session = sessionMap.remove(factory);
        if (sessionMap.isEmpty()) {
            ThreadLocalSessionContext.CONTEXT_TL.remove();
        }
        return session;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, ThreadLocalSessionContext.class.getName());
        SESSION_PROXY_INTERFACES = new Class[] { Session.class, SessionImplementor.class, EventSource.class, LobCreationContext.class };
        CONTEXT_TL = ThreadLocal.withInitial((Supplier<? extends Map<SessionFactory, Session>>)HashMap::new);
    }
    
    protected static class CleanupSync implements Synchronization, Serializable
    {
        protected final SessionFactory factory;
        
        public CleanupSync(final SessionFactory factory) {
            this.factory = factory;
        }
        
        @Override
        public void beforeCompletion() {
        }
        
        @Override
        public void afterCompletion(final int i) {
            ThreadLocalSessionContext.unbind(this.factory);
        }
    }
    
    private class TransactionProtectionWrapper implements InvocationHandler, Serializable
    {
        private final Session realSession;
        private Session wrappedSession;
        
        public TransactionProtectionWrapper(final Session realSession) {
            this.realSession = realSession;
        }
        
        @Override
        public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
            final String methodName = method.getName();
            if ("equals".equals(methodName) && method.getParameterCount() == 1) {
                if (args[0] == null || !Proxy.isProxyClass(args[0].getClass())) {
                    return false;
                }
                return this.equals(Proxy.getInvocationHandler(args[0]));
            }
            else {
                if ("hashCode".equals(methodName) && method.getParameterCount() == 0) {
                    return this.hashCode();
                }
                if ("toString".equals(methodName) && method.getParameterCount() == 0) {
                    return String.format(Locale.ROOT, "ThreadLocalSessionContext.TransactionProtectionWrapper[%s]", this.realSession);
                }
                try {
                    if ("close".equals(methodName)) {
                        ThreadLocalSessionContext.unbind(this.realSession.getSessionFactory());
                    }
                    else if ("getStatistics".equals(methodName) || "isOpen".equals(methodName) || "getListeners".equals(methodName)) {
                        ThreadLocalSessionContext.LOG.tracef("Allowing invocation [%s] to proceed to real session", methodName);
                    }
                    else if (!this.realSession.isOpen()) {
                        ThreadLocalSessionContext.LOG.tracef("Allowing invocation [%s] to proceed to real (closed) session", methodName);
                    }
                    else if (this.realSession.getTransaction().getStatus() != TransactionStatus.ACTIVE) {
                        if (!"beginTransaction".equals(methodName) && !"getTransaction".equals(methodName) && !"isTransactionInProgress".equals(methodName) && !"setFlushMode".equals(methodName) && !"setHibernateFlushMode".equals(methodName) && !"getFactory".equals(methodName) && !"getSessionFactory".equals(methodName) && !"getJdbcCoordinator".equals(methodName) && !"getTenantIdentifier".equals(methodName)) {
                            throw new HibernateException("Calling method '" + methodName + "' is not valid without an active transaction (Current status: " + this.realSession.getTransaction().getStatus());
                        }
                        ThreadLocalSessionContext.LOG.tracef("Allowing invocation [%s] to proceed to real (non-transacted) session", methodName);
                    }
                    ThreadLocalSessionContext.LOG.tracef("Allowing proxy invocation [%s] to proceed to real session", methodName);
                    return method.invoke(this.realSession, args);
                }
                catch (final InvocationTargetException e) {
                    if (e.getTargetException() instanceof RuntimeException) {
                        throw e.getTargetException();
                    }
                    throw e;
                }
            }
        }
        
        public void setWrapped(final Session wrapped) {
            this.wrappedSession = wrapped;
        }
        
        private void writeObject(final ObjectOutputStream oos) throws IOException {
            oos.defaultWriteObject();
            if (ThreadLocalSessionContext.existingSession(ThreadLocalSessionContext.this.factory()) == this.wrappedSession) {
                ThreadLocalSessionContext.unbind(ThreadLocalSessionContext.this.factory());
            }
        }
        
        private void readObject(final ObjectInputStream ois) throws IOException, ClassNotFoundException {
            ois.defaultReadObject();
            this.realSession.getTransaction().registerSynchronization(ThreadLocalSessionContext.this.buildCleanupSynch());
            ThreadLocalSessionContext.doBind(this.wrappedSession, ThreadLocalSessionContext.this.factory());
        }
    }
}
