// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.command;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.TimeFormat;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StopWatch;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import java.sql.SQLException;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.TransactionCallback;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.jdbc.TransactionTemplate;
import com.sk89q.worldguard.internal.flywaydb.core.api.callback.FlywayCallback;
import com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport.Schema;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.MetaDataTable;
import java.sql.Connection;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class DbClean
{
    private static final Log LOG;
    private final Connection connection;
    private final MetaDataTable metaDataTable;
    private final Schema[] schemas;
    private final FlywayCallback[] callbacks;
    
    public DbClean(final Connection connection, final MetaDataTable metaDataTable, final Schema[] schemas, final FlywayCallback[] callbacks) {
        this.connection = connection;
        this.metaDataTable = metaDataTable;
        this.schemas = schemas;
        this.callbacks = callbacks;
    }
    
    public void clean() throws FlywayException {
        for (final FlywayCallback callback : this.callbacks) {
            new TransactionTemplate(this.connection).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                @Override
                public Object doInTransaction() throws SQLException {
                    callback.beforeClean(DbClean.this.connection);
                    return null;
                }
            });
        }
        boolean dropSchemas = false;
        try {
            dropSchemas = this.metaDataTable.hasSchemasMarker();
        }
        catch (final Exception e) {
            DbClean.LOG.error("Error while checking whether the schemas should be dropped", e);
        }
        for (final Schema schema : this.schemas) {
            if (dropSchemas) {
                this.dropSchema(schema);
            }
            else {
                this.cleanSchema(schema);
            }
        }
        for (final FlywayCallback callback2 : this.callbacks) {
            new TransactionTemplate(this.connection).execute((TransactionCallback<Object>)new TransactionCallback<Object>() {
                @Override
                public Object doInTransaction() throws SQLException {
                    callback2.afterClean(DbClean.this.connection);
                    return null;
                }
            });
        }
    }
    
    private void dropSchema(final Schema schema) {
        DbClean.LOG.debug("Dropping schema " + schema + " ...");
        final StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        new TransactionTemplate(this.connection).execute((TransactionCallback<Object>)new TransactionCallback<Void>() {
            @Override
            public Void doInTransaction() {
                schema.drop();
                return null;
            }
        });
        stopWatch.stop();
        DbClean.LOG.info(String.format("Dropped schema %s (execution time %s)", schema, TimeFormat.format(stopWatch.getTotalTimeMillis())));
    }
    
    private void cleanSchema(final Schema schema) {
        DbClean.LOG.debug("Cleaning schema " + schema + " ...");
        final StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        new TransactionTemplate(this.connection).execute((TransactionCallback<Object>)new TransactionCallback<Void>() {
            @Override
            public Void doInTransaction() {
                schema.clean();
                return null;
            }
        });
        stopWatch.stop();
        DbClean.LOG.info(String.format("Cleaned schema %s (execution time %s)", schema, TimeFormat.format(stopWatch.getTotalTimeMillis())));
    }
    
    static {
        LOG = LogFactory.getLog(DbClean.class);
    }
}
