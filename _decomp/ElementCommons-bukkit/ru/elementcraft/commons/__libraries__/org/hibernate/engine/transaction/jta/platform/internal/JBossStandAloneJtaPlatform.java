// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class JBossStandAloneJtaPlatform extends AbstractJtaPlatform
{
    public static final String JBOSS_TM_CLASS_NAME = "com.arjuna.ats.jta.TransactionManager";
    public static final String JBOSS_UT_CLASS_NAME = "com.arjuna.ats.jta.UserTransaction";
    private static final WildFlyStandAloneJtaPlatform wildflyBasedAlternative;
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            return JBossStandAloneJtaPlatform.wildflyBasedAlternative.locateTransactionManager();
        }
        catch (final Exception ex) {
            try {
                return (TransactionManager)this.serviceRegistry().requireService(ClassLoaderService.class).classForName("com.arjuna.ats.jta.TransactionManager").getMethod("transactionManager", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            }
            catch (final Exception e) {
                throw new JtaPlatformException("Could not obtain JBoss Transactions transaction manager instance", e);
            }
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        try {
            return JBossStandAloneJtaPlatform.wildflyBasedAlternative.locateUserTransaction();
        }
        catch (final Exception ex) {
            try {
                return (UserTransaction)this.serviceRegistry().requireService(ClassLoaderService.class).classForName("com.arjuna.ats.jta.UserTransaction").getMethod("userTransaction", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            }
            catch (final Exception e) {
                throw new JtaPlatformException("Could not obtain JBoss Transactions user transaction instance", e);
            }
        }
    }
    
    static {
        wildflyBasedAlternative = new WildFlyStandAloneJtaPlatform();
    }
}
