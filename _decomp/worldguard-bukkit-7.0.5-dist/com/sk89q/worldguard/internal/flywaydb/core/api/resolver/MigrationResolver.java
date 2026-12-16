// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api.resolver;

import java.util.Collection;

public interface MigrationResolver
{
    Collection<ResolvedMigration> resolveMigrations();
}
