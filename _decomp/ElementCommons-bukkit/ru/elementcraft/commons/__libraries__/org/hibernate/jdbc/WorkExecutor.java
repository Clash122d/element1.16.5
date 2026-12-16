// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import java.sql.SQLException;
import java.sql.Connection;

public class WorkExecutor<T>
{
    public T executeWork(final Work work, final Connection connection) throws SQLException {
        work.execute(connection);
        return null;
    }
    
    public T executeReturningWork(final ReturningWork<T> work, final Connection connection) throws SQLException {
        return work.execute(connection);
    }
}
