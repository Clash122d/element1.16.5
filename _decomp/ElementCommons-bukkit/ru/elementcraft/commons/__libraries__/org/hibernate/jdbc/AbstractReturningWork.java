// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import java.sql.SQLException;
import java.sql.Connection;

public abstract class AbstractReturningWork<T> implements ReturningWork<T>, WorkExecutorVisitable<T>
{
    @Override
    public T accept(final WorkExecutor<T> executor, final Connection connection) throws SQLException {
        return executor.executeReturningWork(this, connection);
    }
}
