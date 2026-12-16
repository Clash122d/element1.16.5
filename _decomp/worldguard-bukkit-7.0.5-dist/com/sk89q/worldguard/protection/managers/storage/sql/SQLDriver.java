// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Callable;
import java.util.Map;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import java.util.logging.Level;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import com.sk89q.worldguard.internal.flywaydb.core.Flyway;
import java.util.HashMap;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import java.util.ArrayList;
import com.sk89q.worldguard.util.io.Closer;
import java.util.List;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.util.sql.DataSourceConfig;
import java.util.concurrent.ExecutorService;
import java.util.logging.Logger;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;

public class SQLDriver implements RegionDriver
{
    private static final Logger log;
    private static final ExecutorService EXECUTOR;
    private static final int CONNECTION_TIMEOUT = 6000;
    private final DataSourceConfig config;
    private boolean initialized;
    
    public SQLDriver(final DataSourceConfig config) {
        this.initialized = false;
        Preconditions.checkNotNull((Object)config);
        this.config = config;
    }
    
    @Override
    public RegionDatabase get(final String name) {
        return new SQLRegionDatabase(this, name);
    }
    
    @Override
    public List<RegionDatabase> getAll() throws StorageException {
        final Closer closer = Closer.create();
        try {
            final List<RegionDatabase> stores = new ArrayList<RegionDatabase>();
            final Connection connection = closer.register(this.getConnection());
            final Statement stmt = connection.createStatement();
            final ResultSet rs = closer.register(stmt.executeQuery("SELECT name FROM " + this.config.getTablePrefix() + "world"));
            while (rs.next()) {
                stores.add(this.get(rs.getString(1)));
            }
            return stores;
        }
        catch (final SQLException e) {
            throw new StorageException("Failed to fetch list of worlds", e);
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    synchronized void initialize() throws StorageException {
        if (!this.initialized) {
            try {
                this.migrate();
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to migrate database tables", e);
            }
            this.initialized = true;
        }
    }
    
    private void migrate() throws SQLException, StorageException {
        final Closer closer = Closer.create();
        final Connection conn = closer.register(this.getConnection());
        try {
            boolean tablesExist;
            boolean isRecent;
            boolean isBeforeMigrations;
            boolean hasMigrations;
            try {
                tablesExist = this.tryQuery(conn, "SELECT * FROM " + this.config.getTablePrefix() + "region_cuboid LIMIT 1");
                isRecent = this.tryQuery(conn, "SELECT world_id FROM " + this.config.getTablePrefix() + "region_cuboid LIMIT 1");
                isBeforeMigrations = !this.tryQuery(conn, "SELECT uuid FROM " + this.config.getTablePrefix() + "user LIMIT 1");
                hasMigrations = this.tryQuery(conn, "SELECT * FROM " + this.config.getTablePrefix() + "migrations LIMIT 1");
            }
            finally {
                closer.closeQuietly();
            }
            if (tablesExist && !isRecent) {
                throw new StorageException("\u041a \u0441\u043e\u0436\u0430\u043b\u0435\u043d\u0438\u044e, \u0432\u0430\u0448\u0438 \u0434\u0430\u043d\u043d\u044b\u0435 \u0441\u043b\u0438\u0448\u043a\u043e\u043c \u0441\u0442\u0430\u0440\u044b \u0434\u043b\u044f \u0441\u0438\u0441\u0442\u0435\u043c\u044b \u0430\u0432\u0442\u043e-\u043c\u0438\u0433\u0440\u0430\u0446\u0438\u0438 SQL \u0440\u0435\u0433\u0438\u043e\u043d\u0430. \u041f\u043e\u0436\u0430\u043b\u0443\u0439\u0441\u0442\u0430, \u0437\u0430\u043f\u0443\u0441\u0442\u0438\u0442\u0435 \u0444\u0430\u0439\u043b region_manual_update_20110325.sql \u043d\u0430 \u0432\u0430\u0448\u0435\u0439 \u0431\u0430\u0437\u0435 \u0434\u0430\u043d\u043d\u044b\u0445, \u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u043f\u043e\u0441\u0442\u0430\u0432\u043b\u044f\u0435\u0442\u0441\u044f \u0441 WorldGuard \u0438\u043b\u0438 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c \u043d\u0430\u0439\u0434\u0435\u043d \u043d\u0430 \u0441\u0430\u0439\u0442\u0435 http://github.com/sk89q/worldguard.");
            }
            final Map<String, String> placeHolders = new HashMap<String, String>();
            placeHolders.put("tablePrefix", this.config.getTablePrefix());
            final Flyway flyway = new Flyway();
            if (!hasMigrations) {
                flyway.setInitOnMigrate(true);
                if (tablesExist) {
                    if (isBeforeMigrations) {
                        flyway.setInitVersion(MigrationVersion.fromVersion("1"));
                    }
                    SQLDriver.log.log(Level.INFO, "The SQL region tables exist but the migrations table seems to not exist yet. Creating the migrations table...");
                }
                else {
                    flyway.setInitVersion(MigrationVersion.fromVersion("0"));
                    SQLDriver.log.log(Level.INFO, "SQL region tables do not exist: creating...");
                }
            }
            flyway.setClassLoader(this.getClass().getClassLoader());
            flyway.setLocations("migrations/region/" + this.getMigrationFolderName());
            flyway.setDataSource(this.config.getDsn(), this.config.getUsername(), this.config.getPassword(), new String[0]);
            flyway.setTable(this.config.getTablePrefix() + "migrations");
            flyway.setPlaceholders(placeHolders);
            flyway.setValidateOnMigrate(false);
            flyway.migrate();
        }
        catch (final FlywayException e) {
            throw new StorageException("Failed to migrate tables", e);
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    public String getMigrationFolderName() {
        return "mysql";
    }
    
    private boolean tryQuery(final Connection conn, final String sql) {
        final Closer closer = Closer.create();
        try {
            final Statement statement = closer.register(conn.createStatement());
            statement.executeQuery(sql);
            return true;
        }
        catch (final SQLException ex) {
            return false;
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    DataSourceConfig getConfig() {
        return this.config;
    }
    
    Connection getConnection() throws SQLException {
        final Future<Connection> future = SQLDriver.EXECUTOR.submit((Callable<Connection>)new Callable<Connection>() {
            @Override
            public Connection call() throws Exception {
                return SQLDriver.this.config.getConnection();
            }
        });
        try {
            return future.get(6000L, TimeUnit.MILLISECONDS);
        }
        catch (final InterruptedException e) {
            throw new SQLException("Failed to get a SQL connection because the operation was interrupted", e);
        }
        catch (final ExecutionException e2) {
            throw new SQLException("Failed to get a SQL connection due to an error", e2);
        }
        catch (final TimeoutException e3) {
            future.cancel(true);
            throw new SQLException("Failed to get a SQL connection within the time limit");
        }
    }
    
    static {
        log = Logger.getLogger(SQLDriver.class.getCanonicalName());
        EXECUTOR = Executors.newCachedThreadPool();
    }
}
