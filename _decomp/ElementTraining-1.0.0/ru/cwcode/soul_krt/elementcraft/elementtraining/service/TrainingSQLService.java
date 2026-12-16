// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service;

import ru.cwcode.tkach.minedi.annotation.EventListener;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.sql.TrainingSQLConfig;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class TrainingSQLService
{
    @Generated
    private static final Logger log;
    private TrainingSQLConfig sqlConfig;
    private boolean connected;
    private HikariDataSource dataSource;
    private final HikariConfig config;
    
    private TrainingSQLService() {
        this.config = new HikariConfig();
    }
    
    private boolean connect(final TrainingSQLConfig trainingSqlConfig) {
        try {
            this.config.setDriverClassName("com.mysql.cj.jdbc.Driver");
            this.config.setJdbcUrl(trainingSqlConfig.getUrl());
            this.config.setUsername(trainingSqlConfig.getUsername());
            this.config.setPassword(trainingSqlConfig.getPassword());
            this.config.setConnectionTimeout((long)trainingSqlConfig.getTimeout());
            this.config.setMaximumPoolSize(trainingSqlConfig.getMaxPoolSize());
            this.dataSource = new HikariDataSource(this.config);
            final Connection connection = this.dataSource.getConnection();
            final Statement statement = connection.createStatement();
            statement.execute("""
                              CREATE TABLE IF NOT EXISTS `passed_level`(
                                              `player` VARCHAR(16) PRIMARY KEY,
                                              `level` int(10) NOT NULL DEFAULT -1,
                                              `time` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
                                  )
                              """);
            connection.close();
            return true;
        }
        catch (final Exception e) {
            this.connected = false;
            TrainingSQLService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c \u0441\u043e\u0435\u0434\u0438\u043d\u0435\u043d\u0438\u0435 \u0441 \u0431\u0430\u0437\u043e\u0439 \u0434\u0430\u043d\u043d\u044b\u0445");
            TrainingSQLService.log.severe("----------------------------------------------------------------");
            TrainingSQLService.log.severe(e.getMessage());
            return false;
        }
    }
    
    public boolean isConnected() {
        return this.connected && this.dataSource != null;
    }
    
    public int getMaxPassedLevel(final String player) {
        int level = -1;
        final String sql = "SELECT `level` FROM `passed_level` WHERE `player` = ? LIMIT 1;";
        try (final Connection connection = this.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            final ResultSet gemsEntries = statement.executeQuery();
            if (gemsEntries.next()) {
                level = gemsEntries.getInt("level");
            }
        }
        catch (final Exception e) {
            TrainingSQLService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e\u043c \u043f\u0440\u043e\u0439\u0434\u0435\u043d\u043d\u043e\u043c \u0443\u0440\u043e\u0432\u043d\u0435 \u0438\u0433\u0440\u043e\u043a\u0430 " + player);
            TrainingSQLService.log.severe("----------------------------------------------------------------");
            TrainingSQLService.log.severe(e.getMessage());
        }
        return level;
    }
    
    public boolean setMaxPassedLevel(final String player, final int level) {
        final String sql = "INSERT INTO `passed_level` (`player`, `level`) VALUES (?,?) ON DUPLICATE KEY UPDATE `level` = ?, `time` = CURRENT_TIMESTAMP;";
        try (final Connection connection = this.getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, player);
            statement.setInt(2, level);
            statement.setInt(3, level);
            statement.executeUpdate();
            return true;
        }
        catch (final Exception e) {
            TrainingSQLService.log.severe("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043e\u0431\u043d\u043e\u0432\u0438\u0442\u044c \u0434\u0430\u043d\u043d\u044b\u0435 \u043e \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e\u043c \u043f\u0440\u043e\u0439\u0434\u0435\u043d\u043d\u043e\u043c \u0443\u0440\u043e\u0432\u043d\u0435 \u0438\u0433\u0440\u043e\u043a\u0430 " + player);
            TrainingSQLService.log.severe("----------------------------------------------------------------");
            TrainingSQLService.log.severe(e.getMessage());
            return false;
        }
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
        log = Logger.getLogger(TrainingSQLService.class.getName());
    }
}
