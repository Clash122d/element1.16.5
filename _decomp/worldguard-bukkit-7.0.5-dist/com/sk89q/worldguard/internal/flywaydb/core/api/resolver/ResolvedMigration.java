// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api.resolver;

import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationType;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;

public interface ResolvedMigration
{
    MigrationVersion getVersion();
    
    String getDescription();
    
    String getScript();
    
    Integer getChecksum();
    
    MigrationType getType();
    
    String getPhysicalLocation();
    
    MigrationExecutor getExecutor();
}
