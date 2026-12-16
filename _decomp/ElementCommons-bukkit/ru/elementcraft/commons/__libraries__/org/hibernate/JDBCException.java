// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.sql.SQLException;

public class JDBCException extends HibernateException
{
    private final SQLException sqlException;
    private final String message;
    private final String sql;
    
    public JDBCException(final String message, final SQLException cause) {
        super(message, cause);
        this.message = message;
        this.sqlException = cause;
        this.sql = null;
    }
    
    public JDBCException(final String message, final SQLException cause, final String sql) {
        super((sql == null) ? message : (message + " [" + sql), (Throwable)cause);
        this.message = message;
        this.sqlException = cause;
        this.sql = sql;
    }
    
    public String getSQLState() {
        return this.sqlException.getSQLState();
    }
    
    public int getErrorCode() {
        return this.sqlException.getErrorCode();
    }
    
    public SQLException getSQLException() {
        return this.sqlException;
    }
    
    public String getSQL() {
        return this.sql;
    }
    
    public String getErrorMessage() {
        return this.message;
    }
}
