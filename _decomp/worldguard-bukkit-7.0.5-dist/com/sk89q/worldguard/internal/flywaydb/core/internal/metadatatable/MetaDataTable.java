// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable;

import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Schema;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import java.util.List;

public interface MetaDataTable
{
    void lock();
    
    void addAppliedMigration(final AppliedMigration p0);
    
    boolean hasAppliedMigrations();
    
    List<AppliedMigration> allAppliedMigrations();
    
    void addInitMarker(final MigrationVersion p0, final String p1);
    
    boolean hasInitMarker();
    
    AppliedMigration getInitMarker();
    
    void removeFailedMigrations();
    
    void addSchemasMarker(final Schema[] p0);
    
    boolean hasSchemasMarker();
    
    void updateChecksum(final MigrationVersion p0, final Integer p1);
}
