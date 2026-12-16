// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api.resolver;

import java.sql.SQLException;
import java.sql.Connection;

public interface MigrationExecutor
{
    void execute(final Connection p0) throws SQLException;
    
    boolean executeInTransaction();
}
