// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.JndiException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class JBossAppServerJtaPlatform extends AbstractJtaPlatform
{
    public static final String AS7_TM_NAME = "java:jboss/TransactionManager";
    public static final String AS4_TM_NAME = "java:/TransactionManager";
    public static final String JBOSS_UT_NAME = "java:jboss/UserTransaction";
    public static final String UT_NAME = "java:comp/UserTransaction";
    
    @Override
    protected boolean canCacheUserTransactionByDefault() {
        return true;
    }
    
    @Override
    protected boolean canCacheTransactionManagerByDefault() {
        return true;
    }
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            return (TransactionManager)this.jndiService().locate("java:jboss/TransactionManager");
        }
        catch (final JndiException jndiException) {
            try {
                return (TransactionManager)this.jndiService().locate("java:/TransactionManager");
            }
            catch (final JndiException jndiExceptionInner) {
                throw new JndiException("unable to find transaction manager", jndiException);
            }
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        try {
            return (UserTransaction)this.jndiService().locate("java:jboss/UserTransaction");
        }
        catch (final JndiException jndiException) {
            try {
                return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
            }
            catch (final JndiException jndiExceptionInner) {
                throw new JndiException("unable to find UserTransaction", jndiException);
            }
        }
    }
}
