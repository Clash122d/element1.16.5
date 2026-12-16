// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.database;

import java.sql.Connection;
import java.sql.SQLException;
import com.zaxxer.hikari.HikariConfig;
import java.util.concurrent.atomic.AtomicInteger;
import com.zaxxer.hikari.HikariDataSource;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public class MySQLConnector implements DatabaseConnector
{
    private final RosePlugin rosePlugin;
    private HikariDataSource hikari;
    private final AtomicInteger openConnections;
    private final Object lock;
    
    public MySQLConnector(final RosePlugin rosePlugin, final String hostname, final int port, final String database, final String username, final String password, final boolean useSSL, final int poolSize) {
        this.rosePlugin = rosePlugin;
        this.openConnections = new AtomicInteger();
        this.lock = new Object();
        final HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://" + hostname + ":" + port + "/" + database + "?useSSL=" + useSSL + "&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8");
        config.setUsername(username);
        config.setPassword(password);
        config.setMaximumPoolSize(poolSize);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (final ClassNotFoundException e1) {
            try {
                Class.forName("com.mysql.jdbc.Driver");
            }
            catch (final ClassNotFoundException ex2) {}
        }
        try {
            this.hikari = new HikariDataSource(config);
        }
        catch (final Exception ex) {
            this.rosePlugin.getLogger().severe("Failed to connect to the MySQL server. Are your credentials correct?");
            ex.printStackTrace();
        }
    }
    
    @Override
    public void closeConnection() {
        this.hikari.close();
    }
    
    @Override
    public void connect(final ConnectionCallback callback) {
        this.openConnections.incrementAndGet();
        try (final Connection connection = this.hikari.getConnection()) {
            callback.accept(connection);
        }
        catch (final SQLException ex) {
            this.rosePlugin.getLogger().severe("An error occurred executing a MySQL query: " + ex.getMessage());
            ex.printStackTrace();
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
        this.connect(callback);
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
    }
}
