// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.storage.managers;

import com.dbsoftwares.djp.user.User;
import java.util.logging.Level;
import com.dbsoftwares.djp.DonatorJoinCore;
import java.util.UUID;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.DatabaseMetaData;
import java.sql.Connection;
import java.sql.SQLException;
import be.dieterblancke.configuration.api.ISection;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import com.dbsoftwares.djp.storage.AbstractStorageManager;

public abstract class HikariStorageManager extends AbstractStorageManager
{
    protected HikariConfig config;
    protected HikariDataSource dataSource;
    
    public HikariStorageManager(final StorageType type, final ISection section) {
        super(type);
        (this.config = new HikariConfig()).setDataSourceClassName(this.getDataSourceClass());
        if (type == StorageType.MYSQL) {
            this.config.addDataSourceProperty("serverName", (Object)section.getString("hostname"));
            this.config.addDataSourceProperty("port", (Object)section.getInteger("port"));
            this.config.addDataSourceProperty("databaseName", (Object)section.getString("database"));
            this.config.addDataSourceProperty("user", (Object)section.getString("username"));
            this.config.addDataSourceProperty("password", (Object)section.getString("password"));
            this.config.addDataSourceProperty("useSSL", (Object)section.getBoolean("useSSL"));
            this.config.addDataSourceProperty("cacheServerConfiguration", (Object)"true");
            this.config.addDataSourceProperty("elideSetAutoCommits", (Object)"true");
            this.config.addDataSourceProperty("useServerPrepStmts", (Object)"true");
            this.config.addDataSourceProperty("cacheCallableStmts", (Object)"true");
            this.config.addDataSourceProperty("cachePrepStmts", (Object)"true");
            this.config.addDataSourceProperty("alwaysSendSetIsolation", (Object)"false");
            this.config.addDataSourceProperty("prepStmtCacheSize", (Object)"250");
            this.config.addDataSourceProperty("prepStmtCacheSqlLimit", (Object)"2048");
            this.config.addDataSourceProperty("useLocalSessionState", (Object)"true");
        }
        this.config.setMaximumPoolSize((int)section.getInteger("pool.max-pool-size"));
        this.config.setMinimumIdle((int)section.getInteger("pool.min-idle"));
        this.config.setMaxLifetime(section.getLong("pool.max-lifetime") * 1000L);
        this.config.setConnectionTimeout(section.getLong("pool.connection-timeout") * 1000L);
        this.config.setPoolName("DonatorJoinPlus");
        this.config.setLeakDetectionThreshold(10000L);
        this.config.setConnectionTestQuery("/* DonatorJoinPlus ping */ SELECT 1;");
        this.config.setInitializationFailTimeout(-1L);
    }
    
