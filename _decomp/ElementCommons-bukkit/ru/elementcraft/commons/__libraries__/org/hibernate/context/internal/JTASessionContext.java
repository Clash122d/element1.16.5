// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.context.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.jta.JtaStatusHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.AbstractCurrentSessionContext;

public class JTASessionContext extends AbstractCurrentSessionContext
{
    private static final CoreMessageLogger LOG;
    private final transient Map<Object, Session> currentSessionMap;
    
    public JTASessionContext(final SessionFactoryImplementor factory) {
        super(factory);
        this.currentSessionMap = new ConcurrentHashMap<Object, Session>();
    }
    
    @Override
    public Session currentSession() throws HibernateException {
        final JtaPlatform jtaPlatform = this.factory().getServiceRegistry().requireService(JtaPlatform.class);
        final TransactionManager transactionManager = jtaPlatform.retrieveTransactionManager();
        if (transactionManager == null) {
            throw new HibernateException("No TransactionManagerLookup specified");
        }
        Transaction txn;
        try {
            txn = transactionManager.getTransaction();
            if (txn == null) {
                throw new HibernateException("Unable to locate current JTA transaction");
            }
            if (!JtaStatusHelper.isActive(txn.getStatus())) {
                throw new HibernateException("Current transaction is not in progress");
            }
        }
        catch (final HibernateException e) {
            throw e;
        }
        catch (final Throwable t) {
            throw new HibernateException("Problem locating/validating JTA transaction", t);
        }
        final Object txnIdentifier = jtaPlatform.getTransactionIdentifier(txn);
        Session currentSession = this.currentSessionMap.get(txnIdentifier);
        if (currentSession == null) {
            currentSession = this.buildOrObtainSession();
            try {
                txn.registerSynchronization(this.buildCleanupSynch(txnIdentifier));
            }
            catch (final Throwable t2) {
                try {
                    currentSession.close();
                }
                catch (final Throwable e2) {
                    JTASessionContext.LOG.debug("Unable to release generated current-session on failed synchronization registration", e2);
                }
                throw new HibernateException("Unable to register cleanup Synchronization with TransactionManager");
            }
            this.currentSessionMap.put(txnIdentifier, currentSession);
        }
        else {
            this.validateExistingSession(currentSession);
        }
        return currentSession;
    }
    
    private CleanupSync buildCleanupSynch(final Object transactionIdentifier) {
        return new CleanupSync(transactionIdentifier, this);
    }
    
    protected Session buildOrObtainSession() {
        return this.baseSessionBuilder().autoClose(this.isAutoCloseEnabled()).connectionHandlingMode(this.getConnectionHandlingMode()).flushMode(this.isAutoFlushEnabled() ? FlushMode.AUTO : FlushMode.MANUAL).openSession();
    }
    
    protected boolean isAutoCloseEnabled() {
        return true;
    }
    
    protected boolean isAutoFlushEnabled() {
        return true;
    }
    
    protected PhysicalConnectionHandlingMode getConnectionHandlingMode() {
        return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_AFTER_STATEMENT;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, JTASessionContext.class.getName());
    }
    
    protected static class CleanupSync implements Synchronization
    {
        private final Object transactionIdentifier;
        private final JTASessionContext context;
        
        public CleanupSync(final Object transactionIdentifier, final JTASessionContext context) {
            this.transactionIdentifier = transactionIdentifier;
            this.context = context;
        }
        
        @Override
        public void beforeCompletion() {
        }
        
        @Override
        public void afterCompletion(final int i) {
            this.context.currentSessionMap.remove(this.transactionIdentifier);
        }
    }
}
