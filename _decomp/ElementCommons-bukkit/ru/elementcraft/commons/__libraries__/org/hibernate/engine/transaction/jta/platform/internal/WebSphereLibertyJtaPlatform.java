// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.RollbackException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class WebSphereLibertyJtaPlatform extends AbstractJtaPlatform
{
    public static final String TMF_CLASS_NAME = "com.ibm.tx.jta.TransactionManagerFactory";
    public static final String UT_NAME = "java:comp/UserTransaction";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            return (TransactionManager)this.serviceRegistry().requireService(ClassLoaderService.class).classForName("com.ibm.tx.jta.TransactionManagerFactory").getMethod("getTransactionManager", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not obtain WebSphere Liberty transaction manager instance", e);
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
    }
    
    @Override
    public boolean canRegisterSynchronization() {
        try {
            return this.getCurrentStatus() == 0;
        }
        catch (final SystemException x) {
            throw new RuntimeException(x);
        }
    }
    
    @Override
    public int getCurrentStatus() throws SystemException {
        return NullnessUtil.castNonNull(this.retrieveTransactionManager()).getStatus();
    }
    
    @Override
    public Object getTransactionIdentifier(final Transaction transaction) {
        return transaction;
    }
    
    @Override
    public void registerSynchronization(final Synchronization synchronization) {
        try {
            NullnessUtil.castNonNull(this.retrieveTransactionManager()).getTransaction().registerSynchronization(synchronization);
        }
        catch (final RollbackException | SystemException x) {
            throw new RuntimeException(x);
        }
    }
}
