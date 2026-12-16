// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;

public interface JdbcResourceTransaction
{
    void begin();
    
    void commit();
    
    void rollback();
    
    TransactionStatus getStatus();
}
