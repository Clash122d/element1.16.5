// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.sql.SQLException;

public interface JdbcStatementBackwardsCompat
{
    String enquoteIdentifier(final String p0, final boolean p1) throws SQLException;
    
    boolean isSimpleIdentifier(final String p0) throws SQLException;
}
