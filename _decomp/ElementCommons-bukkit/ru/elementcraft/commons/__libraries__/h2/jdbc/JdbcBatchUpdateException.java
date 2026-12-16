// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.sql.BatchUpdateException;

public final class JdbcBatchUpdateException extends BatchUpdateException
{
    private static final long serialVersionUID = 1L;
    
    JdbcBatchUpdateException(final SQLException nextException, final int[] updateCounts) {
        super(nextException.getMessage(), nextException.getSQLState(), nextException.getErrorCode(), updateCounts);
        this.setNextException(nextException);
    }
    
    JdbcBatchUpdateException(final SQLException nextException, final long[] updateCounts) {
        super(nextException.getMessage(), nextException.getSQLState(), nextException.getErrorCode(), updateCounts, null);
        this.setNextException(nextException);
    }
    
    @Override
    public void printStackTrace() {
        this.printStackTrace(System.err);
    }
    
    @Override
    public void printStackTrace(final PrintWriter printWriter) {
        if (printWriter != null) {
            super.printStackTrace(printWriter);
            if (this.getNextException() != null) {
                this.getNextException().printStackTrace(printWriter);
            }
        }
    }
    
    @Override
    public void printStackTrace(final PrintStream printStream) {
        if (printStream != null) {
            super.printStackTrace(printStream);
            if (this.getNextException() != null) {
                this.getNextException().printStackTrace(printStream);
            }
        }
    }
}
