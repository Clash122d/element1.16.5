// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.sql;

import ru.cwcode.tkach.minedi.annotation.EventListener;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import java.sql.Statement;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.sql.ExchangeSQLConfig;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class ExchangeSQLService
{
    @Generated
    private static final Logger log;
    private ExchangeSQLConfig sqlConfig;
    private boolean connected;
    private HikariDataSource dataSource;
    private final HikariConfig config;
    
    private ExchangeSQLService() {
        this.config = new HikariConfig();
    }
    
    private boolean connect(final ExchangeSQLConfig exchangeSQLConfig) {
        try {
            this.config.setDriverClassName("com.mysql.cj.jdbc.Driver");
            this.config.setJdbcUrl(exchangeSQLConfig.getUrl());
            this.config.setUsername(exchangeSQLConfig.getUsername());
            this.config.setPassword(exchangeSQLConfig.getPassword());
            this.config.setConnectionTimeout((long)exchangeSQLConfig.getTimeout());
            this.config.setMaximumPoolSize(exchangeSQLConfig.getMaxPoolSize());
            this.dataSource = new HikariDataSource(this.config);
            final Connection connection = this.dataSource.getConnection();
            final Statement statement = connection.createStatement();
            statement.execute("""
                              CREATE TABLE IF NOT EXISTS `coins`(
                                              `player` VARCHAR(16) PRIMARY KEY,
                                              `amount` int(10) NOT NULL DEFAULT 0
                                  )
                              """);
            statement.execute("""
                              CREATE TABLE IF NOT EXISTS `orders`(
                                              `id` int(10) PRIMARY KEY AUTO_INCREMENT,
                                              `player_name` VARCHAR(16) NOT NULL,
                                              `donate_item` VARCHAR(50) NOT NULL,
                                              `recipient_name` VARCHAR(16) NOT NULL,
                                              `money_offered` int(10) NOT NULL,
                                              `time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                              INDEX idx_player_name (`player_name`)
                                  )
                              """);
            statement.execute("""
                              CREATE TABLE IF NOT EXISTS `completed_orders`(
                                              `id` int(10) PRIMARY KEY AUTO_INCREMENT,
                                              `player_customer` VARCHAR(16) NOT NULL,
                                              `player_buyer` VARCHAR(16) NOT NULL,
                                              `donate_item` VARCHAR(50) NOT NULL,
                                              `player_recipient` VARCHAR(16) NOT NULL,
                                              `coins_price` int(10) NOT NULL,
                                              `money_offered` int(10) NOT NULL,
                                              `time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                              INDEX idx_time (`time`)
                                  )
                              """);
            connection.close();
            return true;
        }
        catch (final Exception e) {
            this.connected = false;
            ExchangeSQLService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c \u0441\u043e\u0435\u0434\u0438\u043d\u0435\u043d\u0438\u0435 \u0441 \u0431\u0430\u0437\u043e\u0439 \u0434\u0430\u043d\u043d\u044b\u0445");
            ExchangeSQLService.log.severe("----------------------------------------------------------------");
            ExchangeSQLService.log.severe(e.getMessage());
            return false;
        }
    }
    
    public boolean isConnected() {
        return this.connected && this.dataSource != null;
    }
    
    @EventListener
    void onConstructed(final BeanConstructedEvent event) {
        this.connected = this.connect(this.sqlConfig);
    }
    
    @Generated
    public HikariDataSource getDataSource() {
        return this.dataSource;
    }
    
    static {
        log = Logger.getLogger(ExchangeSQLService.class.getName());
    }
}
