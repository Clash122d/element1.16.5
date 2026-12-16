// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import org.yaml.snakeyaml.error.YAMLException;
import com.sk89q.worldguard.domains.DefaultDomain;
import java.util.UUID;
import java.util.Iterator;
import com.google.common.collect.Table;
import com.google.common.collect.HashBasedTable;
import java.util.List;
import com.google.common.collect.ListMultimap;
import com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion;
import java.util.logging.Level;
import com.sk89q.worldedit.math.BlockVector2;
import com.google.common.collect.ArrayListMultimap;
import com.sk89q.worldguard.protection.regions.GlobalProtectedRegion;
import java.sql.ResultSet;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import java.sql.PreparedStatement;
import com.sk89q.worldguard.util.io.Closer;
import java.util.Collection;
import java.util.HashSet;
import com.sk89q.worldguard.protection.managers.storage.RegionDatabaseUtils;
import java.util.Set;
import java.sql.SQLException;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import org.yaml.snakeyaml.Yaml;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Map;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldguard.util.sql.DataSourceConfig;
import java.sql.Connection;
import java.util.logging.Logger;

class DataLoader
{
    private static final Logger log;
    final Connection conn;
    final DataSourceConfig config;
    final int worldId;
    final FlagRegistry flagRegistry;
    private final Map<String, ProtectedRegion> loaded;
    private final Map<ProtectedRegion, String> parentSets;
    private final Yaml yaml;
    
    DataLoader(final SQLRegionDatabase regionStore, final Connection conn, final FlagRegistry flagRegistry) throws SQLException {
        this.loaded = new HashMap<String, ProtectedRegion>();
        this.parentSets = new HashMap<ProtectedRegion, String>();
        this.yaml = SQLRegionDatabase.createYaml();
        Preconditions.checkNotNull((Object)regionStore);
        this.conn = conn;
        this.config = regionStore.getDataSourceConfig();
        this.worldId = regionStore.getWorldId();
        this.flagRegistry = flagRegistry;
    }
    
    public Set<ProtectedRegion> load() throws SQLException {
        this.loadCuboids();
        this.loadPolygons();
        this.loadGlobals();
        this.loadFlags();
        this.loadDomainUsers();
        this.loadDomainGroups();
        RegionDatabaseUtils.relinkParents(this.loaded, this.parentSets);
        return new HashSet<ProtectedRegion>(this.loaded.values());
    }
    
