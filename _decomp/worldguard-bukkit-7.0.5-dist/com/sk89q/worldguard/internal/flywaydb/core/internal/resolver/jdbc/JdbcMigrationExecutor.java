// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.jdbc;

import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import java.sql.Connection;
import com.sk89q.worldguard.internal.flywaydb.core.api.migration.jdbc.JdbcMigration;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationExecutor;

public class JdbcMigrationExecutor implements MigrationExecutor
{
    private final JdbcMigration jdbcMigration;
    
    public JdbcMigrationExecutor(final JdbcMigration jdbcMigration) {
        this.jdbcMigration = jdbcMigration;
    }
    
    @Override
    public void execute(final Connection connection) {
        try {
            this.jdbcMigration.migrate(connection);
        }
        catch (final Exception e) {
            throw new FlywayException("Migration failed !", e);
        }
    }
    
    @Override
    public boolean executeInTransaction() {
        return true;
    }
}
