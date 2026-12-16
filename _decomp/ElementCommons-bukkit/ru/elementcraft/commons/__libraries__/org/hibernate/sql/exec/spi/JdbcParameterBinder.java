// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.sql.SQLException;
import java.sql.PreparedStatement;

public interface JdbcParameterBinder
{
    public static final JdbcParameterBinder NOOP = (statement, startPosition, jdbcParameterBindings, executionContext) -> {};
    
    void bindParameterValue(final PreparedStatement p0, final int p1, final JdbcParameterBindings p2, final ExecutionContext p3) throws SQLException;
}
