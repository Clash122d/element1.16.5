// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.support;

import java.sql.SQLException;

public interface DatabaseConnectionProxyFactory
{
    DatabaseConnection createProxy(final DatabaseConnection p0) throws SQLException;
}
