// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.logger;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.blacklist.event.EventType;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.util.logging.Logger;
import java.sql.Connection;

public class DatabaseHandler implements LoggerHandler
{
    private final String dsn;
    private final String user;
    private final String pass;
    private final String table;
    private final String worldName;
    private Connection conn;
    private final Logger logger;
    
    public DatabaseHandler(final String dsn, final String user, final String pass, final String table, final String worldName, final Logger logger) {
        this.dsn = dsn;
        this.user = user;
        this.pass = pass;
        this.table = table;
        this.worldName = worldName;
        this.logger = logger;
    }
    
    private Connection getConnection() throws SQLException {
        if (this.conn == null || this.conn.isClosed()) {
            this.conn = DriverManager.getConnection(this.dsn, this.user, this.pass);
        }
        return this.conn;
    }
    
    private void logEvent(final EventType eventType, @Nullable final LocalPlayer player, final BlockVector3 pos, final String item, final String comment) {
        try {
            final Connection conn = this.getConnection();
            final PreparedStatement stmt = conn.prepareStatement("INSERT INTO " + this.table + "(event, world, player, x, y, z, item, time, comment) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
            stmt.setString(1, eventType.name());
            stmt.setString(2, this.worldName);
            stmt.setString(3, (player != null) ? player.getName() : "");
            stmt.setInt(4, pos.getBlockX());
            stmt.setInt(5, pos.getBlockY());
            stmt.setInt(6, pos.getBlockZ());
            stmt.setString(7, item);
            stmt.setInt(8, (int)(System.currentTimeMillis() / 1000L));
            stmt.setString(9, comment);
            stmt.executeUpdate();
        }
        catch (final SQLException e) {
            this.logger.log(Level.SEVERE, "Failed to log blacklist event to database: " + e.getMessage());
        }
    }
    
    @Override
    public void logEvent(final BlacklistEvent event, final String comment) {
        this.logEvent(event.getEventType(), event.getPlayer(), event.getLoggedPosition(), event.getTarget().getTypeId(), comment);
    }
    
    @Override
    public void close() {
        try {
            if (this.conn != null && !this.conn.isClosed()) {
                this.conn.close();
            }
        }
        catch (final SQLException ex) {}
    }
}
