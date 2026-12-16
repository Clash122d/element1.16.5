// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api.migration.jdbc;

import java.sql.Connection;

public interface JdbcMigration
{
    void migrate(final Connection p0) throws Exception;
}
