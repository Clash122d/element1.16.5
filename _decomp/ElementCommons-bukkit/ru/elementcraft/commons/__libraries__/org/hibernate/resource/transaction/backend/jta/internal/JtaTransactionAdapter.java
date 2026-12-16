// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;

public interface JtaTransactionAdapter
{
    void begin();
    
    void commit();
    
    void rollback();
    
    TransactionStatus getStatus();
    
    void markRollbackOnly();
    
    void setTimeOut(final int p0);
}
