// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.database;

import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.ArrayList;
import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.List;
import java.sql.Connection;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public abstract class Database
{
    private DatabaseType databaseType;
    protected JetsAntiAFKPro instance;
    protected Properties properties;
    
    public Database(final DatabaseType databaseType, final JetsAntiAFKPro instance, final Properties properties) {
        this.instance = instance;
        this.properties = properties;
        this.databaseType = databaseType;
    }
    
    public abstract Connection openConnection();
    
    public abstract boolean isConnectionOpen();
    
    public abstract Connection getConnection();
    
    public abstract boolean closeConnection();
    
    public abstract boolean initialise();
    
    public abstract int queryPlayTime(final String p0);
    
    public List<AFKPlayer> getTop100PlayTimes() {
        final ArrayList list = new ArrayList();
        try {
            final PreparedStatement prepareStatement = this.getConnection().prepareStatement("SELECT * FROM player_afk_data ORDER BY playtime DESC limit 100;");
            final ResultSet executeQuery = prepareStatement.executeQuery();
            if (executeQuery != null) {
                while (executeQuery.next()) {
                    final UUID fromString = UUID.fromString(executeQuery.getString("uuid"));
                    list.add(new AFKPlayer(null, fromString, executeQuery.getInt("playtime"), Bukkit.getOfflinePlayer(fromString)));
                }
            }
            executeQuery.close();
            prepareStatement.close();
            this.closeConnection();
            return list;
        }
        catch (final SQLException | ClassNotFoundException ex) {
            return list;
        }
    }
    
    public abstract void queryVoid(final String p0);
    
    public DatabaseType getDatabaseType() {
        return this.databaseType;
    }
}
