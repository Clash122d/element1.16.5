// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.sql;

import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.JdbcTemplate;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.SqlScript;
import java.sql.Connection;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.Resource;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.PlaceholderReplacer;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupport;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationExecutor;

public class SqlMigrationExecutor implements MigrationExecutor
{
    private final DbSupport dbSupport;
    private final PlaceholderReplacer placeholderReplacer;
    private final Resource sqlScriptResource;
    private final String encoding;
    
    public SqlMigrationExecutor(final DbSupport dbSupport, final Resource sqlScriptResource, final PlaceholderReplacer placeholderReplacer, final String encoding) {
        this.dbSupport = dbSupport;
        this.sqlScriptResource = sqlScriptResource;
        this.encoding = encoding;
        this.placeholderReplacer = placeholderReplacer;
    }
    
    @Override
    public void execute(final Connection connection) {
        final String sqlScriptSource = this.sqlScriptResource.loadAsString(this.encoding);
        final String sqlScriptSourceNoPlaceholders = this.placeholderReplacer.replacePlaceholders(sqlScriptSource);
        final SqlScript sqlScript = new SqlScript(sqlScriptSourceNoPlaceholders, this.dbSupport);
        sqlScript.execute(new JdbcTemplate(connection, 0));
    }
    
    @Override
    public boolean executeInTransaction() {
        return true;
    }
}