    private void loadCuboids() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT g.min_z, g.min_y, g.min_x,        g.max_z, g.max_y, g.max_x,        r.id, r.priority, p.id AS parent FROM " + this.config.getTablePrefix() + "region_cuboid AS g LEFT JOIN " + this.config.getTablePrefix() + "region AS r           ON (g.region_id = r.id AND g.world_id = r.world_id) LEFT JOIN " + this.config.getTablePrefix() + "region AS p           ON (r.parent = p.id AND r.world_id = p.world_id) WHERE r.world_id = " + this.worldId));
            final ResultSet rs = closer.register(stmt.executeQuery());
            while (rs.next()) {
                final BlockVector3 pt1 = BlockVector3.at(rs.getInt("min_x"), rs.getInt("min_y"), rs.getInt("min_z"));
                final BlockVector3 pt2 = BlockVector3.at(rs.getInt("max_x"), rs.getInt("max_y"), rs.getInt("max_z"));
                final BlockVector3 min = pt1.getMinimum(pt2);
                final BlockVector3 max = pt1.getMaximum(pt2);
                final ProtectedRegion region = new ProtectedCuboidRegion(rs.getString("id"), min, max);
                region.setPriority(rs.getInt("priority"));
                this.loaded.put(rs.getString("id"), region);
                final String parentId = rs.getString("parent");
                if (parentId != null) {
                    this.parentSets.put(region, parentId);
                }
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void loadGlobals() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT r.id, r.priority, p.id AS parent FROM " + this.config.getTablePrefix() + "region AS r LEFT JOIN " + this.config.getTablePrefix() + "region AS p           ON (r.parent = p.id AND r.world_id = p.world_id) WHERE r.type = 'global' AND r.world_id = " + this.worldId));
            final ResultSet rs = closer.register(stmt.executeQuery());
            while (rs.next()) {
                final ProtectedRegion region = new GlobalProtectedRegion(rs.getString("id"));
                region.setPriority(rs.getInt("priority"));
                this.loaded.put(rs.getString("id"), region);
                final String parentId = rs.getString("parent");
                if (parentId != null) {
                    this.parentSets.put(region, parentId);
                }
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void loadPolygons() throws SQLException {
        final ListMultimap<String, BlockVector2> pointsCache = (ListMultimap<String, BlockVector2>)ArrayListMultimap.create();
        Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT region_id, x, z FROM " + this.config.getTablePrefix() + "region_poly2d_point WHERE world_id = " + this.worldId));
            final ResultSet rs = closer.register(stmt.executeQuery());
            while (rs.next()) {
                pointsCache.put((Object)rs.getString("region_id"), (Object)BlockVector2.at(rs.getInt("x"), rs.getInt("z")));
            }
        }
        finally {
            closer.closeQuietly();
        }
        closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT g.min_y, g.max_y, r.id, r.priority, p.id AS parent FROM " + this.config.getTablePrefix() + "region_poly2d AS g LEFT JOIN " + this.config.getTablePrefix() + "region AS r           ON (g.region_id = r.id AND g.world_id = r.world_id) LEFT JOIN " + this.config.getTablePrefix() + "region AS p           ON (r.parent = p.id AND r.world_id = p.world_id) WHERE r.world_id = " + this.worldId));
            final ResultSet rs = closer.register(stmt.executeQuery());
            while (rs.next()) {
                final String id = rs.getString("id");
                final List<BlockVector2> points = pointsCache.get((Object)id);
                if (points.size() < 3) {
                    DataLoader.log.log(Level.WARNING, "Invalid polygonal region '" + id + "': region has " + points.size() + " point(s) (less than the required 3). Skipping this region.");
                }
                else {
                    final Integer minY = rs.getInt("min_y");
                    final Integer maxY = rs.getInt("max_y");
                    final ProtectedRegion region = new ProtectedPolygonalRegion(id, points, minY, maxY);
                    region.setPriority(rs.getInt("priority"));
                    this.loaded.put(id, region);
                    final String parentId = rs.getString("parent");
                    if (parentId == null) {
                        continue;
                    }
                    this.parentSets.put(region, parentId);
                }
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void loadFlags() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT region_id, flag, value FROM " + this.config.getTablePrefix() + "region_flag WHERE world_id = " + this.worldId + " AND region_id IN (SELECT id FROM " + this.config.getTablePrefix() + "region WHERE world_id = " + this.worldId + ")"));
            final ResultSet rs = closer.register(stmt.executeQuery());
            final Table<String, String, Object> data = (Table<String, String, Object>)HashBasedTable.create();
            while (rs.next()) {
                data.put((Object)rs.getString("region_id"), (Object)rs.getString("flag"), this.unmarshalFlagValue(rs.getString("value")));
            }
            for (final Map.Entry<String, Map<String, Object>> entry : data.rowMap().entrySet()) {
                final ProtectedRegion region = this.loaded.get(entry.getKey());
                region.setFlags(this.flagRegistry.unmarshal(entry.getValue(), true));
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void loadDomainUsers() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT p.region_id, u.name, u.uuid, p.owner FROM " + this.config.getTablePrefix() + "region_players AS p LEFT JOIN " + this.config.getTablePrefix() + "user AS u           ON (p.user_id = u.id) WHERE p.world_id = " + this.worldId));
            final ResultSet rs = closer.register(stmt.executeQuery());
            while (rs.next()) {
                final ProtectedRegion region = this.loaded.get(rs.getString("region_id"));
                if (region != null) {
                    DefaultDomain domain;
                    if (rs.getBoolean("owner")) {
                        domain = region.getOwners();
                    }
                    else {
                        domain = region.getMembers();
                    }
                    final String name = rs.getString("name");
                    final String uuid = rs.getString("uuid");
                    if (name != null) {
                        domain.addPlayer(name);
                    }
                    else {
                        if (uuid == null) {
                            continue;
                        }
                        try {
                            domain.addPlayer(UUID.fromString(uuid));
                        }
                        catch (final IllegalArgumentException e) {
                            DataLoader.log.warning("Invalid UUID '" + uuid + "' for region '" + region.getId() + "'");
                        }
                    }
                }
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void loadDomainGroups() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT rg.region_id, g.name, rg.owner FROM `" + this.config.getTablePrefix() + "region_groups` AS rg INNER JOIN `" + this.config.getTablePrefix() + "group` AS g ON (rg.group_id = g.id) AND rg.world_id = " + this.worldId));
            final ResultSet rs = closer.register(stmt.executeQuery());
            while (rs.next()) {
                final ProtectedRegion region = this.loaded.get(rs.getString("region_id"));
                if (region != null) {
                    DefaultDomain domain;
                    if (rs.getBoolean("owner")) {
                        domain = region.getOwners();
                    }
                    else {
                        domain = region.getMembers();
                    }
                    domain.addGroup(rs.getString("name"));
                }
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private Object unmarshalFlagValue(final String rawValue) {
        try {
            return this.yaml.load(rawValue);
        }
        catch (final YAMLException e) {
            return String.valueOf(rawValue);
        }
    }
    
    static {
        log = Logger.getLogger(DataLoader.class.getCanonicalName());
    }
}
