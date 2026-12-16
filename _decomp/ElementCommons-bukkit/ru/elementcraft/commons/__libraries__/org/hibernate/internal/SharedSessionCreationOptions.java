// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.spi.TransactionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;

public interface SharedSessionCreationOptions extends SessionCreationOptions
{
    boolean isTransactionCoordinatorShared();
    
    TransactionCoordinator getTransactionCoordinator();
    
    JdbcCoordinator getJdbcCoordinator();
    
    TransactionImplementor getTransaction();
    
    ActionQueue.TransactionCompletionProcesses getTransactionCompletionProcesses();
}
