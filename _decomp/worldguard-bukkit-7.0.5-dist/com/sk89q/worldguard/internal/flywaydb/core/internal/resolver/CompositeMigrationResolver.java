// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.resolver;

import java.util.Set;
import java.util.HashSet;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import java.util.Comparator;
import java.util.Collections;
import java.util.Iterator;
import java.util.Arrays;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.spring.SpringJdbcMigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.FeatureDetector;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.jdbc.JdbcMigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.sql.SqlMigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Location;
import java.util.ArrayList;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.PlaceholderReplacer;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Locations;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupport;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.ResolvedMigration;
import java.util.List;
import java.util.Collection;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationResolver;

public class CompositeMigrationResolver implements MigrationResolver
{
    private Collection<MigrationResolver> migrationResolvers;
    private List<ResolvedMigration> availableMigrations;
    
    public CompositeMigrationResolver(final DbSupport dbSupport, final ClassLoader classLoader, final Locations locations, final String encoding, final String sqlMigrationPrefix, final String sqlMigrationSeparator, final String sqlMigrationSuffix, final PlaceholderReplacer placeholderReplacer, final MigrationResolver... customMigrationResolvers) {
        this.migrationResolvers = new ArrayList<MigrationResolver>();
        for (final Location location : locations.getLocations()) {
            this.migrationResolvers.add(new SqlMigrationResolver(dbSupport, classLoader, location, placeholderReplacer, encoding, sqlMigrationPrefix, sqlMigrationSeparator, sqlMigrationSuffix));
            this.migrationResolvers.add(new JdbcMigrationResolver(classLoader, location));
            if (new FeatureDetector(classLoader).isSpringJdbcAvailable()) {
                this.migrationResolvers.add(new SpringJdbcMigrationResolver(classLoader, location));
            }
        }
        this.migrationResolvers.addAll(Arrays.asList(customMigrationResolvers));
    }
    
    @Override
    public List<ResolvedMigration> resolveMigrations() {
        if (this.availableMigrations == null) {
            this.availableMigrations = this.doFindAvailableMigrations();
        }
        return this.availableMigrations;
    }
    
    private List<ResolvedMigration> doFindAvailableMigrations() throws FlywayException {
        final List<ResolvedMigration> migrations = new ArrayList<ResolvedMigration>(collectMigrations(this.migrationResolvers));
        Collections.sort(migrations, new ResolvedMigrationComparator());
        checkForIncompatibilities(migrations);
        return migrations;
    }
    
    static Collection<ResolvedMigration> collectMigrations(final Collection<MigrationResolver> migrationResolvers) {
        final Set<ResolvedMigration> migrations = new HashSet<ResolvedMigration>();
        for (final MigrationResolver migrationResolver : migrationResolvers) {
            migrations.addAll(migrationResolver.resolveMigrations());
        }
        return migrations;
    }
    
    static void checkForIncompatibilities(final List<ResolvedMigration> migrations) {
        for (int i = 0; i < migrations.size() - 1; ++i) {
            final ResolvedMigration current = migrations.get(i);
            final ResolvedMigration next = migrations.get(i + 1);
            if (current.getVersion().compareTo(next.getVersion()) == 0) {
                throw new FlywayException(String.format("Found more than one migration with version '%s' (Offenders: %s '%s' and %s '%s')", current.getVersion(), current.getType(), current.getPhysicalLocation(), next.getType(), next.getPhysicalLocation()));
            }
        }
    }
}
