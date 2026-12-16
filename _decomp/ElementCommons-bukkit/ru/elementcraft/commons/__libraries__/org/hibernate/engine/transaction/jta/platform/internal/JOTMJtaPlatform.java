// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class JOTMJtaPlatform extends AbstractJtaPlatform
{
    public static final String TM_CLASS_NAME = "org.objectweb.jotm.Current";
    public static final String UT_NAME = "java:comp/UserTransaction";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            return (TransactionManager)this.serviceRegistry().requireService(ClassLoaderService.class).classForName("org.objectweb.jotm.Current").getMethod("getTransactionManager", (Class<?>[])new Class[0]).invoke(null, (Object[])null);
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not obtain JOTM transaction manager instance", e);
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
    }
}
