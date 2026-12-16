// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api.migration;

import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;

public interface MigrationInfoProvider
{
    MigrationVersion getVersion();
    
    String getDescription();
}
