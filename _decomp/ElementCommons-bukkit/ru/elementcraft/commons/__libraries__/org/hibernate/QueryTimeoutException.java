// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.sql.SQLException;

public class QueryTimeoutException extends JDBCException
{
    public QueryTimeoutException(final String message, final SQLException sqlException, final String sql) {
        super(message, sqlException, sql);
    }
}
