// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.sql.SQLException;
import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public abstract class AbstractResultSetAccess implements ResultSetAccess
{
    private final SharedSessionContractImplementor persistenceContext;
    private final Dialect dialect;
    private ResultSetMetaData resultSetMetaData;
    
    public AbstractResultSetAccess(final SharedSessionContractImplementor persistenceContext) {
        this.persistenceContext = persistenceContext;
        this.dialect = persistenceContext.getJdbcServices().getDialect();
    }
    
    protected SharedSessionContractImplementor getPersistenceContext() {
        return this.persistenceContext;
    }
    
    protected ResultSetMetaData getMetaData() {
        if (this.resultSetMetaData == null) {
            try {
                this.resultSetMetaData = this.getResultSet().getMetaData();
            }
            catch (final SQLException e) {
                throw this.persistenceContext.getJdbcServices().getSqlExceptionHelper().convert(e, "Unable to access ResultSetMetaData");
            }
        }
        return this.resultSetMetaData;
    }
    
    @Override
    public int getColumnCount() {
        try {
            return this.getMetaData().getColumnCount();
        }
        catch (final SQLException e) {
            throw this.getFactory().getJdbcServices().getJdbcEnvironment().getSqlExceptionHelper().convert(e, "Unable to access ResultSet column count");
        }
    }
    
    @Override
    public int resolveColumnPosition(final String columnName) {
        try {
            return this.getResultSet().findColumn(StringHelper.unquote(columnName, this.dialect));
        }
        catch (final SQLException e) {
            throw this.getFactory().getJdbcServices().getJdbcEnvironment().getSqlExceptionHelper().convert(e, "Unable to find column position by name: " + columnName);
        }
    }
    
    @Override
    public String resolveColumnName(final int position) {
        try {
            return this.dialect.getColumnAliasExtractor().extractColumnAlias(this.getMetaData(), position);
        }
        catch (final SQLException e) {
            throw this.getFactory().getJdbcServices().getJdbcEnvironment().getSqlExceptionHelper().convert(e, "Unable to find column name by position");
        }
    }
}
