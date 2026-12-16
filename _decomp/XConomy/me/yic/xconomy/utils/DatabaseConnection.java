// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.utils;

import java.sql.SQLException;
import java.sql.DriverManager;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.info.DataBaseConfig;
import me.yic.xconomy.XConomy;
import me.yic.xc_libs.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.io.File;

public class DatabaseConnection
{
    private String driver;
    private final File dataFolder;
    private String url;
    private final int maxPoolSize;
    private final int minIdle;
    private final int maxLife;
    private final Long idleTime;
    private boolean secon;
    public int waittimeout;
    public File userdata;
    private Connection connection;
    private HikariDataSource hikari;
    private boolean isfirstry;
    
    public DatabaseConnection() {
        this.driver = "com.mysql.jdbc.Driver";
        this.dataFolder = XConomy.getInstance().getPDataFolder();
        this.url = "";
        this.maxPoolSize = DataBaseConfig.config.getInt("Pool-Settings.maximum-pool-size");
        this.minIdle = DataBaseConfig.config.getInt("Pool-Settings.minimum-idle");
        this.maxLife = DataBaseConfig.config.getInt("Pool-Settings.maximum-lifetime");
        this.idleTime = DataBaseConfig.config.getLong("Pool-Settings.idle-timeout");
        this.secon = false;
        this.waittimeout = 10;
        this.userdata = new File(this.dataFolder, "data.db");
        this.connection = null;
        this.hikari = null;
        this.isfirstry = true;
    }
    
    private void createNewHikariConfiguration() {
        (this.hikari = new HikariDataSource()).setPoolName("[XConomy]");
        this.hikari.setJdbcUrl(this.url);
        this.hikari.setUsername(XConomyLoad.DConfig.getuser());
        this.hikari.setPassword(XConomyLoad.DConfig.getpass());
        this.hikari.setMaximumPoolSize(this.maxPoolSize);
        this.hikari.setMinimumIdle(this.minIdle);
        this.hikari.setMaxLifetime(this.maxLife);
        this.hikari.addDataSourceProperty("cachePrepStmts", "true");
        this.hikari.addDataSourceProperty("prepStmtCacheSize", "250");
        this.hikari.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        this.hikari.addDataSourceProperty("userServerPrepStmts", "true");
        if (XConomyLoad.DConfig.DDrivers || XConomy.version.equals("Sponge8")) {
            this.hikari.setDriverClassName(this.driver);
        }
        if (this.hikari.getMinimumIdle() < this.hikari.getMaximumPoolSize()) {
            this.hikari.setIdleTimeout(this.idleTime);
        }
        else {
            this.hikari.setIdleTimeout(0L);
        }
    }
    
    public void setHikariValidationTimeout() {
        if (XConomyLoad.DConfig.EnableConnectionPool && this.hikari.getValidationTimeout() > this.waittimeout) {
            this.hikari.setValidationTimeout(this.waittimeout);
        }
    }
    
    private void setDriver() {
        if (XConomy.version.equals("Bukkit") || XConomy.version.equals("Sponge8")) {
            if (XConomyLoad.DConfig.DDrivers || XConomy.version.equals("Sponge8")) {
                switch (XConomyLoad.DConfig.getStorageType()) {
                    case 1: {
                        this.driver = "org.sqlite.JDBC";
                        break;
                    }
                    case 2: {
                        this.driver = "me.yic.xc_libs.mysql.cj.jdbc.Driver";
                        break;
                    }
                }
            }
            else {
                switch (XConomyLoad.DConfig.getStorageType()) {
                    case 1: {
                        this.driver = "org.sqlite.JDBC";
                        break;
                    }
                    case 2: {
                        try {
                            Class.forName("com.mysql.cj.jdbc.Driver");
                        }
                        catch (final ClassNotFoundException e) {
                            this.driver = "com.mysql.jdbc.Driver";
                            break;
                        }
                        this.driver = "com.mysql.cj.jdbc.Driver";
                        break;
                    }
                }
            }
        }
        else if (XConomy.version.equals("Sponge7")) {
            this.driver = "org.spongepowered.api.service.sql.SqlService";
        }
    }
    
    public boolean setGlobalConnection() {
        this.url = XConomyLoad.DConfig.geturl();
        this.setDriver();
        try {
            if (XConomyLoad.DConfig.EnableConnectionPool) {
                this.createNewHikariConfiguration();
                final Connection connection = this.getConnection();
                this.closeHikariConnection(connection);
            }
            else {
                Class.forName(this.driver);
                switch (XConomyLoad.DConfig.getStorageType()) {
                    case 1: {
                        this.connection = DriverManager.getConnection("jdbc:sqlite:" + this.userdata.toString());
                        break;
                    }
                    case 2: {
                        this.connection = DriverManager.getConnection(this.url, XConomyLoad.DConfig.getuser(), XConomyLoad.DConfig.getpass());
                        break;
                    }
                }
            }
            if (this.secon) {
                XConomyLoad.DConfig.loggersysmess("\u91cd\u65b0\u8fde\u63a5\u6210\u529f");
            }
            else {
                this.secon = true;
            }
            return true;
        }
        catch (final SQLException e) {
            XConomy.getInstance().logger("\u65e0\u6cd5\u8fde\u63a5\u5230\u6570\u636e\u5e93-----", 1, null);
            e.printStackTrace();
            this.close();
            return false;
        }
        catch (final ClassNotFoundException e2) {
            XConomy.getInstance().logger("JDBC\u9a71\u52a8\u52a0\u8f7d\u5931\u8d25", 1, null);
            return false;
        }
    }
    
    public Connection getConnectionAndCheck() {
        if (!this.canConnect()) {
            return null;
        }
        try {
            return this.getConnection();
        }
        catch (final SQLException e1) {
            if (this.isfirstry) {
                this.isfirstry = false;
                this.close();
                return this.getConnectionAndCheck();
            }
            this.isfirstry = true;
            XConomy.getInstance().logger("\u65e0\u6cd5\u8fde\u63a5\u5230\u6570\u636e\u5e93-----", 1, null);
            this.close();
            e1.printStackTrace();
            return null;
        }
    }
    
    public Connection getConnection() throws SQLException {
        if (XConomyLoad.DConfig.EnableConnectionPool) {
            return this.hikari.getConnection();
        }
        return this.connection;
    }
    
    public boolean canConnect() {
        try {
            if (XConomyLoad.DConfig.EnableConnectionPool) {
                if (this.hikari == null) {
                    return this.setGlobalConnection();
                }
                if (this.hikari.isClosed()) {
                    return this.setGlobalConnection();
                }
            }
            else {
                if (this.connection == null) {
                    return this.setGlobalConnection();
                }
                if (this.connection.isClosed()) {
                    return this.setGlobalConnection();
                }
                if (XConomyLoad.DConfig.getStorageType() == 2 && !this.connection.isValid(this.waittimeout)) {
                    this.secon = false;
                    return this.setGlobalConnection();
                }
            }
        }
        catch (final SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    public void closeHikariConnection(final Connection connection) {
        if (!XConomyLoad.DConfig.EnableConnectionPool) {
            return;
        }
        try {
            connection.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void close() {
        try {
            if (this.connection != null) {
                this.connection.close();
            }
            if (this.hikari != null) {
                this.hikari.close();
            }
        }
        catch (final SQLException e) {
            XConomyLoad.DConfig.loggersysmess("\u8fde\u63a5\u65ad\u5f00\u5931\u8d25");
            e.printStackTrace();
        }
    }
}
