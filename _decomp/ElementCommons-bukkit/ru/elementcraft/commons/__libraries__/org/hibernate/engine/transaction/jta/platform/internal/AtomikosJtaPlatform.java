// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class AtomikosJtaPlatform extends AbstractJtaPlatform
{
    public static final String TM_CLASS_NAME = "com.atomikos.icatch.jta.UserTransactionManager";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            return this.serviceRegistry().requireService(ClassLoaderService.class).classForName("com.atomikos.icatch.jta.UserTransactionManager").newInstance();
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not instantiate Atomikos TransactionManager", e);
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
    }
}