    protected void setupDataSource() {
        if (this.dataSource == null) {
            this.dataSource = new HikariDataSource(this.config);
        }
        try (final Connection connection = this.getConnection()) {
            final DatabaseMetaData metaData = connection.getMetaData();
            this.initSlotGroupColumn(connection, metaData);
            this.initJoinSoundColumn(connection, metaData);
            this.initLeaveSoundColumn(connection, metaData);
            this.initSoundToggledColumn(connection, metaData);
            this.initFireworkToggledColumn(connection, metaData);
            this.initMessagessMutedColumn(connection, metaData);
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void initSlotGroupColumn(final Connection connection, final DatabaseMetaData metaData) throws SQLException {
        try (final ResultSet rs = metaData.getColumns(null, null, "djp_data", "slotgroup")) {
            if (!rs.next()) {
                try (final PreparedStatement pstmt = connection.prepareStatement("ALTER TABLE djp_data ADD slotgroup VARCHAR(1) NOT NULL DEFAULT 'none';")) {
                    pstmt.execute();
                }
            }
        }
    }
    
    private void initJoinSoundColumn(final Connection connection, final DatabaseMetaData metaData) throws SQLException {
        try (final ResultSet rs = metaData.getColumns(null, null, "djp_data", "joinsound")) {
            if (!rs.next()) {
                try (final PreparedStatement pstmt = connection.prepareStatement("ALTER TABLE djp_data ADD joinsound VARCHAR(1) DEFAULT NULL;")) {
                    pstmt.execute();
                }
            }
        }
    }
    
    private void initLeaveSoundColumn(final Connection connection, final DatabaseMetaData metaData) throws SQLException {
        try (final ResultSet rs = metaData.getColumns(null, null, "djp_data", "leavesound")) {
            if (!rs.next()) {
                try (final PreparedStatement pstmt = connection.prepareStatement("ALTER TABLE djp_data ADD leavesound VARCHAR(1) DEFAULT NULL;")) {
                    pstmt.execute();
                }
            }
        }
    }
    
    private void initSoundToggledColumn(final Connection connection, final DatabaseMetaData metaData) throws SQLException {
        try (final ResultSet rs = metaData.getColumns(null, null, "djp_data", "soundtoggled")) {
            if (!rs.next()) {
                try (final PreparedStatement pstmt = connection.prepareStatement("ALTER TABLE djp_data ADD soundtoggled TINYINT(1) NOT NULL DEFAULT 0;")) {
                    pstmt.execute();
                }
            }
        }
    }
    
    private void initFireworkToggledColumn(final Connection connection, final DatabaseMetaData metaData) throws SQLException {
        try (final ResultSet rs = metaData.getColumns(null, null, "djp_data", "fireworktoggled")) {
            if (!rs.next()) {
                try (final PreparedStatement pstmt = connection.prepareStatement("ALTER TABLE djp_data ADD fireworktoggled TINYINT(1) NOT NULL DEFAULT 0;")) {
                    pstmt.execute();
                }
            }
        }
    }
    
    private void initMessagessMutedColumn(final Connection connection, final DatabaseMetaData metaData) throws SQLException {
        try (final ResultSet rs = metaData.getColumns(null, null, "djp_data", "messagesmuted")) {
            if (!rs.next()) {
                try (final PreparedStatement pstmt = connection.prepareStatement("ALTER TABLE djp_data ADD messagesmuted TINYINT(1) NOT NULL DEFAULT 0;")) {
                    pstmt.execute();
                }
            }
        }
    }
    
    protected abstract String getDataSourceClass();
    
    @Override
    public void close() {
        this.dataSource.close();
    }
    
    @Override
    public boolean exists(final UUID uuid) {
        boolean exists = false;
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("SELECT toggled FROM djp_data WHERE uuid = ?;")) {
            pstmt.setString(1, uuid.toString());
            try (final ResultSet rs = pstmt.executeQuery()) {
                exists = rs.next();
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
        return exists;
    }
    
    @Override
    public boolean isToggled(final UUID uuid) {
        boolean toggled = false;
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("SELECT toggled FROM djp_data WHERE uuid = ? AND toggled = ?;")) {
            pstmt.setString(1, uuid.toString());
            pstmt.setBoolean(2, true);
            try (final ResultSet rs = pstmt.executeQuery()) {
                toggled = rs.next();
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
        return toggled;
    }
    
    @Override
    public void toggle(final UUID uuid, final boolean toggled) {
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("UPDATE djp_data SET toggled = ? WHERE uuid = ?;")) {
            pstmt.setBoolean(1, toggled);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public String getSlotGroup(final UUID uuid) {
        String slotGroup = "none";
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("SELECT slotgroup FROM djp_data WHERE uuid = ?;")) {
            pstmt.setString(1, uuid.toString());
            try (final ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    slotGroup = rs.getString("slotgroup");
                }
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
        return slotGroup;
    }
    
    @Override
    public void setSlotGroup(final UUID uuid, final String slotGroup) {
        final boolean exists = this.exists(uuid);
        try (final Connection connection = this.getConnection()) {
            if (exists) {
                try (final PreparedStatement pstmt = connection.prepareStatement("UPDATE djp_data SET slotgroup = ? WHERE uuid = ?;")) {
                    pstmt.setString(1, slotGroup);
                    pstmt.setString(2, uuid.toString());
                    pstmt.executeUpdate();
                }
            }
            else {
                try (final PreparedStatement pstmt = connection.prepareStatement("INSERT INTO djp_data(uuid, slotgroup) VALUES (?, ?);")) {
                    pstmt.setString(1, uuid.toString());
                    pstmt.setString(2, slotGroup);
                    pstmt.executeUpdate();
                }
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public void setJoinSound(final UUID uuid, final String sound) {
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("UPDATE djp_data SET joinsound = ? WHERE uuid = ?;")) {
            pstmt.setString(1, sound);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public void setLeaveSound(final UUID uuid, final String sound) {
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("UPDATE djp_data SET leavesound = ? WHERE uuid = ?;")) {
            pstmt.setString(1, sound);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public void toggleSound(final UUID uuid, final boolean toggled) {
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("UPDATE djp_data SET soundtoggled = ? WHERE uuid = ?;")) {
            pstmt.setBoolean(1, toggled);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public void toggleFirework(final UUID uuid, final boolean toggled) {
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("UPDATE djp_data SET fireworktoggled = ? WHERE uuid = ?;")) {
            pstmt.setBoolean(1, toggled);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public void toggleMessagesMuted(final UUID uuid, final boolean toggled) {
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("UPDATE djp_data SET messagesmuted = ? WHERE uuid = ?;")) {
            pstmt.setBoolean(1, toggled);
            pstmt.setString(2, uuid.toString());
            pstmt.executeUpdate();
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public boolean isSoundToggled(final UUID uuid) {
        boolean toggled = false;
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("SELECT soundtoggled FROM djp_data WHERE uuid = ? AND soundtoggled = ?;")) {
            pstmt.setString(1, uuid.toString());
            pstmt.setBoolean(2, true);
            try (final ResultSet rs = pstmt.executeQuery()) {
                toggled = rs.next();
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
        return toggled;
    }
    
    @Override
    public boolean isFireworkToggled(final UUID uuid) {
        boolean toggled = false;
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("SELECT fireworktoggled FROM djp_data WHERE uuid = ? AND fireworktoggled = ?;")) {
            pstmt.setString(1, uuid.toString());
            pstmt.setBoolean(2, true);
            try (final ResultSet rs = pstmt.executeQuery()) {
                toggled = rs.next();
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
        return toggled;
    }
    
    @Override
    public boolean isMessagesMuted(final UUID uuid) {
        boolean toggled = false;
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("SELECT messagesmuted FROM djp_data WHERE uuid = ? AND messagesmuted = ?;")) {
            pstmt.setString(1, uuid.toString());
            pstmt.setBoolean(2, true);
            try (final ResultSet rs = pstmt.executeQuery()) {
                toggled = rs.next();
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
        return toggled;
    }
    
    @Override
    public User getUser(final UUID uuid) {
        if (!this.exists(uuid)) {
            this.createUser(uuid);
            return new User(uuid);
        }
        User user = null;
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("SELECT * FROM djp_data WHERE uuid = ?;")) {
            pstmt.setString(1, uuid.toString());
            try (final ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = new User(uuid, rs.getBoolean("toggled"), rs.getString("slotgroup"), rs.getString("joinsound"), rs.getString("leavesound"), rs.getBoolean("soundtoggled"), rs.getBoolean("fireworktoggled"), rs.getBoolean("messagesmuted"));
                }
            }
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
        return (user == null) ? new User(uuid) : user;
    }
    
    private void createUser(final UUID uuid) {
        try (final Connection connection = this.getConnection();
             final PreparedStatement pstmt = connection.prepareStatement("INSERT INTO djp_data(uuid) VALUES (?);")) {
            pstmt.setString(1, uuid.toString());
            pstmt.executeUpdate();
        }
        catch (final SQLException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HikariStorageManager)) {
            return false;
        }
        final HikariStorageManager other = (HikariStorageManager)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Object this$config = this.getConfig();
        final Object other$config = other.getConfig();
        Label_0075: {
            if (this$config == null) {
                if (other$config == null) {
                    break Label_0075;
                }
            }
            else if (this$config.equals(other$config)) {
                break Label_0075;
            }
            return false;
        }
        final Object this$dataSource = this.getDataSource();
        final Object other$dataSource = other.getDataSource();
        if (this$dataSource == null) {
            if (other$dataSource == null) {
                return true;
            }
        }
        else if (this$dataSource.equals(other$dataSource)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof HikariStorageManager;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $config = this.getConfig();
        result = result * 59 + (($config == null) ? 43 : $config.hashCode());
        final Object $dataSource = this.getDataSource();
        result = result * 59 + (($dataSource == null) ? 43 : $dataSource.hashCode());
        return result;
    }
    
    public HikariConfig getConfig() {
        return this.config;
    }
    
    public HikariDataSource getDataSource() {
        return this.dataSource;
    }
    
    public void setConfig(final HikariConfig config) {
        this.config = config;
    }
    
    public void setDataSource(final HikariDataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    @Override
    public String toString() {
        return "HikariStorageManager(config=" + this.getConfig() + ", dataSource=" + this.getDataSource();
    }
}
