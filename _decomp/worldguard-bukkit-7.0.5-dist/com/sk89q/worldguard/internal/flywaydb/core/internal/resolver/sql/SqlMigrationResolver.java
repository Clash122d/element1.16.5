// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.sql;

import java.util.Collection;
import java.util.zip.CRC32;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Pair;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationType;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.MigrationInfoHelper;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.ResolvedMigrationImpl;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.Resource;
import java.util.Comparator;
import java.util.Collections;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.ResolvedMigrationComparator;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationExecutor;
import java.util.ArrayList;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.ResolvedMigration;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.PlaceholderReplacer;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Location;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.Scanner;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupport;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationResolver;

public class SqlMigrationResolver implements MigrationResolver
{
    private final DbSupport dbSupport;
    private final Scanner scanner;
    private final Location location;
    private final PlaceholderReplacer placeholderReplacer;
    private final String encoding;
    private final String sqlMigrationPrefix;
    private final String sqlMigrationSeparator;
    private final String sqlMigrationSuffix;
    
    public SqlMigrationResolver(final DbSupport dbSupport, final ClassLoader classLoader, final Location location, final PlaceholderReplacer placeholderReplacer, final String encoding, final String sqlMigrationPrefix, final String sqlMigrationSeparator, final String sqlMigrationSuffix) {
        this.dbSupport = dbSupport;
        this.scanner = new Scanner(classLoader);
        this.location = location;
        this.placeholderReplacer = placeholderReplacer;
        this.encoding = encoding;
        this.sqlMigrationPrefix = sqlMigrationPrefix;
        this.sqlMigrationSeparator = sqlMigrationSeparator;
        this.sqlMigrationSuffix = sqlMigrationSuffix;
    }
    
    @Override
    public List<ResolvedMigration> resolveMigrations() {
        final List<ResolvedMigration> migrations = new ArrayList<ResolvedMigration>();
        try {
            final Resource[] arr$;
            final Resource[] resources = arr$ = this.scanner.scanForResources(this.location, this.sqlMigrationPrefix, this.sqlMigrationSuffix);
            for (final Resource resource : arr$) {
                final ResolvedMigrationImpl resolvedMigration = this.extractMigrationInfo(resource);
                resolvedMigration.setPhysicalLocation(resource.getLocationOnDisk());
                resolvedMigration.setExecutor(new SqlMigrationExecutor(this.dbSupport, resource, this.placeholderReplacer, this.encoding));
                migrations.add(resolvedMigration);
            }
        }
        catch (final Exception e) {
            throw new FlywayException("Unable to scan for SQL migrations in location: " + this.location, e);
        }
        Collections.sort(migrations, new ResolvedMigrationComparator());
        return migrations;
    }
    
    private ResolvedMigrationImpl extractMigrationInfo(final Resource resource) {
        final ResolvedMigrationImpl migration = new ResolvedMigrationImpl();
        final Pair<MigrationVersion, String> info = MigrationInfoHelper.extractVersionAndDescription(resource.getFilename(), this.sqlMigrationPrefix, this.sqlMigrationSeparator, this.sqlMigrationSuffix);
        migration.setVersion(info.getLeft());
        migration.setDescription(info.getRight());
        migration.setScript(this.extractScriptName(resource));
        migration.setChecksum(calculateChecksum(resource.loadAsBytes()));
        migration.setType(MigrationType.SQL);
        return migration;
    }
    
    String extractScriptName(final Resource resource) {
        if (this.location.getPath().isEmpty()) {
            return resource.getLocation();
        }
        return resource.getLocation().substring(this.location.getPath().length() + 1);
    }
    
    private static int calculateChecksum(final byte[] bytes) {
        final CRC32 crc32 = new CRC32();
        crc32.update(bytes);
        return (int)crc32.getValue();
    }
}
