// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class WeblogicJtaPlatform extends AbstractJtaPlatform
{
    public static final String TM_NAME = "ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager";
    public static final String UT_NAME = "ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction";
    
    @Override
    protected TransactionManager locateTransactionManager() {
        return (TransactionManager)this.jndiService().locate("ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager");
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction");
    }
}
