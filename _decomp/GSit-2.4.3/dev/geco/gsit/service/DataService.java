// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.sql.SQLException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.sql.Connection;
import dev.geco.gsit.GSitMain;

public class DataService
{
    protected final int MAX_RETRIES = 3;
    private final GSitMain gSitMain;
    private Connection connection;
    private String type;
    private String host;
    private String port;
    private String database;
    private String user;
    private String password;
    private int retries;
    
    public DataService(final GSitMain gSitMain) {
        this.type = null;
        this.host = null;
        this.port = null;
        this.database = null;
        this.user = null;
        this.password = null;
        this.retries = 0;
        this.gSitMain = gSitMain;
    }
    
    public boolean connect() {
        if (this.isConnected()) {
            return true;
        }
        final File dataFile = new File(this.gSitMain.getDataFolder(), "data/data.yml");
        if (!dataFile.exists()) {
            this.gSitMain.saveResource("data/data.yml", false);
        }
        final FileConfiguration dataConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(dataFile);
        this.type = dataConfig.getString("Database.type", "sqlite").toLowerCase();
        this.host = dataConfig.getString("Database.host", "");
        this.port = dataConfig.getString("Database.port", "");
        this.database = dataConfig.getString("Database.database", "");
        this.user = dataConfig.getString("Database.user", "");
        this.password = dataConfig.getString("Database.password", "");
        return this.reconnect();
    }
    
    public boolean isConnected() {
        try {
            if (this.connection != null && !this.connection.isClosed() && this.connection.isValid(5)) {
                return true;
            }
        }
        catch (final SQLException ex) {}
        return false;
    }
    
    private boolean reconnect() {
        try {
            if (this.type.equals("sqlite")) {
                Class.forName("org.sqlite.JDBC");
            }
            this.connection = this.getConnection(false);
            if (this.connection != null) {
                if (!this.type.equals("sqlite")) {
                    this.connection = this.getConnection(true);
                }
                if (this.connection != null) {
                    this.retries = 0;
                    return true;
                }
            }
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not connect to database!", e);
        }
        if (this.retries == 3) {
            return false;
        }
        ++this.retries;
        return this.reconnect();
    }
    
    private Connection getConnection(final boolean withDatabase) throws SQLException {
        final String type = this.type;
        switch (type) {
            case "mysql": {
                return DriverManager.getConnection("jdbc:mysql://" + this.host + ":" + this.port + (withDatabase ? /* invokedynamic(!) */ProcyonInvokeDynamicHelper_1.invoke(this.database) : "") + "?createDatabaseIfNotExist=true&useUnicode=true", this.user, this.password);
            }
            case "sqlite": {
                return DriverManager.getConnection("jdbc:sqlite:" + new File(this.gSitMain.getDataFolder(), "data/data.db").getPath());
            }
            default: {
                return null;
            }
        }
    }
    
    public void execute(final String query, final Object... parameters) throws SQLException {
        this.ensureConnection();
        try (final PreparedStatement preparedStatement = this.connection.prepareStatement(query)) {
            for (int i = 1; i <= parameters.length; ++i) {
                preparedStatement.setObject(i, parameters[i - 1]);
            }
            preparedStatement.executeUpdate();
        }
    }
    
    public ResultSet executeAndGet(final String query, final Object... parameters) throws SQLException {
        this.ensureConnection();
        final PreparedStatement preparedStatement = this.connection.prepareStatement(query);
        for (int i = 1; i <= parameters.length; ++i) {
            preparedStatement.setObject(i, parameters[i - 1]);
        }
        return preparedStatement.executeQuery();
    }
    
    private void ensureConnection() throws SQLException {
        if (this.isConnected()) {
            return;
        }
        if (this.reconnect()) {
            return;
        }
        if (!this.reconnect()) {
            throw new SQLException("Failed to reconnect to the " + this.type + " database.");
        }
    }
    
    public void close() {
        try {
            if (this.connection != null && !this.connection.isClosed()) {
                this.connection.close();
            }
        }
        catch (final SQLException ex) {}
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_1
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_1.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_1.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_1.LOOKUP;
                try {
                    handle = ((CallSite)StringConcatFactory.makeConcatWithConstants(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "/\u0001")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_1.fence = 1;
                ProcyonInvokeDynamicHelper_1.handle = handle;
                ProcyonInvokeDynamicHelper_1.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(String p0) {
            try {
                return ProcyonInvokeDynamicHelper_1.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
