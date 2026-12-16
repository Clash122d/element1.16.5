// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api;

import java.util.Date;

public interface MigrationInfo extends Comparable<MigrationInfo>
{
    MigrationType getType();
    
    Integer getChecksum();
    
    MigrationVersion getVersion();
    
    String getDescription();
    
    String getScript();
    
    MigrationState getState();
    
    Date getInstalledOn();
    
    Integer getExecutionTime();
}
