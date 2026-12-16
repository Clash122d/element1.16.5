// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.database;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.concurrent.CompletableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.elementstatsfortop.StatsType;
import java.io.File;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.sql.Driver;
import java.sql.DriverManager;
import org.sqlite.JDBC;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.concurrent.ExecutorService;
import java.sql.Connection;

public class DatabaseRepository
{
    private static final String CON_STR = "jdbc:sqlite:[path]database.db";
    private Connection connection;
    private ExecutorService executor;
    
    public void load(final JavaPlugin plugin) {
        if (this.executor != null) {
            return;
        }
        if (!plugin.getDataFolder().exists()) {
            plugin.getDataFolder().mkdir();
        }
        try {
            DriverManager.registerDriver((Driver)new JDBC());
            this.executor = Executors.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("ElementStatsForTop-SQL").setPriority(3).build());
            this.connection = DriverManager.getConnection("jdbc:sqlite:[path]database.db".replace((CharSequence)"[path]", String.valueOf(plugin.getDataFolder()) + File.separator));
            for (final StatsType type : StatsType.values()) {
                this.createNewDatabase(type);
            }
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public void unload() {
        if (this.executor == null) {
            return;
        }
        try {
            this.executor.shutdown();
            this.executor.awaitTermination(15L, TimeUnit.SECONDS);
            this.connection.close();
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    private void createNewDatabase(final StatsType type) {
        final String sql = "CREATE TABLE IF NOT EXISTS " + type.name().toLowerCase() + " ( name VARCHAR(255) PRIMARY KEY NOT NULL, value INTEGER NOT NULL);";
        try (final Statement stmt = this.connection.createStatement()) {
            stmt.execute(sql);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public Future<List<PlayerSection>> getAllPlayerStats(final StatsType type) {
        if (this.executor == null) {
            return (Future<List<PlayerSection>>)CompletableFuture.completedFuture(new ArrayList());
        }
        return this.executor.submit(() -> {
            final ArrayList<PlayerSection> tmp = new ArrayList<PlayerSection>();
            try {
                final Statement statement = this.connection.createStatement();
                try {
                    final ResultSet resSet = statement.executeQuery("SELECT name, value FROM " + type.name().toLowerCase());
                    while (resSet.next()) {
                        tmp.add(new PlayerSection(resSet.getString("name"), resSet.getInt("value")));
                    }
                    if (statement != null) {
                        statement.close();
                    }
                }
                catch (final Throwable t) {
                    if (statement != null) {
                        try {
                            statement.close();
                        }
                        catch (final Throwable exception) {
                            t.addSuppressed(exception);
                        }
                    }
                    throw t;
                }
            }
            catch (final SQLException e) {
                e.printStackTrace();
            }
            return tmp;
        });
    }
    
    public void insertOrUpdatePlayerStats(final StatsType type, final String name, final int value) {
        if (this.executor == null) {
            return;
        }
        this.executor.execute(() -> {
            final String sql = "REPLACE INTO " + type.name().toLowerCase() + " (name, value)VALUES(?, ?) ";
            try (final PreparedStatement statement = this.connection.prepareStatement(sql)) {
                statement.setString(1, name);
                statement.setInt(2, value);
                statement.execute();
            }
            catch (final SQLException e) {
                e.printStackTrace();
            }
        });
    }
    
    public void resetStats(final StatsType type) {
        if (this.executor == null) {
            return;
        }
        this.executor.execute(() -> {
            final String sql = "DELETE FROM " + type.name().toLowerCase();
            try (final PreparedStatement statement = this.connection.prepareStatement(sql)) {
                statement.execute();
            }
            catch (final SQLException e) {
                e.printStackTrace();
            }
        });
    }
}
