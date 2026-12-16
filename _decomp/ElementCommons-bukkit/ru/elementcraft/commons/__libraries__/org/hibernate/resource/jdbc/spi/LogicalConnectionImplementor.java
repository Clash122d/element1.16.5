// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.LogicalConnection;

public interface LogicalConnectionImplementor extends LogicalConnection
{
    Connection getPhysicalConnection();
    
    PhysicalConnectionHandlingMode getConnectionHandlingMode();
    
    void afterStatement();
    
    void beforeTransactionCompletion();
    
    void afterTransaction();
    
    Connection manualDisconnect();
    
    void manualReconnect(final Connection p0);
    
    PhysicalJdbcTransaction getPhysicalJdbcTransaction();
    
    void serialize(final ObjectOutputStream p0) throws IOException;
}
