// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.io.PrintStream;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.PrintWriter;
import java.sql.SQLIntegrityConstraintViolationException;

public final class JdbcSQLIntegrityConstraintViolationException extends SQLIntegrityConstraintViolationException implements JdbcException
{
    private static final long serialVersionUID = 1L;
    private final String originalMessage;
    private final String stackTrace;
    private String message;
    private String sql;
    
    public JdbcSQLIntegrityConstraintViolationException(final String s, final String sql, final String sqlState, final int vendorCode, final Throwable cause, final String stackTrace) {
        super(s, sqlState, vendorCode);
        this.originalMessage = s;
        this.stackTrace = stackTrace;
        this.setSQL(sql);
        this.initCause(cause);
    }
    
    @Override
    public String getMessage() {
        return this.message;
    }
    
    @Override
    public String getOriginalMessage() {
        return this.originalMessage;
    }
    
    @Override
    public void printStackTrace(final PrintWriter s) {
        super.printStackTrace(s);
        DbException.printNextExceptions(this, s);
    }
    
    @Override
    public void printStackTrace(final PrintStream s) {
        super.printStackTrace(s);
        DbException.printNextExceptions(this, s);
    }
    
    @Override
    public String getSQL() {
        return this.sql;
    }
    
    @Override
    public void setSQL(final String sql) {
        this.sql = sql;
        this.message = DbException.buildMessageForException(this);
    }
    
    @Override
    public String toString() {
        if (this.stackTrace == null) {
            return super.toString();
        }
        return this.stackTrace;
    }
}
