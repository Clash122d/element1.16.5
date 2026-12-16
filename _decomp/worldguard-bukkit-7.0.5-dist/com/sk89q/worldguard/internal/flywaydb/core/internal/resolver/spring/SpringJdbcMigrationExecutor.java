// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.spring;

import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import java.sql.Connection;
import com.sk89q.worldguard.internal.flywaydb.core.api.migration.spring.SpringJdbcMigration;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationExecutor;

public class SpringJdbcMigrationExecutor implements MigrationExecutor
{
    private final SpringJdbcMigration springJdbcMigration;
    
    public SpringJdbcMigrationExecutor(final SpringJdbcMigration springJdbcMigration) {
        this.springJdbcMigration = springJdbcMigration;
    }
    
    @Override
    public void execute(final Connection connection) {
        try {
            this.springJdbcMigration.migrate(new JdbcTemplate((DataSource)new SingleConnectionDataSource(connection, true)));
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
