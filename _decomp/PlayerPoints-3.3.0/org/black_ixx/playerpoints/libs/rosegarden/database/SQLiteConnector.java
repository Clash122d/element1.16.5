// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.database;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.sql.Connection;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public class SQLiteConnector implements DatabaseConnector
{
    private final RosePlugin rosePlugin;
    private final String connectionString;
    private Connection connection;
    private final AtomicInteger openConnections;
    private final Object lock;
    
    public SQLiteConnector(final RosePlugin rosePlugin) {
        this(rosePlugin, rosePlugin.getDescription().getName().toLowerCase());
    }
    
    public SQLiteConnector(final RosePlugin rosePlugin, final String dbName) {
        this.rosePlugin = rosePlugin;
        this.connectionString = "jdbc:sqlite:" + rosePlugin.getDataFolder() + File.separator + dbName + ".db";
        this.openConnections = new AtomicInteger();
        this.lock = new Object();
        try {
            Class.forName("org.sqlite.JDBC");
            final File tmpdir = new File(this.rosePlugin.getRoseGardenDataFolder(), "tmp");
            if (!tmpdir.exists()) {
                tmpdir.mkdirs();
            }
            System.setProperty("org.sqlite.tmpdir", tmpdir.getAbsolutePath());
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void closeConnection() {
        try {
            if (this.connection != null) {
                this.connection.close();
            }
        }
        catch (final SQLException ex) {
            this.rosePlugin.getLogger().severe("An error occurred closing the SQLite database connection: " + ex.getMessage());
        }
    }
    
    @Override
    public void connect(final ConnectionCallback callback) {
        try {
            if (this.connection == null || this.connection.isClosed()) {
                (this.connection = DriverManager.getConnection(this.connectionString)).setAutoCommit(false);
            }
        }
        catch (final SQLException ex) {
            this.rosePlugin.getLogger().severe("An error occurred retrieving the SQLite database connection: " + ex.getMessage());
        }
        this.openConnections.incrementAndGet();
        try {
            if (this.connection.getAutoCommit()) {
                this.connection.setAutoCommit(false);
            }
            callback.accept(this.connection);
            try {
                this.connection.commit();
            }
            catch (final SQLException e) {
                if (e.getMessage() != null && !e.getMessage().contains("transaction")) {
                    throw e;
                }
                try {
                    this.connection.rollback();
                }
                catch (final SQLException ex3) {}
            }
        }
        catch (final Exception ex2) {
            this.rosePlugin.getLogger().severe("An error occurred executing an SQLite query: " + ex2.getMessage());
            ex2.printStackTrace();
            final int open = this.openConnections.decrementAndGet();
            synchronized (this.lock) {
                if (open == 0) {
                    this.lock.notify();
                }
            }
        }
        finally {
            final int open2 = this.openConnections.decrementAndGet();
            synchronized (this.lock) {
                if (open2 == 0) {
                    this.lock.notify();
                }
            }
        }
    }
    
    @Override
    public void connect(final ConnectionCallback callback, final boolean useTransaction) {
        if (useTransaction) {
            this.connect(callback);
            return;
        }
        try {
            if (this.connection == null || this.connection.isClosed()) {
                this.connection = DriverManager.getConnection(this.connectionString);
            }
        }
        catch (final SQLException ex) {
            this.rosePlugin.getLogger().severe("An error occurred retrieving the SQLite database connection: " + ex.getMessage());
        }
        this.openConnections.incrementAndGet();
        try {
            if (!this.connection.getAutoCommit()) {
                this.connection.setAutoCommit(true);
            }
            callback.accept(this.connection);
        }
        catch (final Exception ex2) {
            this.rosePlugin.getLogger().severe("An error occurred executing an SQLite query: " + ex2.getMessage());
            ex2.printStackTrace();
            final int open = this.openConnections.decrementAndGet();
            synchronized (this.lock) {
                if (open == 0) {
                    this.lock.notify();
                }
            }
        }
        finally {
            final int open2 = this.openConnections.decrementAndGet();
            synchronized (this.lock) {
                if (open2 == 0) {
                    this.lock.notify();
                }
            }
        }
    }
    
    @Override
    public Object getLock() {
        return this.lock;
    }
    
    @Override
    public boolean isFinished() {
        return this.openConnections.get() == 0;
    }
    
    @Override
    public void cleanup() {
        this.connect(connection -> {
            try {
                connection.createStatement().execute("VACUUM");
            }
            catch (final Exception e) {
                this.rosePlugin.getLogger().warning("Failed to run vacuum on database, unable to access temp directory: no read/write access.");
            }
        }, false);
    }
}
