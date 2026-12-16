// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.database.migrations;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.SortedSet;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Collections;
import java.util.UUID;
import org.black_ixx.playerpoints.models.SortedPlayer;
import java.util.TreeSet;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.black_ixx.playerpoints.manager.DataManager;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.libs.rosegarden.database.SQLiteConnector;
import org.black_ixx.playerpoints.libs.rosegarden.database.MySQLConnector;
import java.sql.Connection;
import org.black_ixx.playerpoints.libs.rosegarden.database.DatabaseConnector;
import org.black_ixx.playerpoints.libs.rosegarden.database.DataMigration;

public class _1_Create_Tables extends DataMigration
{
    public _1_Create_Tables() {
        super(1);
    }
    
    @Override
    public void migrate(final DatabaseConnector connector, final Connection connection, final String tablePrefix) throws SQLException {
        final String autoIncrement = (connector instanceof MySQLConnector) ? " AUTO_INCREMENT" : "";
        String query;
        if (connector instanceof SQLiteConnector) {
            query = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = ?";
        }
        else {
            query = "SHOW TABLES LIKE ?";
        }
        boolean exists;
        try (final PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, "playerpoints");
            exists = statement.executeQuery().next();
        }
        if (exists) {
            try (final Statement statement2 = connection.createStatement()) {
                statement2.executeUpdate("ALTER TABLE playerpoints RENAME TO " + tablePrefix + "points");
            }
            catch (final Exception ex) {}
            try (final Statement statement2 = connection.createStatement()) {
                statement2.executeUpdate("ALTER TABLE " + tablePrefix + "points RENAME COLUMN playername TO uuid");
            }
            catch (final Exception ex2) {}
        }
        else {
            try (final Statement statement2 = connection.createStatement()) {
                statement2.executeUpdate("CREATE TABLE " + tablePrefix + "points (id INTEGER PRIMARY KEY" + autoIncrement + ", uuid VARCHAR(36) NOT NULL, points INTEGER NOT NULL, UNIQUE (uuid))");
            }
        }
        final PlayerPoints plugin = PlayerPoints.getInstance();
        final DataManager dataManager = plugin.getManager(DataManager.class);
        final File file = new File(plugin.getDataFolder(), "storage.yml");
        if (!dataManager.doesDataExist() && file.exists() && connector instanceof SQLiteConnector) {
            try {
                final FileConfiguration configuration = (FileConfiguration)YamlConfiguration.loadConfiguration(file);
                ConfigurationSection section = configuration.getConfigurationSection("Points");
                if (section == null) {
                    section = configuration.getConfigurationSection("Players");
                }
                if (section == null) {
                    plugin.getLogger().warning("Malformed storage.yml file.");
                    return;
                }
                final SortedSet<SortedPlayer> data = new TreeSet<SortedPlayer>();
                for (final String uuid : section.getKeys(false)) {
                    data.add(new SortedPlayer(UUID.fromString(uuid), section.getInt(uuid)));
                }
                plugin.getManager(DataManager.class).importData(data, Collections.emptyMap());
                plugin.getLogger().warning("Imported legacy data from storage.yml");
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
}
