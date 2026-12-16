// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.mysql;

import java.sql.Connection;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import pk.ajneb97.PlayerKits;

public class ConexionMySQL
{
    private ConexionHikari connection;
    private String host;
    private String database;
    private String username;
    private String password;
    private int port;
    
    public void setupMySql(final PlayerKits plugin, final FileConfiguration config) {
        try {
            this.host = config.getString("Config.mysql_database.host");
            this.port = Integer.valueOf(config.getString("Config.mysql_database.port"));
            this.database = config.getString("Config.mysql_database.database");
            this.username = config.getString("Config.mysql_database.username");
            this.password = config.getString("Config.mysql_database.password");
            this.connection = new ConexionHikari(this.host, this.port, this.database, this.username, this.password);
            this.connection.getHikari().getConnection();
            MySQL.createTable(plugin);
            Bukkit.getConsoleSender().sendMessage(String.valueOf(PlayerKits.nombrePlugin) + ChatColor.GREEN + "Successfully connected to the Database.");
        }
        catch (final Exception e) {
            Bukkit.getConsoleSender().sendMessage(String.valueOf(PlayerKits.nombrePlugin) + ChatColor.RED + "Error while connecting to the Database.");
        }
    }
    
    public String getDatabase() {
        return this.database;
    }
    
    public Connection getConnection() {
        try {
            return this.connection.getHikari().getConnection();
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
