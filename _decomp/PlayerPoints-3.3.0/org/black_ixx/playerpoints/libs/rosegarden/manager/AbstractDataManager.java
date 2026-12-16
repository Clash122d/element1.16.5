// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.manager;

import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSettingSerializer;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSettingSerializers;
import java.util.ArrayList;
import java.util.Collections;
import org.black_ixx.playerpoints.libs.rosegarden.config.CommentedConfigurationSection;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSetting;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.Iterator;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Comparator;
import java.util.function.ToIntFunction;
import org.black_ixx.playerpoints.libs.rosegarden.utils.RoseGardenUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.black_ixx.playerpoints.libs.rosegarden.database.DataMigration;
import java.util.function.Supplier;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseConfig;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.libs.rosegarden.database.SQLiteConnector;
import org.black_ixx.playerpoints.libs.rosegarden.database.MySQLConnector;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.database.DatabaseConnector;

public abstract class AbstractDataManager extends Manager
{
    protected DatabaseConnector databaseConnector;
    
    public AbstractDataManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
    }
    
    @Override
    public void reload() {
        try {
            final RoseConfig roseConfig = this.rosePlugin.getRoseConfig();
            if (roseConfig.get(SettingKey.MYSQL_SETTINGS_ENABLED)) {
                final String hostname = roseConfig.get(SettingKey.MYSQL_SETTINGS_HOSTNAME);
                final int port = roseConfig.get(SettingKey.MYSQL_SETTINGS_PORT);
                final String database = roseConfig.get(SettingKey.MYSQL_SETTINGS_DATABASE);
                final String username = roseConfig.get(SettingKey.MYSQL_SETTINGS_USERNAME);
                final String password = roseConfig.get(SettingKey.MYSQL_SETTINGS_PASSWORD);
                final boolean useSSL = roseConfig.get(SettingKey.MYSQL_SETTINGS_USE_SSL);
                final int poolSize = roseConfig.get(SettingKey.MYSQL_SETTINGS_POOL_SIZE);
                this.databaseConnector = new MySQLConnector(this.rosePlugin, hostname, port, database, username, password, useSSL, poolSize);
                this.rosePlugin.getLogger().info("Data handler connected using MySQL.");
            }
            else {
                (this.databaseConnector = new SQLiteConnector(this.rosePlugin)).cleanup();
                this.rosePlugin.getLogger().info("Data handler connected using SQLite.");
            }
            this.applyMigrations();
        }
        catch (final Exception ex) {
            this.rosePlugin.getLogger().severe("Fatal error trying to connect to database. Please make sure all your connection settings are correct and try again. Plugin has been disabled.");
            ex.printStackTrace();
            Bukkit.getPluginManager().disablePlugin((Plugin)this.rosePlugin);
        }
    }
    
    @Override
    public void disable() {
        if (this.databaseConnector == null) {
            return;
        }
        long now = System.currentTimeMillis();
        final long deadline = now + 5000L;
        synchronized (this.databaseConnector.getLock()) {
            while (!this.databaseConnector.isFinished() && now < deadline) {
                try {
                    this.databaseConnector.getLock().wait(deadline - now);
                    now = System.currentTimeMillis();
                }
                catch (final InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        this.databaseConnector.closeConnection();
    }
    
    public final boolean isConnected() {
        return this.databaseConnector != null;
    }
    
    @NotNull
    public final DatabaseConnector getDatabaseConnector() {
        if (this.databaseConnector == null) {
            throw new IllegalStateException("A database connection could not be established.");
        }
        return this.databaseConnector;
    }
    
    @NotNull
    public String getTablePrefix() {
        return this.rosePlugin.getDescription().getName().toLowerCase() + '_';
    }
    
    @NotNull
    public abstract List<Supplier<? extends DataMigration>> getDataMigrations();
    
    private void applyMigrations() {
        final List<DataMigration> migrations = this.getDataMigrations().stream().map((Function<? super Object, ?>)Supplier::get).collect((Collector<? super Object, ?, List<DataMigration>>)Collectors.toList());
        final DatabaseConnector databaseConnector = this.getDatabaseConnector();
        databaseConnector.connect(connection -> {
            int currentMigration = -1;
            String query;
            if (databaseConnector instanceof SQLiteConnector) {
                query = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = ?";
            }
            else {
                query = "SHOW TABLES LIKE ?";
            }
            boolean migrationsExist;
            try (final PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, this.getMigrationsTableName());
                migrationsExist = statement.executeQuery().next();
            }
            if (!migrationsExist) {
                final String createTable = "CREATE TABLE " + this.getMigrationsTableName() + " (migration_version INT NOT NULL)";
                try (final PreparedStatement statement2 = connection.prepareStatement(createTable)) {
                    statement2.execute();
                }
                final String insertRow = "INSERT INTO " + this.getMigrationsTableName() + " VALUES (?)";
                try (final PreparedStatement statement3 = connection.prepareStatement(insertRow)) {
                    statement3.setInt(1, -1);
                    statement3.execute();
                }
            }
            else {
                final String selectVersion = "SELECT migration_version FROM " + this.getMigrationsTableName();
                boolean badState = false;
                try (final PreparedStatement statement4 = connection.prepareStatement(selectVersion)) {
                    final ResultSet result = statement4.executeQuery();
                    if (result.next()) {
                        currentMigration = result.getInt("migration_version");
                    }
                    else {
                        badState = true;
                    }
                }
                if (badState) {
                    RoseGardenUtils.getLogger().severe("Database migration table is missing the migration_version row! The database is currently in a bad state due to an unknown issue. Attempting to fix the migration column automatically... please contact the plugin developer for assistance if this does not work.");
                    currentMigration = migrations.stream().mapToInt(DataMigration::getRevision).max().orElse(-1);
                    final String insertRow2 = "INSERT INTO " + this.getMigrationsTableName() + " VALUES (?)";
                    try (final PreparedStatement statement5 = connection.prepareStatement(insertRow2)) {
                        statement5.setInt(1, currentMigration);
                        statement5.execute();
                    }
                }
            }
            final int finalCurrentMigration = currentMigration;
            final List<DataMigration> requiredMigrations = (List<DataMigration>)migrations.stream().filter(x -> x.getRevision() > finalCurrentMigration).sorted(Comparator.comparingInt(DataMigration::getRevision)).collect(Collectors.toList());
            if (!requiredMigrations.isEmpty()) {
                requiredMigrations.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final DataMigration dataMigration = iterator.next();
                    dataMigration.migrate(databaseConnector, connection, this.getTablePrefix());
                }
                final int currentMigration2 = requiredMigrations.stream().mapToInt(DataMigration::getRevision).max().orElse(-1);
                final String updateVersion = "UPDATE " + this.getMigrationsTableName() + " SET migration_version = ?";
                try (final PreparedStatement statement6 = connection.prepareStatement(updateVersion)) {
                    statement6.setInt(1, currentMigration2);
                    statement6.execute();
                }
            }
        });
    }
    
    private String getMigrationsTableName() {
        return this.rosePlugin.getManager(AbstractDataManager.class).getTablePrefix() + "migrations";
    }
    
    public static final class SettingKey
    {
        private static final List<RoseSetting<?>> KEYS;
        public static final RoseSetting<CommentedConfigurationSection> MYSQL_SETTINGS;
        public static final RoseSetting<Boolean> MYSQL_SETTINGS_ENABLED;
        public static final RoseSetting<String> MYSQL_SETTINGS_HOSTNAME;
        public static final RoseSetting<Integer> MYSQL_SETTINGS_PORT;
        public static final RoseSetting<String> MYSQL_SETTINGS_DATABASE;
        public static final RoseSetting<String> MYSQL_SETTINGS_USERNAME;
        public static final RoseSetting<String> MYSQL_SETTINGS_PASSWORD;
        public static final RoseSetting<Boolean> MYSQL_SETTINGS_USE_SSL;
        public static final RoseSetting<Integer> MYSQL_SETTINGS_POOL_SIZE;
        
        private static <T> RoseSetting<T> create(final RoseSetting<T> setting) {
            SettingKey.KEYS.add(setting);
            return setting;
        }
        
        public static List<RoseSetting<?>> getKeys() {
            return Collections.unmodifiableList((List<? extends RoseSetting<?>>)SettingKey.KEYS);
        }
        
        private SettingKey() {
        }
        
        static {
            KEYS = new ArrayList<RoseSetting<?>>();
            MYSQL_SETTINGS = create(RoseSetting.ofSection("mysql-settings", "Settings for if you want to use MySQL for data management"));
            MYSQL_SETTINGS_ENABLED = create((RoseSetting<Boolean>)RoseSetting.of("mysql-settings.enabled", (RoseSettingSerializer<T>)RoseSettingSerializers.BOOLEAN, (T)false, "Enable MySQL", "If false, SQLite will be used instead"));
            MYSQL_SETTINGS_HOSTNAME = create((RoseSetting<String>)RoseSetting.of("mysql-settings.hostname", (RoseSettingSerializer<T>)RoseSettingSerializers.STRING, (T)"127.0.0.1", "MySQL Database Hostname"));
            MYSQL_SETTINGS_PORT = create((RoseSetting<Integer>)RoseSetting.of("mysql-settings.port", (RoseSettingSerializer<T>)RoseSettingSerializers.INTEGER, (T)3306, "MySQL Database Port"));
            MYSQL_SETTINGS_DATABASE = create((RoseSetting<String>)RoseSetting.of("mysql-settings.database-name", (RoseSettingSerializer<T>)RoseSettingSerializers.STRING, (T)"", "MySQL Database Name"));
            MYSQL_SETTINGS_USERNAME = create((RoseSetting<String>)RoseSetting.of("mysql-settings.user-name", (RoseSettingSerializer<T>)RoseSettingSerializers.STRING, (T)"", "MySQL Database User Name"));
            MYSQL_SETTINGS_PASSWORD = create((RoseSetting<String>)RoseSetting.of("mysql-settings.user-password", (RoseSettingSerializer<T>)RoseSettingSerializers.STRING, (T)"", "MySQL Database User Password"));
            MYSQL_SETTINGS_USE_SSL = create((RoseSetting<Boolean>)RoseSetting.of("mysql-settings.use-ssl", (RoseSettingSerializer<T>)RoseSettingSerializers.BOOLEAN, (T)false, "If the database connection should use SSL", "You should enable this if your database supports SSL"));
            MYSQL_SETTINGS_POOL_SIZE = create((RoseSetting<Integer>)RoseSetting.of("mysql-settings.connection-pool-size", (RoseSettingSerializer<T>)RoseSettingSerializers.INTEGER, (T)3, "The number of connections to make to the database"));
        }
    }
}
