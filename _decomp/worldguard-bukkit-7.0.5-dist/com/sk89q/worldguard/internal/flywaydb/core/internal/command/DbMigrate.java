// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.command;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.AppliedMigration;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationExecutor;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.TimeFormat;
import com.sk89q.worldguard.internal.flywaydb.core.internal.info.MigrationInfoImpl;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationInfo;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationState;
import com.sk89q.worldguard.internal.flywaydb.core.internal.info.MigrationInfoServiceImpl;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StopWatch;
import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.TransactionCallback;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.TransactionTemplate;
import com.sk89q.worldguard.internal.flywaydb.core.api.callback.FlywayCallback;
import java.sql.Connection;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Schema;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.MetaDataTable;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.DbSupport;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class DbMigrate
{
    private static final Log LOG;
    private final MigrationVersion target;
    private final DbSupport dbSupport;
    private final MetaDataTable metaDataTable;
    private final Schema schema;
    private final MigrationResolver migrationResolver;
    private final Connection connectionMetaDataTable;
    private final Connection connectionUserObjects;
    private final boolean ignoreFailedFutureMigration;
    private final boolean outOfOrder;
    private final FlywayCallback[] callbacks;
    
    public DbMigrate(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final DbSupport dbSupport, final MetaDataTable metaDataTable, final Schema schema, final MigrationResolver migrationResolver, final MigrationVersion target, final boolean ignoreFailedFutureMigration, final boolean outOfOrder, final FlywayCallback[] callbacks) {
        this.connectionMetaDataTable = connectionMetaDataTable;
        this.connectionUserObjects = connectionUserObjects;
        this.dbSupport = dbSupport;
        this.metaDataTable = metaDataTable;
        this.schema = schema;
        this.migrationResolver = migrationResolver;
        this.target = target;
        this.ignoreFailedFutureMigration = ignoreFailedFutureMigration;
        this.outOfOrder = outOfOrder;
        this.callbacks = callbacks;
    }
    
    public int migrate() throws FlywayException {
        for (final FlywayCallback callback : this.callbacks) {
            new TransactionTemplate(this.connectionUserObjects).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                @Override
                public Object doInTransaction() throws SQLException {
                    callback.beforeMigrate(DbMigrate.this.connectionUserObjects);
                    return null;
                }
            });
        }
        final StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        int migrationSuccessCount = 0;
        while (true) {
            final boolean firstRun = migrationSuccessCount == 0;
            final MigrationVersion result = new TransactionTemplate(this.connectionMetaDataTable, false).execute((TransactionCallback<MigrationVersion>)new TransactionCallback<MigrationVersion>() {
                @Override
                public MigrationVersion doInTransaction() {
                    DbMigrate.this.metaDataTable.lock();
                    final MigrationInfoServiceImpl infoService = new MigrationInfoServiceImpl(DbMigrate.this.migrationResolver, DbMigrate.this.metaDataTable, DbMigrate.this.target, DbMigrate.this.outOfOrder, true);
                    infoService.refresh();
                    MigrationVersion currentSchemaVersion = MigrationVersion.EMPTY;
                    if (infoService.current() != null) {
                        currentSchemaVersion = infoService.current().getVersion();
                    }
                    if (firstRun) {
                        DbMigrate.LOG.info("Current version of schema " + DbMigrate.this.schema + ": " + currentSchemaVersion);
                        if (DbMigrate.this.outOfOrder) {
                            DbMigrate.LOG.warn("outOfOrder mode is active. Migration of schema " + DbMigrate.this.schema + " may not be reproducible.");
                        }
                    }
                    final MigrationInfo[] future = infoService.future();
                    if (future.length > 0) {
                        final MigrationInfo[] resolved = infoService.resolved();
                        if (resolved.length == 0) {
                            DbMigrate.LOG.warn("Schema " + DbMigrate.this.schema + " has version " + currentSchemaVersion + ", but no migration could be resolved in the configured locations !");
                        }
                        else {
                            DbMigrate.LOG.warn("Schema " + DbMigrate.this.schema + " has a version (" + currentSchemaVersion + ") that is newer than the latest available migration (" + resolved[resolved.length - 1].getVersion() + ") !");
                        }
                    }
                    final MigrationInfo[] failed = infoService.failed();
                    if (failed.length > 0) {
                        if (failed.length != 1 || failed[0].getState() != MigrationState.FUTURE_FAILED || !DbMigrate.this.ignoreFailedFutureMigration) {
                            throw new FlywayException("Schema " + DbMigrate.this.schema + " contains a failed migration to version " + failed[0].getVersion() + " !");
                        }
                        DbMigrate.LOG.warn("Schema " + DbMigrate.this.schema + " contains a failed future migration to version " + failed[0].getVersion() + " !");
                    }
                    final MigrationInfoImpl[] pendingMigrations = infoService.pending();
                    if (pendingMigrations.length == 0) {
                        return null;
                    }
                    final boolean isOutOfOrder = pendingMigrations[0].getVersion().compareTo(currentSchemaVersion) < 0;
                    return DbMigrate.this.applyMigration(pendingMigrations[0], isOutOfOrder);
                }
            });
            if (result == null) {
                break;
            }
            ++migrationSuccessCount;
        }
        stopWatch.stop();
        this.logSummary(migrationSuccessCount, stopWatch.getTotalTimeMillis());
        for (final FlywayCallback callback2 : this.callbacks) {
            new TransactionTemplate(this.connectionUserObjects).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                @Override
                public Object doInTransaction() throws SQLException {
                    callback2.afterMigrate(DbMigrate.this.connectionUserObjects);
                    return null;
                }
            });
        }
        return migrationSuccessCount;
    }
    
    private void logSummary(final int migrationSuccessCount, final long executionTime) {
        if (migrationSuccessCount == 0) {
            DbMigrate.LOG.info("Schema " + this.schema + " is up to date. No migration necessary.");
            return;
        }
        if (migrationSuccessCount == 1) {
            DbMigrate.LOG.info("Successfully applied 1 migration to schema " + this.schema + " (execution time " + TimeFormat.format(executionTime) + ").");
        }
        else {
            DbMigrate.LOG.info("\u0423\u0441\u043f\u0435\u0448\u043d\u043e \u043f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u043e " + migrationSuccessCount + " migrations to schema " + this.schema + " (execution time " + TimeFormat.format(executionTime) + ").");
        }
    }
    
    private MigrationVersion applyMigration(final MigrationInfoImpl migration, final boolean isOutOfOrder) {
        final MigrationVersion version = migration.getVersion();
        if (isOutOfOrder) {
            DbMigrate.LOG.info("Migrating schema " + this.schema + " to version " + version + " (out of order)");
        }
        else {
            DbMigrate.LOG.info("Migrating schema " + this.schema + " to version " + version);
        }
        final StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        try {
            for (final FlywayCallback callback : this.callbacks) {
                new TransactionTemplate(this.connectionUserObjects).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                    @Override
                    public Object doInTransaction() throws SQLException {
                        callback.beforeEachMigrate(DbMigrate.this.connectionUserObjects, migration);
                        return null;
                    }
                });
            }
            final MigrationExecutor migrationExecutor = migration.getResolvedMigration().getExecutor();
            if (migrationExecutor.executeInTransaction()) {
                new TransactionTemplate(this.connectionUserObjects).execute((TransactionCallback<Object>)new TransactionCallback<Void>() {
                    @Override
                    public Void doInTransaction() throws SQLException {
                        migrationExecutor.execute(DbMigrate.this.connectionUserObjects);
                        return null;
                    }
                });
            }
            else {
                try {
                    migrationExecutor.execute(this.connectionUserObjects);
                }
                catch (final SQLException e) {
                    throw new FlywayException("Unable to apply migration", e);
                }
            }
            DbMigrate.LOG.debug("Successfully completed and committed migration of schema " + this.schema + " to version " + version);
            for (final FlywayCallback callback2 : this.callbacks) {
                new TransactionTemplate(this.connectionUserObjects).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                    @Override
                    public Object doInTransaction() throws SQLException {
                        callback2.afterEachMigrate(DbMigrate.this.connectionUserObjects, migration);
                        return null;
                    }
                });
            }
        }
        catch (final FlywayException e2) {
            final String failedMsg = "Migration of schema " + this.schema + " to version " + version + " failed!";
            if (this.dbSupport.supportsDdlTransactions()) {
                DbMigrate.LOG.error(failedMsg + " Changes successfully rolled back.");
            }
            else {
                DbMigrate.LOG.error(failedMsg + " Please restore backups and roll back database and code!");
                stopWatch.stop();
                final int executionTime = (int)stopWatch.getTotalTimeMillis();
                final AppliedMigration appliedMigration = new AppliedMigration(version, migration.getDescription(), migration.getType(), migration.getScript(), migration.getChecksum(), executionTime, false);
                this.metaDataTable.addAppliedMigration(appliedMigration);
            }
            throw e2;
        }
        stopWatch.stop();
        final int executionTime2 = (int)stopWatch.getTotalTimeMillis();
        final AppliedMigration appliedMigration2 = new AppliedMigration(version, migration.getDescription(), migration.getType(), migration.getScript(), migration.getChecksum(), executionTime2, true);
        this.metaDataTable.addAppliedMigration(appliedMigration2);
        return version;
    }
    
    static {
        LOG = LogFactory.getLog(DbMigrate.class);
    }
}
