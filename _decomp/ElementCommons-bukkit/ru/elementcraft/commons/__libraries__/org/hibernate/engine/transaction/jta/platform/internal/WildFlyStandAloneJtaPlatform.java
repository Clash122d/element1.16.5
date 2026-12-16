// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class WildFlyStandAloneJtaPlatform extends AbstractJtaPlatform
{
    public static final String WILDFLY_TM_CLASS_NAME = "org.wildfly.transaction.client.ContextTransactionManager";
    public static final String WILDFLY_UT_CLASS_NAME = "org.wildfly.transaction.client.LocalUserTransaction";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            return (TransactionManager)this.serviceRegistry().requireService(ClassLoaderService.class).classForName("org.wildfly.transaction.client.ContextTransactionManager").getMethod("getInstance", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not obtain WildFly Transaction Client transaction manager instance", e);
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        try {
            return (UserTransaction)this.serviceRegistry().requireService(ClassLoaderService.class).classForName("org.wildfly.transaction.client.LocalUserTransaction").getMethod("getInstance", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not obtain WildFly Transaction Client user transaction instance", e);
        }
    }
}
