// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jdbc;

import java.sql.SQLException;
import java.sql.Connection;

@FunctionalInterface
public interface ReturningWork<T>
{
    T execute(final Connection p0) throws SQLException;
}
