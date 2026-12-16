// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class BitronixJtaPlatform extends AbstractJtaPlatform
{
    public static final String TM_CLASS_NAME = "bitronix.tm.TransactionManagerServices";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            final Method getTransactionManagerMethod = this.serviceRegistry().requireService(ClassLoaderService.class).classForName("bitronix.tm.TransactionManagerServices").getMethod("getTransactionManager", (Class<?>[])new Class[0]);
            return (TransactionManager)getTransactionManagerMethod.invoke(null, new Object[0]);
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not locate Bitronix TransactionManager", e);
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
    }
}
