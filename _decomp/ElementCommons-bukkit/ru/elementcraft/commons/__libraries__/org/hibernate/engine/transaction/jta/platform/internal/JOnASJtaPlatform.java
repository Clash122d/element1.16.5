// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class JOnASJtaPlatform extends AbstractJtaPlatform
{
    public static final String UT_NAME = "java:comp/UserTransaction";
    public static final String TM_CLASS_NAME = "org.objectweb.jonas_tm.Current";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            final Class clazz = Class.forName("org.objectweb.jonas_tm.Current");
            final Method getTransactionManagerMethod = clazz.getMethod("getTransactionManager", (Class[])new Class[0]);
            return (TransactionManager)getTransactionManagerMethod.invoke(null, new Object[0]);
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not obtain JOnAS transaction manager instance", e);
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
    }
}
