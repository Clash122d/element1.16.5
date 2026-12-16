// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.postgresql;

import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.SqlStatementBuilder;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Schema;
import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.JdbcTemplate;
import java.sql.Connection;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupport;

public class PostgreSQLDbSupport extends DbSupport
{
    public PostgreSQLDbSupport(final Connection connection) {
        super(new JdbcTemplate(connection, 0));
    }
    
    @Override
    public String getDbName() {
        return "postgresql";
    }
    
    @Override
    public String getCurrentUserFunction() {
        return "current_user";
    }
    
    @Override
    protected String doGetCurrentSchema() throws SQLException {
        return this.jdbcTemplate.queryForString("SELECT current_schema()", new String[0]);
    }
    
    @Override
    protected void doSetCurrentSchema(final Schema schema) throws SQLException {
        if (schema == null) {
            this.jdbcTemplate.execute("SELECT set_config('search_path', '', false)", new Object[0]);
            return;
        }
        final String searchPath = this.jdbcTemplate.queryForString("SHOW search_path", new String[0]);
        if (StringUtils.hasText(searchPath)) {
            this.jdbcTemplate.execute("SET search_path = " + schema + "," + searchPath, new Object[0]);
        }
        else {
            this.jdbcTemplate.execute("SET search_path = " + schema, new Object[0]);
        }
    }
    
    @Override
    public boolean supportsDdlTransactions() {
        return true;
    }
    
    @Override
    public String getBooleanTrue() {
        return "TRUE";
    }
    
    @Override
    public String getBooleanFalse() {
        return "FALSE";
    }
    
    @Override
    public SqlStatementBuilder createSqlStatementBuilder() {
        return new PostgreSQLSqlStatementBuilder();
    }
    
    public String doQuote(final String identifier) {
        return "\"" + StringUtils.replaceAll(identifier, "\"", "\"\"") + "\"";
    }
    
    @Override
    public Schema getSchema(final String name) {
        return new PostgreSQLSchema(this.jdbcTemplate, this, name);
    }
    
    @Override
    public boolean catalogIsSchema() {
        return false;
    }
}
