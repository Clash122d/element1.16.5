// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade;

import java.sql.Statement;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import com.projectkorra.projectkorra.config.sql.UpgradesSQLConfig;
import lombok.Generated;
import java.util.logging.Logger;

public class UpgradeSQLService
{
    @Generated
    private static final Logger log;
    private final UpgradesSQLConfig sqlConfig;
    private boolean connected;
    private HikariDataSource dataSource;
    private final HikariConfig config;
    
    public UpgradeSQLService(final UpgradesSQLConfig sqlConfig) {
        this.config = new HikariConfig();
        this.sqlConfig = sqlConfig;
        this.connected = this.connect(sqlConfig);
    }
    
    private boolean connect(final UpgradesSQLConfig upgradesSqlConfig) {
        try {
            this.config.setDriverClassName("com.mysql.cj.jdbc.Driver");
            this.config.setJdbcUrl(upgradesSqlConfig.getUrl());
            this.config.setUsername(upgradesSqlConfig.getUsername());
            this.config.setPassword(upgradesSqlConfig.getPassword());
            this.config.setConnectionTimeout((long)upgradesSqlConfig.getTimeout());
            this.config.setMaximumPoolSize(upgradesSqlConfig.getMaxPoolSize());
            this.dataSource = new HikariDataSource(this.config);
            final Connection connection = this.dataSource.getConnection();
            final Statement statement = connection.createStatement();
            statement.execute("""
                              CREATE TABLE IF NOT EXISTS `upgrades`(
                                              `player` VARCHAR(16) NOT NULL,
                                              `skill` VARCHAR(50) NOT NULL,
                                              `level` int(10) NOT NULL DEFAULT 0,
                                              PRIMARY KEY (`player`, `skill`)
                                  )
                              """);
            statement.execute("""
                              CREATE TABLE IF NOT EXISTS `gems`(
                                              `player` VARCHAR(16) PRIMARY KEY,
                                              `amount` int(10) NOT NULL DEFAULT 0
                                  )
                              """);
            statement.execute("""
                              CREATE TABLE IF NOT EXISTS `join_reward`(
                                              `player` VARCHAR(16) PRIMARY KEY,
                                              `amount` int(10) NOT NULL,
                                              `time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
                                  )
                              """);
            connection.close();
            return true;
        }
        catch (final Exception e) {
            this.connected = false;
            UpgradeSQLService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c \u0441\u043e\u0435\u0434\u0438\u043d\u0435\u043d\u0438\u0435 \u0441 \u0431\u0430\u0437\u043e\u0439 \u0434\u0430\u043d\u043d\u044b\u0445");
            UpgradeSQLService.log.severe("----------------------------------------------------------------");
            UpgradeSQLService.log.severe(e.getMessage());
            return false;
        }
    }
    
    public boolean isConnected() {
        return this.connected && this.dataSource != null;
    }
    
    public boolean reconnect() {
        UpgradeSQLService.log.warning("\u041f\u0435\u0440\u0435\u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u0435 \u043a \u0431\u0430\u0437\u0435 \u0434\u0430\u043d\u043d\u044b\u0445...");
        return this.connect(this.sqlConfig);
    }
    
    @Generated
    public HikariDataSource getDataSource() {
        return this.dataSource;
    }
    
    static {
        log = Logger.getLogger(UpgradeSQLService.class.getName());
    }
}
