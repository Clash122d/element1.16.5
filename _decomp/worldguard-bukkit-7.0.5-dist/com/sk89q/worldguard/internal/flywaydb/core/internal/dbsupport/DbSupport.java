// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport;

import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;

public abstract class DbSupport
{
    protected final JdbcTemplate jdbcTemplate;
    
    public DbSupport(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    public JdbcTemplate getJdbcTemplate() {
        return this.jdbcTemplate;
    }
    
    public abstract Schema getSchema(final String p0);
    
    public abstract SqlStatementBuilder createSqlStatementBuilder();
    
    public abstract String getDbName();
    
    public Schema getCurrentSchema() {
        try {
            final String schemaName = this.doGetCurrentSchema();
            if (schemaName == null) {
                return null;
            }
            return this.getSchema(schemaName);
        }
        catch (final SQLException e) {
            throw new FlywayException("Unable to retrieve the current schema for the connection", e);
        }
    }
    
    protected abstract String doGetCurrentSchema() throws SQLException;
    
    public void setCurrentSchema(final Schema schema) {
        try {
            this.doSetCurrentSchema(schema);
        }
        catch (final SQLException e) {
            throw new FlywayException("Error setting current schema to " + schema, e);
        }
    }
    
    protected abstract void doSetCurrentSchema(final Schema p0) throws SQLException;
    
    public abstract String getCurrentUserFunction();
    
    public abstract boolean supportsDdlTransactions();
    
    public abstract String getBooleanTrue();
    
    public abstract String getBooleanFalse();
    
    public String quote(final String... identifiers) {
        String result = "";
        boolean first = true;
        for (final String identifier : identifiers) {
            if (!first) {
                result += ".";
            }
            first = false;
            result += this.doQuote(identifier);
        }
        return result;
    }
    
    protected abstract String doQuote(final String p0);
    
    public abstract boolean catalogIsSchema();
}
