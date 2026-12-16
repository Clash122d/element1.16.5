// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;

public class NoJtaPlatform implements JtaPlatform
{
    public static final NoJtaPlatform INSTANCE;
    
    @Override
    public TransactionManager retrieveTransactionManager() {
        return null;
    }
    
    @Override
    public UserTransaction retrieveUserTransaction() {
        return null;
    }
    
    @Override
    public Object getTransactionIdentifier(final Transaction transaction) {
        return null;
    }
    
    @Override
    public void registerSynchronization(final Synchronization synchronization) {
    }
    
    @Override
    public boolean canRegisterSynchronization() {
        return false;
    }
    
    @Override
    public int getCurrentStatus() throws SystemException {
        return 5;
    }
    
    static {
        INSTANCE = new NoJtaPlatform();
    }
}
