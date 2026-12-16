// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface JtaPlatform extends Service
{
    TransactionManager retrieveTransactionManager();
    
    UserTransaction retrieveUserTransaction();
    
    Object getTransactionIdentifier(final Transaction p0);
    
    boolean canRegisterSynchronization();
    
    void registerSynchronization(final Synchronization p0);
    
    int getCurrentStatus() throws SystemException;
}
