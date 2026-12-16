// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.jdbc;

import java.util.Collection;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Pair;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationType;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.MigrationInfoHelper;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import com.sk89q.worldguard.internal.flywaydb.core.api.migration.MigrationInfoProvider;
import com.sk89q.worldguard.internal.flywaydb.core.api.migration.MigrationChecksumProvider;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.ResolvedMigrationImpl;
import java.util.Comparator;
import java.util.Collections;
import com.sk89q.worldguard.internal.flywaydb.core.internal.resolver.ResolvedMigrationComparator;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationExecutor;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.ClassUtils;
import com.sk89q.worldguard.internal.flywaydb.core.api.migration.jdbc.JdbcMigration;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.Scanner;
import java.util.ArrayList;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.ResolvedMigration;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Location;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationResolver;

public class JdbcMigrationResolver implements MigrationResolver
{
    private final Location location;
    private ClassLoader classLoader;
    
    public JdbcMigrationResolver(final ClassLoader classLoader, final Location location) {
        this.location = location;
        this.classLoader = classLoader;
    }
    
    @Override
    public List<ResolvedMigration> resolveMigrations() {
        final List<ResolvedMigration> migrations = new ArrayList<ResolvedMigration>();
        if (!this.location.isClassPath()) {
            return migrations;
        }
        try {
            final Class[] arr$;
            final Class<?>[] classes = arr$ = new Scanner(this.classLoader).scanForClasses(this.location, JdbcMigration.class);
            for (final Class<?> clazz : arr$) {
                final JdbcMigration jdbcMigration = ClassUtils.instantiate(clazz.getName(), this.classLoader);
                final ResolvedMigrationImpl migrationInfo = this.extractMigrationInfo(jdbcMigration);
                migrationInfo.setPhysicalLocation(ClassUtils.getLocationOnDisk(clazz));
                migrationInfo.setExecutor(new JdbcMigrationExecutor(jdbcMigration));
                migrations.add(migrationInfo);
            }
        }
        catch (final Exception e) {
            throw new FlywayException("Unable to resolve Jdbc Java migrations in location: " + this.location, e);
        }
        Collections.sort(migrations, new ResolvedMigrationComparator());
        return migrations;
    }
    
    ResolvedMigrationImpl extractMigrationInfo(final JdbcMigration jdbcMigration) {
        Integer checksum = null;
        if (jdbcMigration instanceof MigrationChecksumProvider) {
            final MigrationChecksumProvider checksumProvider = (MigrationChecksumProvider)jdbcMigration;
            checksum = checksumProvider.getChecksum();
        }
        MigrationVersion version;
        String description;
        if (jdbcMigration instanceof MigrationInfoProvider) {
            final MigrationInfoProvider infoProvider = (MigrationInfoProvider)jdbcMigration;
            version = infoProvider.getVersion();
            description = infoProvider.getDescription();
            if (!StringUtils.hasText(description)) {
                throw new FlywayException("Missing description for migration " + version);
            }
        }
        else {
            final Pair<MigrationVersion, String> info = MigrationInfoHelper.extractVersionAndDescription(ClassUtils.getShortName(jdbcMigration.getClass()), "V", "__", "");
            version = info.getLeft();
            description = info.getRight();
        }
        final String script = jdbcMigration.getClass().getName();
        final ResolvedMigrationImpl resolvedMigration = new ResolvedMigrationImpl();
        resolvedMigration.setVersion(version);
        resolvedMigration.setDescription(description);
        resolvedMigration.setScript(script);
        resolvedMigration.setChecksum(checksum);
        resolvedMigration.setType(MigrationType.JDBC);
        return resolvedMigration;
    }
}
