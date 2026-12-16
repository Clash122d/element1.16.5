// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;

public interface DdlTransactionIsolator
{
    JdbcContext getJdbcContext();
    
    Connection getIsolatedConnection();
    
    Connection getIsolatedConnection(final boolean p0);
    
    void release();
}
