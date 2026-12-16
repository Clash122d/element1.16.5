// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.database;

import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import org.bukkit.Bukkit;
import java.io.IOException;
import java.util.logging.Level;
import java.sql.DriverManager;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import java.sql.Connection;
import java.io.File;

public class SQLite extends Database
{
    private final String sqliteDB;
    private File databaseFile;
    private Connection connection;
    public String sqliteCreateTable;
    
    public SQLite(final JetsAntiAFKPro jetsAntiAFKPro, final Properties properties, final String sqliteDB) {
        super(DatabaseType.SQLITE, jetsAntiAFKPro, properties);
        this.sqliteCreateTable = "CREATE TABLE IF NOT EXISTS player_afk_data (`uuid` varchar(32) NOT NULL,`playtime` int(32) NOT NULL,PRIMARY KEY (`uuid`));";
        this.sqliteDB = sqliteDB;
    }
    
    @Override
    public Connection openConnection() {
        return this.connection = DriverManager.getConnection("jdbc:sqlite:" + this.databaseFile);
    }
    
    @Override
    public boolean isConnectionOpen() {
        return this.connection != null && !this.connection.isClosed();
    }
    
    @Override
    public Connection getConnection() {
        if (!this.isConnectionOpen()) {
            return this.openConnection();
        }
        return this.connection;
    }
    
    @Override
    public boolean closeConnection() {
        this.connection.close();
        return false;
    }
    
    @Override
    public boolean initialise() {
        this.databaseFile = new File(super.instance.getDataFolder(), this.sqliteDB + ".db");
        if (!this.databaseFile.exists()) {
            try {
                this.databaseFile.createNewFile();
            }
            catch (final IOException ex) {
                super.instance.getLogger().log(Level.SEVERE, "File write error: " + this.sqliteDB + ".db");
                return false;
            }
        }
        try {
            Class.forName("org.sqlite.JDBC");
            final Statement statement = this.openConnection().createStatement();
            statement.executeUpdate(this.sqliteCreateTable);
            statement.close();
            this.closeConnection();
        }
        catch (final SQLException | ClassNotFoundException ex2) {
            Bukkit.getLogger().log(Level.SEVERE, "JETSANTIAFKPRO >> UNABLE TO WRITE TO SQLITE DATABASE >> PLAYTIME WILL NOT WORK");
            ((Throwable)ex2).printStackTrace();
            return false;
        }
        return true;
    }
    
    @Override
    public synchronized int queryPlayTime(final String s) {
        try {
            final PreparedStatement prepareStatement = this.getConnection().prepareStatement(s);
            final ResultSet executeQuery = prepareStatement.executeQuery();
            int int1 = 0;
            if (executeQuery != null) {
                try {
                    if (executeQuery.next()) {
                        int1 = executeQuery.getInt("playtime");
                    }
                }
                catch (final SQLException | NullPointerException obj) {
                    int1 = -1;
                    Bukkit.getLogger().log(Level.INFO, String.valueOf(obj));
                    Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > FAILED TO QUERY DATABASE");
                }
            }
            executeQuery.close();
            prepareStatement.close();
            this.closeConnection();
            return int1;
        }
        catch (final SQLException obj2) {
            Bukkit.getLogger().log(Level.INFO, String.valueOf(obj2));
            Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > FAILED TO QUERY DATABASE");
            return -1;
        }
    }
    
    @Override
    public synchronized void queryVoid(final String s) {
        try {
            final PreparedStatement prepareStatement = this.getConnection().prepareStatement(s);
            prepareStatement.executeUpdate();
            prepareStatement.close();
            this.closeConnection();
        }
        catch (final SQLException obj) {
            Bukkit.getLogger().log(Level.INFO, String.valueOf(obj));
            Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > FAILED TO QUERY DATABASE");
        }
    }
}
