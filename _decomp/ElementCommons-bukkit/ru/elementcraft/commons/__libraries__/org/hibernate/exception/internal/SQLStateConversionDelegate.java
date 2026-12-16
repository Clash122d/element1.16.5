// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PessimisticLockException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockAcquisitionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.DataException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.JDBCConnectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.ConstraintViolationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.SQLGrammarException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.JdbcExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ConversionContext;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.AbstractSQLExceptionConversionDelegate;

public class SQLStateConversionDelegate extends AbstractSQLExceptionConversionDelegate
{
    private static final Set<String> SQL_GRAMMAR_CATEGORIES;
    private static final Set<String> DATA_CATEGORIES;
    private static final Set<String> INTEGRITY_VIOLATION_CATEGORIES;
    private static final Set<String> CONNECTION_CATEGORIES;
    
    private static Set<String> buildGrammarCategories() {
        return Set.of("07", "20", "2A", "37", "42", "65", "S0");
    }
    
    private static Set<String> buildDataCategories() {
        return Set.of("21", "22");
    }
    
    private static Set<String> buildContraintCategories() {
        return Set.of("23", "27", "44");
    }
    
    private static Set<String> buildConnectionCategories() {
        return Set.of("08");
    }
    
    public SQLStateConversionDelegate(final ConversionContext conversionContext) {
        super(conversionContext);
    }
    
    @Override
    public JDBCException convert(final SQLException sqlException, final String message, final String sql) {
        final String sqlState = JdbcExceptionHelper.extractSqlState(sqlException);
        final int errorCode = JdbcExceptionHelper.extractErrorCode(sqlException);
        if (sqlState != null) {
            final String sqlStateClassCode = JdbcExceptionHelper.determineSqlStateClassCode(sqlState);
            if (sqlStateClassCode != null) {
                if (SQLStateConversionDelegate.SQL_GRAMMAR_CATEGORIES.contains(sqlStateClassCode)) {
                    return new SQLGrammarException(message, sqlException, sql);
                }
                if (SQLStateConversionDelegate.INTEGRITY_VIOLATION_CATEGORIES.contains(sqlStateClassCode)) {
                    final String constraintName = this.getConversionContext().getViolatedConstraintNameExtractor().extractConstraintName(sqlException);
                    return new ConstraintViolationException(message, sqlException, sql, constraintName);
                }
                if (SQLStateConversionDelegate.CONNECTION_CATEGORIES.contains(sqlStateClassCode)) {
                    return new JDBCConnectionException(message, sqlException, sql);
                }
                if (SQLStateConversionDelegate.DATA_CATEGORIES.contains(sqlStateClassCode)) {
                    return new DataException(message, sqlException, sql);
                }
            }
            if ("40001".equals(sqlState)) {
                return new LockAcquisitionException(message, sqlException, sql);
            }
            if ("40XL1".equals(sqlState) || "40XL2".equals(sqlState)) {
                return new PessimisticLockException(message, sqlException, sql);
            }
            if ("70100".equals(sqlState) || ("72000".equals(sqlState) && errorCode == 1013)) {
                return new QueryTimeoutException(message, sqlException, sql);
            }
        }
        return null;
    }
    
    static {
        SQL_GRAMMAR_CATEGORIES = buildGrammarCategories();
        DATA_CATEGORIES = buildDataCategories();
        INTEGRITY_VIOLATION_CATEGORIES = buildContraintCategories();
        CONNECTION_CATEGORIES = buildConnectionCategories();
    }
}
