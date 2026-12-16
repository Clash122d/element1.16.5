// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;

public interface JdbcSessionOwner
{
    JdbcSessionContext getJdbcSessionContext();
    
    JdbcConnectionAccess getJdbcConnectionAccess();
    
    TransactionCoordinator getTransactionCoordinator();
    
    void startTransactionBoundary();
    
    void afterTransactionBegin();
    
    void beforeTransactionCompletion();
    
    void afterTransactionCompletion(final boolean p0, final boolean p1);
    
    void flushBeforeTransactionCompletion();
    
    Integer getJdbcBatchSize();
    
    EventManager getEventManager();
    
    default SqlExceptionHelper getSqlExceptionHelper() {
        return this.getJdbcSessionContext().getJdbcServices().getSqlExceptionHelper();
    }
}
