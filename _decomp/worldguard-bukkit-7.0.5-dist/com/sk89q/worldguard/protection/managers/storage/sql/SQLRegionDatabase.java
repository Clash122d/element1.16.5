// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import com.sk89q.worldguard.protection.managers.storage.DifferenceSaveException;
import com.sk89q.worldguard.protection.managers.RegionDifference;
import java.util.Set;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import org.yaml.snakeyaml.constructor.BaseConstructor;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.representer.Representer;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import com.sk89q.worldguard.protection.regions.GlobalProtectedRegion;
import com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import com.sk89q.worldguard.util.io.Closer;
import java.sql.SQLException;
import com.sk89q.worldguard.protection.managers.storage.StorageException;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.util.sql.DataSourceConfig;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabase;

class SQLRegionDatabase implements RegionDatabase
{
    private final String worldName;
    private final DataSourceConfig config;
    private final SQLDriver driver;
    private int worldId;
    private boolean initialized;
    
    SQLRegionDatabase(final SQLDriver driver, final String worldName) {
        this.initialized = false;
        Preconditions.checkNotNull((Object)driver);
        Preconditions.checkNotNull((Object)worldName);
        this.config = driver.getConfig();
        this.worldName = worldName;
        this.driver = driver;
    }
    
    @Override
    public String getName() {
        return this.worldName;
    }
    
    private synchronized void initialize() throws StorageException {
        if (!this.initialized) {
            this.driver.initialize();
            try {
                this.worldId = this.chooseWorldId(this.worldName);
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to choose the ID for this world", e);
            }
            this.initialized = true;
        }
    }
    
    private int chooseWorldId(final String worldName) throws SQLException {
        final Closer closer = Closer.create();
        try {
            final Connection conn = closer.register(this.getConnection());
            final PreparedStatement stmt = closer.register(conn.prepareStatement("SELECT id FROM " + this.config.getTablePrefix() + "world WHERE name = ? LIMIT 0, 1"));
            stmt.setString(1, worldName);
            final ResultSet worldResult = closer.register(stmt.executeQuery());
            if (worldResult.next()) {
                return worldResult.getInt("id");
            }
            final PreparedStatement stmt2 = closer.register(conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "world  (id, name) VALUES (null, ?)", 1));
            stmt2.setString(1, worldName);
            stmt2.execute();
            final ResultSet generatedKeys = stmt2.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
            throw new SQLException("Expected result, got none");
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private Connection getConnection() throws SQLException {
        return this.driver.getConnection();
    }
    
    public DataSourceConfig getDataSourceConfig() {
        return this.config;
    }
    
    public int getWorldId() {
        return this.worldId;
    }
    
    static String getRegionTypeName(final ProtectedRegion region) {
        if (region instanceof ProtectedCuboidRegion) {
            return "cuboid";
        }
        if (region instanceof ProtectedPolygonalRegion) {
            return "poly2d";
        }
        if (region instanceof GlobalProtectedRegion) {
            return "global";
        }
        throw new IllegalArgumentException("Unexpected region type: " + region.getClass().getName());
    }
    
    static Yaml createYaml() {
        final DumperOptions options = new DumperOptions();
        options.setIndent(2);
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.FLOW);
        final Representer representer = new Representer();
        representer.setDefaultFlowStyle(DumperOptions.FlowStyle.FLOW);
        return new Yaml((BaseConstructor)new SafeConstructor(), new Representer(), options);
    }
    
    @Override
    public Set<ProtectedRegion> loadAll(final FlagRegistry flagRegistry) throws StorageException {
        this.initialize();
        final Closer closer = Closer.create();
        try {
            DataLoader loader;
            try {
                loader = new DataLoader(this, closer.register(this.getConnection()), flagRegistry);
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to get a connection to the database", e);
            }
            try {
                return loader.load();
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to save the region data to the database", e);
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    @Override
    public void saveAll(final Set<ProtectedRegion> regions) throws StorageException {
        Preconditions.checkNotNull((Object)regions);
        this.initialize();
        final Closer closer = Closer.create();
        try {
            DataUpdater updater;
            try {
                updater = new DataUpdater(this, closer.register(this.getConnection()));
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to get a connection to the database", e);
            }
            try {
                updater.saveAll(regions);
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to save the region data to the database", e);
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    @Override
    public void saveChanges(final RegionDifference difference) throws DifferenceSaveException, StorageException {
        Preconditions.checkNotNull((Object)difference);
        this.initialize();
        final Closer closer = Closer.create();
        try {
            DataUpdater updater;
            try {
                updater = new DataUpdater(this, closer.register(this.getConnection()));
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to get a connection to the database", e);
            }
            try {
                updater.saveChanges(difference.getChanged(), difference.getRemoved());
            }
            catch (final SQLException e) {
                throw new StorageException("Failed to save the region data to the database", e);
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
}
