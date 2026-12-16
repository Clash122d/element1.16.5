// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.GenericJDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConverter;

public class StandardSQLExceptionConverter implements SQLExceptionConverter
{
    private final List<SQLExceptionConversionDelegate> delegates;
    
    public StandardSQLExceptionConverter(final SQLExceptionConversionDelegate... delegates) {
        this.delegates = Arrays.asList(delegates);
    }
    
    @Deprecated(since = "6.0")
    public StandardSQLExceptionConverter() {
        this.delegates = new ArrayList<SQLExceptionConversionDelegate>();
    }
    
    @Deprecated(since = "6.0")
    public void addDelegate(final SQLExceptionConversionDelegate delegate) {
        if (delegate != null) {
            this.delegates.add(delegate);
        }
    }
    
    @Override
    public JDBCException convert(final SQLException sqlException, final String message, final String sql) {
        for (final SQLExceptionConversionDelegate delegate : this.delegates) {
            final JDBCException jdbcException = delegate.convert(sqlException, message, sql);
            if (jdbcException != null) {
                return jdbcException;
            }
        }
        return new GenericJDBCException(message, sqlException, sql);
    }
}
