// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.backend;

import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;
import me.onlyfire.firefreeze.objects.FreezeHistory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.sql.ResultSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Date;
import java.text.SimpleDateFormat;
import me.onlyfire.firefreeze.enums.EntryType;
import org.bukkit.entity.Player;
import java.sql.PreparedStatement;
import me.onlyfire.firefreeze.utils.Tasks;
import java.io.File;
import me.onlyfire.firefreeze.Firefreeze;
import java.sql.SQLException;
import org.bukkit.Bukkit;
import java.sql.DriverManager;
import java.sql.Connection;

public class SQLConnection
{
    private Connection connection;
    
    public SQLConnection(final String host, final String port, final String user, final String psw, final String database) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        this.connection = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/" + database + "?useUnicode=yes", user, psw);
        Bukkit.getConsoleSender().sendMessage("§a[FireFreeze] MySQL Connection selected!");
        this.createTable();
    }
    
    public SQLConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");
        final File file = new File(String.valueOf(Firefreeze.getInstance().getDataFolder()) + "/database/database.db");
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        this.connection = DriverManager.getConnection("jdbc:sqlite:" + file.getAbsolutePath());
        Bukkit.getConsoleSender().sendMessage("§a[FireFreeze] SQLite Connection selected!");
        new SQLiteDownloader().download();
        this.createTable();
    }
    
    private void createTable() {
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            try {
                st = this.connection.prepareStatement("CREATE TABLE IF NOT EXISTS entries (uuid VARCHAR(50) NOT NULL, player VARCHAR(25) NOT NULL, staff VARCHAR(25) NOT NULL, type VARCHAR(10) NOT NULL, date DATE NOT NULL,timestamp INTEGER NOT NULL DEFAULT 0)");
                st.executeUpdate();
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
            }
            finally {
                this.closeStatement(st);
            }
            PreparedStatement st2 = null;
            try {
                st2 = this.connection.prepareStatement("CREATE TABLE IF NOT EXISTS frozenPlayers (frozen VARCHAR(50) NOT NULL, staff VARCHAR(25) NOT NULL)");
                st2.executeUpdate();
            }
            catch (final SQLException ex2) {
                ex2.printStackTrace();
            }
            finally {
                this.closeStatement(st2);
            }
        });
    }
    
    public void addEntry(final Player player, final String staff, final EntryType type) {
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            try {
                st = this.connection.prepareStatement("INSERT INTO entries (uuid, player, staff, type, date, timestamp) VALUES (?,?,?,?,?,?)");
                st.setString(1, player.getUniqueId().toString());
                st.setString(2, player.getName());
                st.setString(3, staff);
                st.setString(4, type.toName());
                st.setString(5, new SimpleDateFormat(Firefreeze.getInstance().getConfigFile().getString("other_settings.time_set")).format(new Date()));
                st.setLong(6, System.currentTimeMillis());
                st.executeUpdate();
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
            }
            finally {
                this.closeStatement(st);
            }
        });
    }
    
    public Player getWhoFroze(final Player player) {
        final AtomicReference<Player> whoFroze = new AtomicReference<Player>();
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            ResultSet result = null;
            try {
                st = this.connection.prepareStatement("SELECT staff FROM frozenPlayers WHERE frozen = ?");
                st.setString(1, player.getUniqueId().toString());
                result = st.executeQuery();
                if (result.next()) {
                    whoFroze.set(Bukkit.getPlayer(UUID.fromString(result.getString(1))));
                }
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex2) {
                        ex2.printStackTrace();
                    }
                }
            }
            finally {
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex3) {
                        ex3.printStackTrace();
                    }
                }
            }
            return;
        });
        return whoFroze.get();
    }
    
    public Player getFroze(final Player player) {
        final AtomicReference<Player> whoFroze = new AtomicReference<Player>();
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            ResultSet result = null;
            try {
                st = this.connection.prepareStatement("SELECT frozen FROM frozenPlayers WHERE staff = ?");
                st.setString(1, player.getUniqueId().toString());
                result = st.executeQuery();
                if (result.next()) {
                    whoFroze.set(Bukkit.getPlayer(UUID.fromString(result.getString(1))));
                }
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex2) {
                        ex2.printStackTrace();
                    }
                }
            }
            finally {
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex3) {
                        ex3.printStackTrace();
                    }
                }
            }
            return;
        });
        return whoFroze.get();
    }
    
    public void addFreeze(final Player player, final Player staff) {
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            if (!this.isFrozen(player)) {
                try {
                    st = this.connection.prepareStatement("INSERT INTO frozenPlayers (frozen, staff) VALUES (?,?)");
                    st.setString(1, player.getUniqueId().toString());
                    st.setString(2, staff.getUniqueId().toString());
                    st.executeUpdate();
                }
                catch (final SQLException ex) {
                    ex.printStackTrace();
                }
                finally {
                    this.closeStatement(st);
                }
            }
        });
    }
    
    private void closeStatement(final PreparedStatement st) {
        if (st != null) {
            try {
                st.close();
            }
            catch (final SQLException ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    public void removeFreeze(final Player player) {
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            try {
                st = this.connection.prepareStatement("DELETE FROM frozenPlayers WHERE frozen = ?");
                st.setString(1, player.getUniqueId().toString());
                st.executeUpdate();
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
            }
            finally {
                this.closeStatement(st);
            }
        });
    }
    
    public void removeFreezeForced(final Player player) {
        PreparedStatement st = null;
        try {
            st = this.connection.prepareStatement("DELETE FROM frozenPlayers WHERE frozen = ?");
            st.setString(1, player.getUniqueId().toString());
            st.executeUpdate();
        }
        catch (final SQLException ex) {
            ex.printStackTrace();
        }
        finally {
            this.closeStatement(st);
        }
    }
    
    public boolean isFrozen(final Player player) {
        final AtomicBoolean bool = new AtomicBoolean(false);
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            ResultSet result = null;
            try {
                st = this.connection.prepareStatement("SELECT frozen FROM frozenPlayers WHERE frozen = ?");
                st.setString(1, player.getUniqueId().toString());
                result = st.executeQuery();
                bool.set(result.next());
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex2) {
                        ex2.printStackTrace();
                    }
                }
            }
            finally {
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex3) {
                        ex3.printStackTrace();
                    }
                }
            }
            return;
        });
        return bool.get();
    }
    
    public FreezeHistory searchFreezeHistoryFor(final String player) {
        final AtomicReference<FreezeHistory> history = new AtomicReference<FreezeHistory>();
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            ResultSet result = null;
            try {
                st = this.connection.prepareStatement("SELECT * FROM entries WHERE player = ? AND type = ?");
                st.setString(1, player);
                st.setString(2, EntryType.FREEZE.toName());
                final List<String> staffList = new ArrayList<String>();
                final List<String> timeList = new ArrayList<String>();
                result = st.executeQuery();
                while (result.next()) {
                    staffList.add(result.getString("staff"));
                    timeList.add(result.getString("date"));
                }
                history.set(new FreezeHistory(staffList, timeList, player));
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex2) {
                        ex2.printStackTrace();
                    }
                }
            }
            finally {
                this.closeStatement(st);
                if (result != null) {
                    try {
                        result.close();
                    }
                    catch (final SQLException ex3) {
                        ex3.printStackTrace();
                    }
                }
            }
            return;
        });
        return history.get();
    }
    
    public void restoreEntries() {
        Tasks.runAsync(() -> {
            Statement st = null;
            try {
                st = this.connection.createStatement();
                st.executeUpdate("DELETE FROM entries");
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
                if (st != null) {
                    try {
                        st.close();
                    }
                    catch (final SQLException ex2) {
                        ex2.printStackTrace();
                    }
                }
            }
            finally {
                if (st != null) {
                    try {
                        st.close();
                    }
                    catch (final SQLException ex3) {
                        ex3.printStackTrace();
                    }
                }
            }
        });
    }
    
    public void removeEntriesFor(final String player) {
        Tasks.runAsync(() -> {
            PreparedStatement st = null;
            try {
                st = this.connection.prepareStatement("DELETE FROM entries WHERE player = ?");
                st.setString(1, player);
                st.executeUpdate();
            }
            catch (final SQLException ex) {
                ex.printStackTrace();
            }
            finally {
                this.closeStatement(st);
            }
        });
    }
    
    public void close() throws SQLException {
        this.connection.close();
    }
}
