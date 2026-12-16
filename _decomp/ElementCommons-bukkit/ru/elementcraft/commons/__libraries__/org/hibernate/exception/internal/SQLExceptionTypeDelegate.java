// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import java.sql.SQLTransactionRollbackException;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import java.sql.SQLTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.SQLGrammarException;
import java.sql.SQLSyntaxErrorException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import java.sql.SQLIntegrityConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.DataException;
import java.sql.SQLDataException;
import java.sql.DataTruncation;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.JDBCConnectionException;
import java.sql.SQLTransientConnectionException;
import java.sql.SQLNonTransientConnectionException;
import java.sql.SQLInvalidAuthorizationSpecException;
import java.sql.SQLClientInfoException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ConversionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.AbstractSQLExceptionConversionDelegate;

public class SQLExceptionTypeDelegate extends AbstractSQLExceptionConversionDelegate
{
    public SQLExceptionTypeDelegate(final ConversionContext conversionContext) {
        super(conversionContext);
    }
    
    @Override
    public JDBCException convert(final SQLException sqlException, final String message, final String sql) {
        if (sqlException instanceof SQLClientInfoException || sqlException instanceof SQLInvalidAuthorizationSpecException || sqlException instanceof SQLNonTransientConnectionException || sqlException instanceof SQLTransientConnectionException) {
            return new JDBCConnectionException(message, sqlException, sql);
        }
        if (sqlException instanceof DataTruncation || sqlException instanceof SQLDataException) {
            return new DataException(message, sqlException, sql);
        }
        if (sqlException instanceof SQLIntegrityConstraintViolationException) {
            return new ConstraintViolationException(message, sqlException, sql, this.getConversionContext().getViolatedConstraintNameExtractor().extractConstraintName(sqlException));
        }
        if (sqlException instanceof SQLSyntaxErrorException) {
            return new SQLGrammarException(message, sqlException, sql);
        }
        if (sqlException instanceof SQLTimeoutException) {
            return new QueryTimeoutException(message, sqlException, sql);
        }
        if (sqlException instanceof SQLTransactionRollbackException) {
            return new LockAcquisitionException(message, sqlException, sql);
        }
        return null;
    }
}
