// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class BorlandEnterpriseServerJtaPlatform extends AbstractJtaPlatform
{
    protected static final String TM_NAME = "java:pm/TransactionManager";
    protected static final String UT_NAME = "java:comp/UserTransaction";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        return (TransactionManager)this.jndiService().locate("java:pm/TransactionManager");
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
    }
}
