// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.storage;

import java.sql.PreparedStatement;
import java.util.UUID;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import java.util.logging.Logger;

public class MariaDBDatabase extends Database
{
    private final String user;
    private final String database;
    private final String pass;
    private final String host;
    private final int port;
    
    public MariaDBDatabase(final Logger log, final String host, final int port, final String user, final String pass, final String database) {
        super(log);
        this.host = host;
        this.port = port;
        this.user = user;
        this.pass = pass;
        this.database = database;
    }
    
    @Override
    public void load() {
        if (this.hikariDataSource != null) {
            return;
        }
        try {
            Class.forName("ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Driver");
            final HikariConfig config = new HikariConfig();
            config.setJdbcUrl("jdbc:mariadb://" + this.host + ":" + this.port + "/" + this.database);
            config.setDriverClassName(Driver.class.getName());
            config.setUsername(this.user);
            config.setPassword(this.pass);
            config.setMaximumPoolSize(8);
            config.setMinimumIdle(4);
            config.setLeakDetectionThreshold(5000L);
            config.setConnectionTimeout(20000L);
            this.hikariDataSource = new HikariDataSource(config);
            this.logger.log(Level.INFO, "MariaDB connection successfully established!");
            this.loadTables();
        }
        catch (final Exception e) {
            this.logger.log(Level.SEVERE, "Failed to connect to MariaDB", e);
        }
    }
    
    @Override
    public void unload() {
        if (this.hikariDataSource != null) {
            this.hikariDataSource.close();
        }
    }
    
    private void loadTables() {
        if (!this.tableExists("pk_players")) {
            ProjectKorra.log.info("Creating pk_players table");
            this.doRawQuery("CREATE TABLE `pk_players` (`uuid` varchar(36) NOT NULL,`player` varchar(16) NOT NULL,`element` varchar(255),`subelement` varchar(255),`permaremoved` varchar(5),`slot1` varchar(255),`slot2` varchar(255),`slot3` varchar(255),`slot4` varchar(255),`slot5` varchar(255),`slot6` varchar(255),`slot7` varchar(255),`slot8` varchar(255),`slot9` varchar(255), PRIMARY KEY (uuid));", preparedStatement -> {
                try {
                    try {
                        preparedStatement.execute();
                        if (preparedStatement != null) {
                            preparedStatement.close();
                        }
                    }
                    catch (final Throwable t) {
                        if (preparedStatement != null) {
                            try {
                                preparedStatement.close();
                            }
                            catch (final Throwable exception) {
                                t.addSuppressed(exception);
                            }
                        }
                        throw t;
                    }
                }
                catch (final Exception e) {
                    throw new RuntimeException(e);
                }
                return null;
            });
        }
        if (!this.tableExists("pk_presets")) {
            ProjectKorra.log.info("Creating pk_presets table");
            this.doRawQuery("CREATE TABLE `pk_presets` (`uuid` varchar(36) NOT NULL,`name` varchar(255) NOT NULL,`slot1` varchar(255),`slot2` varchar(255),`slot3` varchar(255),`slot4` varchar(255),`slot5` varchar(255),`slot6` varchar(255),`slot7` varchar(255),`slot8` varchar(255),`slot9` varchar(255), PRIMARY KEY (uuid, name));", preparedStatement -> {
                try {
                    try {
                        preparedStatement.execute();
                        if (preparedStatement != null) {
                            preparedStatement.close();
                        }
                    }
                    catch (final Throwable t2) {
                        if (preparedStatement != null) {
                            try {
                                preparedStatement.close();
                            }
                            catch (final Throwable exception2) {
                                t2.addSuppressed(exception2);
                            }
                        }
                        throw t2;
                    }
                }
                catch (final Exception e2) {
                    throw new RuntimeException(e2);
                }
                return null;
            });
        }
        if (!this.tableExists("pk_cooldowns")) {
            ProjectKorra.log.info("Creating pk_cooldowns table");
            this.doRawQuery("CREATE TABLE `pk_cooldowns` (uuid VARCHAR(36) NOT NULL, cooldown VARCHAR(255) NOT NULL, value DOUBLE, timeAdded BIGINT, PRIMARY KEY (uuid, cooldown));", preparedStatement -> {
                try {
                    try {
                        preparedStatement.execute();
                        if (preparedStatement != null) {
                            preparedStatement.close();
                        }
                    }
                    catch (final Throwable t3) {
                        if (preparedStatement != null) {
                            try {
                                preparedStatement.close();
                            }
                            catch (final Throwable exception3) {
                                t3.addSuppressed(exception3);
                            }
                        }
                        throw t3;
                    }
                }
                catch (final Exception e3) {
                    throw new RuntimeException(e3);
                }
                return null;
            });
        }
    }
    
    @Override
    public void savePlayerCooldowns(final UUID uuid, final String name, final double cooldown, final long timeAdded) {
        DBConnection.sql.doRawQuery("INSERT INTO pk_cooldowns (uuid, cooldown, value, timeAdded) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE cooldown = ?, value = ?, timeAdded = ?;", preparedStatement -> {
            try {
                try {
                    preparedStatement.setString(1, uuid.toString());
                    preparedStatement.setString(2, name);
                    preparedStatement.setDouble(3, cooldown);
                    preparedStatement.setLong(4, timeAdded);
                    preparedStatement.setString(5, name);
                    preparedStatement.setDouble(6, cooldown);
                    preparedStatement.setLong(7, timeAdded);
                    preparedStatement.executeUpdate();
                    if (preparedStatement != null) {
                        preparedStatement.close();
                    }
                }
                catch (final Throwable t) {
                    if (preparedStatement != null) {
                        try {
                            preparedStatement.close();
                        }
                        catch (final Throwable exception) {
                            t.addSuppressed(exception);
                        }
                    }
                    throw t;
                }
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
            return null;
        });
    }
}
