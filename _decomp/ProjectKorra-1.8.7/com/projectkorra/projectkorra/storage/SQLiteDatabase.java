// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.storage;

import java.sql.PreparedStatement;
import java.util.UUID;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import org.sqlite.JDBC;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import java.util.logging.Logger;
import java.io.File;

public class SQLiteDatabase extends Database
{
    private final File file;
    
    public SQLiteDatabase(final Logger logger, final String database, final String location) {
        super(logger);
        final File folder = new File(location);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        this.file = new File(folder.getAbsolutePath() + File.separator + database);
    }
    
    @Override
    public void load() {
        if (this.hikariDataSource != null) {
            return;
        }
        try {
            Class.forName("org.sqlite.JDBC");
            final HikariConfig config = new HikariConfig();
            config.setJdbcUrl("jdbc:sqlite:" + this.file.getAbsolutePath());
            config.setDriverClassName(JDBC.class.getName());
            config.setMaximumPoolSize(4);
            config.setMinimumIdle(2);
            config.setLeakDetectionThreshold(5000L);
            config.setConnectionTimeout(20000L);
            this.hikariDataSource = new HikariDataSource(config);
            this.logger.log(Level.INFO, "SQLite connection successfully established!");
            this.loadTables();
        }
        catch (final Exception e) {
            this.logger.log(Level.SEVERE, "Failed to connect to SQLite", e);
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
            ProjectKorra.log.info("Creating pk_players table.");
            this.doRawQuery("CREATE TABLE `pk_players` (`uuid` TEXT(36) PRIMARY KEY,`player` TEXT(16),`element` TEXT(255),`subelement` TEXT(255),`permaremoved` TEXT(5),`slot1` TEXT(255),`slot2` TEXT(255),`slot3` TEXT(255),`slot4` TEXT(255),`slot5` TEXT(255),`slot6` TEXT(255),`slot7` TEXT(255),`slot8` TEXT(255),`slot9` TEXT(255));", preparedStatement -> {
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
            this.doRawQuery("CREATE TABLE `pk_presets` (`uuid` TEXT(36),`name` TEXT(255),`slot1` TEXT(255),`slot2` TEXT(255),`slot3` TEXT(255),`slot4` TEXT(255),`slot5` TEXT(255),`slot6` TEXT(255),`slot7` TEXT(255),`slot8` TEXT(255),`slot9` TEXT(255),PRIMARY KEY (uuid, name));", preparedStatement -> {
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
            this.doRawQuery("CREATE TABLE `pk_cooldowns` (uuid TEXT(36) NOT NULL, cooldown TEXT(255) NOT NULL, value DOUBLE, timeAdded BIGINT, PRIMARY KEY (uuid, cooldown));", preparedStatement -> {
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
        DBConnection.sql.doRawQuery("INSERT INTO pk_cooldowns (uuid, cooldown, value, timeAdded) VALUES (?, ?, ?, ?) ON CONFLICT (uuid, cooldown) DO UPDATE SET cooldown = EXCLUDED.cooldown, value = EXCLUDED.value, timeAdded = EXCLUDED.timeAdded;", preparedStatement -> {
            try {
                try {
                    preparedStatement.setString(1, uuid.toString());
                    preparedStatement.setString(2, name);
                    preparedStatement.setDouble(3, cooldown);
                    preparedStatement.setLong(4, timeAdded);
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
