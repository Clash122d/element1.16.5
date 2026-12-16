// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.sql.SQLException;

public final class JdbcExceptionHelper
{
    private JdbcExceptionHelper() {
    }
    
    public static int extractErrorCode(final SQLException sqlException) {
        int errorCode = sqlException.getErrorCode();
        for (SQLException nested = sqlException.getNextException(); errorCode == 0 && nested != null; errorCode = nested.getErrorCode(), nested = nested.getNextException()) {}
        return errorCode;
    }
    
    public static String extractSqlState(final SQLException sqlException) {
        String sqlState = sqlException.getSQLState();
        for (SQLException nested = sqlException.getNextException(); sqlState == null && nested != null; sqlState = nested.getSQLState(), nested = nested.getNextException()) {}
        return sqlState;
    }
    
    public static String extractSqlStateClassCode(final SQLException sqlException) {
        return determineSqlStateClassCode(extractSqlState(sqlException));
    }
    
    public static String determineSqlStateClassCode(final String sqlState) {
        if (sqlState == null || sqlState.length() < 2) {
            return sqlState;
        }
        return sqlState.substring(0, 2);
    }
}
