// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.database;

import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import java.sql.SQLException;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import java.sql.Connection;
import me.jet315.antiafkpro.libs.com.zaxxer.hikari.HikariDataSource;

public class MySQL extends Database
{
    private final String user;
    private final String database;
    private final String password;
    private final String port;
    private final String hostname;
    private HikariDataSource hikari;
    private Connection connection;
    
    public MySQL(final JetsAntiAFKPro jetsAntiAFKPro, final Properties properties, final String hostname, final String port, final String database, final String user, final String password) {
        super(DatabaseType.MYSQL, jetsAntiAFKPro, properties);
        this.hostname = hostname;
        this.port = port;
        this.database = database;
        this.user = user;
        this.password = password;
        this.connection = null;
    }
    
    @Override
    public Connection openConnection() {
        return this.connection = this.hikari.getConnection();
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
        try {
            if (this.isConnectionOpen()) {
                this.connection.close();
            }
        }
        catch (final SQLException ex) {
            return false;
        }
        return true;
    }
    
    @Override
    public boolean initialise() {
        (this.hikari = new HikariDataSource()).setJdbcUrl("jdbc:mysql://" + this.hostname + ":" + this.port + "/" + this.database);
        this.hikari.addDataSourceProperty("user", this.user);
        this.hikari.addDataSourceProperty("password", this.password);
        this.hikari.addDataSourceProperty("useSSL", this.properties.isMySQLSSL() ? "yes" : "no");
        try (final Connection connection = this.hikari.getConnection();
             final Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS player_afk_data(uuid CHAR(36), playtime int,PRIMARY KEY (`uuid`));");
            statement.close();
            connection.close();
        }
        catch (final SQLException ex) {
            ex.printStackTrace();
            Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > MySQL error >  " + ex.getMessage());
        }
        return false;
    }
    
    @Override
    public int queryPlayTime(final String s) {
        try {
            Thread.sleep(400L);
            final PreparedStatement prepareStatement = this.getConnection().prepareStatement(s);
            final ResultSet executeQuery = prepareStatement.executeQuery();
            int int1 = 0;
            if (executeQuery != null) {
                try {
                    if (executeQuery.next()) {
                        int1 = executeQuery.getInt("playtime");
                    }
                }
                catch (final SQLException | NullPointerException ex) {
                    int1 = -1;
                    Bukkit.getLogger().log(Level.INFO, "Error - " + ((Throwable)ex).getMessage());
                    Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > FAILED TO QUERY DATABASE");
                }
            }
            executeQuery.close();
            prepareStatement.close();
            this.closeConnection();
            return int1;
        }
        catch (final SQLException | InterruptedException ex2) {
            Bukkit.getLogger().log(Level.INFO, "Error - " + ((Throwable)ex2).getMessage());
            Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > FAILED TO QUERY DATABASE");
            return -1;
        }
    }
    
    @Override
    public void queryVoid(final String s) {
        try {
            final PreparedStatement prepareStatement = this.getConnection().prepareStatement(s);
            prepareStatement.executeUpdate();
            prepareStatement.close();
            this.closeConnection();
        }
        catch (final SQLException ex) {
            Bukkit.getLogger().log(Level.INFO, "Error - " + ex.getMessage());
            Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > FAILED TO QUERY DATABASE");
        }
    }
}
