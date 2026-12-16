// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import java.sql.SQLException;
import java.sql.Connection;

public interface WorkExecutorVisitable<T>
{
    T accept(final WorkExecutor<T> p0, final Connection p1) throws SQLException;
}
