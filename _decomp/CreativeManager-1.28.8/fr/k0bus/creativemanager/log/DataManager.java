// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.log;

import org.bukkit.OfflinePlayer;
import java.sql.ResultSet;
import java.util.UUID;
import java.sql.Statement;
import java.sql.DriverManager;
import java.io.IOException;
import java.io.File;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import java.util.Map;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.Location;
import java.util.HashMap;
import java.sql.Connection;

public class DataManager
{
    Connection conn;
    final String dbname;
    final HashMap<Location, BlockLog> blockLogHashMap;
    final CreativeManager plugin;
    
    public DataManager(final String dbname, final CreativeManager plugin) {
        this.blockLogHashMap = new HashMap<Location, BlockLog>();
        this.dbname = dbname;
        this.plugin = plugin;
        this.conn = this.startConnection();
        this.init();
        this.load();
    }
    
    public BlockLog getBlockFrom(final Location location) {
        return this.blockLogHashMap.get(location);
    }
    
    public void moveBlock(final Location from, final Location to) {
        if (this.blockLogHashMap.containsKey(from)) {
            final BlockLog blockLog = this.blockLogHashMap.get(from);
            blockLog.setLocation(to);
            this.blockLogHashMap.put(to, blockLog);
            this.blockLogHashMap.remove(from);
        }
    }
    
    public void removeBlock(final Location location) {
        final BlockLog blockLog = this.blockLogHashMap.get(location);
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> this.delete(blockLog));
        this.blockLogHashMap.remove(location);
    }
    
    public void addBlock(final BlockLog log) {
        this.blockLogHashMap.put(log.getLocation(), log);
    }
    
    public void save() {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            int n = 0;
            final HashMap<Location, BlockLog> cloned = new HashMap<Location, BlockLog>(this.blockLogHashMap);
            cloned.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final BlockLog log = iterator.next();
                if (log.isSaved()) {
                    continue;
                }
                else {
                    this.save(log);
                    ++n;
                }
            }
            if (CreativeManager.getSettings().getBoolean("save-log") && n > 0) {
                K0busCore.getLog().log("&2Log saved to database ! &7[" + n + "]");
            }
        });
    }
    
    public void saveSync() {
        int n = 0;
        final ConcurrentHashMap<Location, BlockLog> cloned = new ConcurrentHashMap<Location, BlockLog>(this.blockLogHashMap);
        for (final Map.Entry<Location, BlockLog> val : cloned.entrySet()) {
            if (val.getValue().isSaved()) {
                continue;
            }
            this.save(val.getValue());
            ++n;
        }
        if (n > 0) {
            K0busCore.getLog().log("&2Log saved to database ! &7[" + n + "]");
        }
    }
    
    public void delete(final BlockLog log) {
        try {
            final PreparedStatement ps = this.conn.prepareStatement("DELETE FROM block_log WHERE uuid=?");
            ps.setString(1, log.getUuid().toString());
            ps.executeUpdate();
            ps.close();
        }
        catch (final SQLException ex) {
            Bukkit.getLogger().log(Level.SEVERE, "Unable to retrieve connection", ex);
        }
    }
    
    public void save(final BlockLog log) {
        if (log.getLocation().getWorld() == null) {
            this.delete(log);
            return;
        }
        PreparedStatement ps = null;
        try {
            ps = this.conn.prepareStatement("REPLACE INTO block_log (uuid,world,x,y, z, player) VALUES(?,?,?,?,?,?)");
            ps.setString(1, log.getUuid().toString());
            ps.setString(2, log.getLocation().getWorld().getName());
            ps.setInt(3, log.getLocation().getBlockX());
            ps.setInt(4, log.getLocation().getBlockY());
            ps.setInt(5, log.getLocation().getBlockZ());
            ps.setString(6, log.getPlayer().getUniqueId().toString());
            ps.executeUpdate();
            if (this.blockLogHashMap.containsKey(log.getLocation())) {
                this.blockLogHashMap.get(log.getLocation()).setSaved(true);
            }
        }
        catch (final SQLException ex) {
            Bukkit.getLogger().log(Level.SEVERE, ex.toString());
            try {
                if (ps != null) {
                    ps.close();
                }
            }
            catch (final SQLException ex) {
                Bukkit.getLogger().log(Level.SEVERE, ex.toString());
            }
        }
        finally {
            try {
                if (ps != null) {
                    ps.close();
                }
            }
            catch (final SQLException ex2) {
                Bukkit.getLogger().log(Level.SEVERE, ex2.toString());
            }
        }
    }
    
    public Connection startConnection() {
        if (this.conn != null) {
            return this.conn;
        }
        final File dataFolder = new File(this.plugin.getDataFolder(), this.dbname + ".db");
        if (!dataFolder.exists()) {
            try {
                dataFolder.createNewFile();
            }
            catch (final IOException e) {
                Bukkit.getLogger().log(Level.SEVERE, "File write error: " + this.dbname + ".db");
            }
        }
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection("jdbc:sqlite:" + dataFolder);
        }
        catch (final SQLException ex) {
            Bukkit.getLogger().log(Level.SEVERE, "SQLite exception on initialize");
            Bukkit.getLogger().log(Level.SEVERE, ex.toString());
        }
        catch (final ClassNotFoundException ex2) {
            Bukkit.getLogger().log(Level.SEVERE, "You need the SQLite JBDC library. Google it. Put it in /lib folder.");
        }
        return null;
    }
    
    public void init() {
        try {
            this.conn = this.startConnection();
            final Statement s = this.conn.createStatement();
            s.executeUpdate("CREATE TABLE IF NOT EXISTS block_log (`uuid` text NOT NULL,`world` text NOT NULL,`x` int NOT NULL,`y` int NOT NULL,`z` int NOT NULL,`player` text NOT NULL,PRIMARY KEY(`uuid`));");
            s.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void load() {
        try {
            final PreparedStatement ps = this.conn.prepareStatement("SELECT * FROM block_log");
            final ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                final OfflinePlayer player = Bukkit.getOfflinePlayer(UUID.fromString(rs.getString("player")));
                final Location location = new Location(Bukkit.getWorld(rs.getString("world")), (double)rs.getInt("x"), (double)rs.getInt("y"), (double)rs.getInt("z"));
                final UUID uuid = UUID.fromString(rs.getString("uuid"));
                final BlockLog loaded = new BlockLog(location, player, uuid);
                loaded.setSaved(true);
                this.blockLogHashMap.put(location, loaded);
            }
            ps.close();
            rs.close();
        }
        catch (final SQLException ex) {
            Bukkit.getLogger().log(Level.SEVERE, "Unable to retrieve connection", ex);
        }
    }
    
    public HashMap<Location, BlockLog> getBlockLogHashMap() {
        return this.blockLogHashMap;
    }
}
