// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import com.google.common.collect.Lists;
import java.sql.PreparedStatement;
import com.sk89q.worldguard.util.io.Closer;
import com.sk89q.worldguard.protection.regions.GlobalProtectedRegion;
import java.sql.SQLException;
import java.util.ArrayList;
import com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.List;
import java.sql.Connection;
import com.sk89q.worldguard.util.sql.DataSourceConfig;

class RegionInserter
{
    private final DataSourceConfig config;
    private final Connection conn;
    private final int worldId;
    private final List<ProtectedRegion> all;
    private final List<ProtectedCuboidRegion> cuboids;
    private final List<ProtectedPolygonalRegion> polygons;
    
    RegionInserter(final DataUpdater updater) {
        this.all = new ArrayList<ProtectedRegion>();
        this.cuboids = new ArrayList<ProtectedCuboidRegion>();
        this.polygons = new ArrayList<ProtectedPolygonalRegion>();
        this.config = updater.config;
        this.conn = updater.conn;
        this.worldId = updater.worldId;
    }
    
    public void insertRegionType(final ProtectedRegion region) throws SQLException {
        this.all.add(region);
    }
    
    public void insertGeometry(final ProtectedRegion region) throws SQLException {
        if (region instanceof ProtectedCuboidRegion) {
            this.cuboids.add((ProtectedCuboidRegion)region);
        }
        else if (region instanceof ProtectedPolygonalRegion) {
            this.polygons.add((ProtectedPolygonalRegion)region);
        }
        else if (!(region instanceof GlobalProtectedRegion)) {
            throw new IllegalArgumentException("Unknown type of region: " + region.getClass().getName());
        }
    }
    
    private void insertRegionTypes() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "region (id, world_id, type, priority, parent) VALUES (?, ?, ?, ?, NULL)"));
            for (final List<ProtectedRegion> partition : Lists.partition((List)this.all, 100)) {
                for (final ProtectedRegion region : partition) {
                    stmt.setString(1, region.getId());
                    stmt.setInt(2, this.worldId);
                    stmt.setString(3, SQLRegionDatabase.getRegionTypeName(region));
                    stmt.setInt(4, region.getPriority());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void insertCuboids() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "region_cuboid (region_id, world_id, min_z, min_y, min_x, max_z, max_y, max_x ) VALUES (?, " + this.worldId + ", ?, ?, ?, ?, ?, ?)"));
            for (final List<ProtectedCuboidRegion> partition : Lists.partition((List)this.cuboids, 100)) {
                for (final ProtectedCuboidRegion region : partition) {
                    final BlockVector3 min = region.getMinimumPoint();
                    final BlockVector3 max = region.getMaximumPoint();
                    stmt.setString(1, region.getId());
                    stmt.setInt(2, min.getBlockZ());
                    stmt.setInt(3, min.getBlockY());
                    stmt.setInt(4, min.getBlockX());
                    stmt.setInt(5, max.getBlockZ());
                    stmt.setInt(6, max.getBlockY());
                    stmt.setInt(7, max.getBlockX());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void insertPolygons() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "region_poly2d (region_id, world_id, max_y, min_y) VALUES (?, " + this.worldId + ", ?, ?)"));
            for (final List<ProtectedPolygonalRegion> partition : Lists.partition((List)this.polygons, 100)) {
                for (final ProtectedPolygonalRegion region : partition) {
                    stmt.setString(1, region.getId());
                    stmt.setInt(2, region.getMaximumPoint().getBlockY());
                    stmt.setInt(3, region.getMinimumPoint().getBlockY());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void insertPolygonVertices() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "region_poly2d_point(region_id, world_id, z, x) VALUES (?, " + this.worldId + ", ?, ?)"));
            final StatementBatch batch = new StatementBatch(stmt, 100);
            for (final ProtectedPolygonalRegion region : this.polygons) {
                for (final BlockVector2 point : region.getPoints()) {
                    stmt.setString(1, region.getId());
                    stmt.setInt(2, point.getBlockZ());
                    stmt.setInt(3, point.getBlockX());
                    batch.addBatch();
                }
            }
            batch.executeRemaining();
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    public void apply() throws SQLException {
        this.insertRegionTypes();
        this.insertCuboids();
        this.insertPolygons();
        this.insertPolygonVertices();
    }
}
