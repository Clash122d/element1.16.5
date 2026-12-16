// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.command;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.TimeFormat;
import com.sk89q.worldguard.internal.flywaydb.core.internal.info.MigrationInfoServiceImpl;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.Pair;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StopWatch;
import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.TransactionCallback;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.TransactionTemplate;
import com.sk89q.worldguard.internal.flywaydb.core.api.callback.FlywayCallback;
import java.sql.Connection;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.MetaDataTable;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class DbValidate
{
    private static final Log LOG;
    private final MigrationVersion target;
    private final MetaDataTable metaDataTable;
    private final MigrationResolver migrationResolver;
    private final Connection connectionMetaDataTable;
    private final Connection connectionUserObjects;
    private final boolean outOfOrder;
    private final boolean pending;
    private final FlywayCallback[] callbacks;
    
    public DbValidate(final Connection connectionMetaDataTable, final Connection connectionUserObjects, final MetaDataTable metaDataTable, final MigrationResolver migrationResolver, final MigrationVersion target, final boolean outOfOrder, final boolean pending, final FlywayCallback[] callbacks) {
        this.connectionMetaDataTable = connectionMetaDataTable;
        this.connectionUserObjects = connectionUserObjects;
        this.metaDataTable = metaDataTable;
        this.migrationResolver = migrationResolver;
        this.target = target;
        this.outOfOrder = outOfOrder;
        this.pending = pending;
        this.callbacks = callbacks;
    }
    
    public String validate() {
        for (final FlywayCallback callback : this.callbacks) {
            new TransactionTemplate(this.connectionUserObjects).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                @Override
                public Object doInTransaction() throws SQLException {
                    callback.beforeValidate(DbValidate.this.connectionUserObjects);
                    return null;
                }
            });
        }
        DbValidate.LOG.debug("Validating migrations ...");
        final StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        final Pair<Integer, String> result = new TransactionTemplate(this.connectionMetaDataTable).execute((TransactionCallback<Pair<Integer, String>>)new TransactionCallback<Pair<Integer, String>>() {
            @Override
            public Pair<Integer, String> doInTransaction() {
                final MigrationInfoServiceImpl migrationInfoService = new MigrationInfoServiceImpl(DbValidate.this.migrationResolver, DbValidate.this.metaDataTable, DbValidate.this.target, DbValidate.this.outOfOrder, DbValidate.this.pending);
                migrationInfoService.refresh();
                final int count = migrationInfoService.all().length;
                final String validationError = migrationInfoService.validate();
                return Pair.of(count, validationError);
            }
        });
        stopWatch.stop();
        final int count = result.getLeft();
        if (count == 1) {
            DbValidate.LOG.info(String.format("Validated 1 migration (execution time %s)", TimeFormat.format(stopWatch.getTotalTimeMillis())));
        }
        else {
            DbValidate.LOG.info(String.format("Validated %d migrations (execution time %s)", count, TimeFormat.format(stopWatch.getTotalTimeMillis())));
        }
        for (final FlywayCallback callback2 : this.callbacks) {
            new TransactionTemplate(this.connectionUserObjects).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                @Override
                public Object doInTransaction() throws SQLException {
                    callback2.afterValidate(DbValidate.this.connectionUserObjects);
                    return null;
                }
            });
        }
        return result.getRight();
    }
    
    static {
        LOG = LogFactory.getLog(DbValidate.class);
    }
}
