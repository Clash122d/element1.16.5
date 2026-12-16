// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import java.sql.SQLException;
import java.util.Iterator;
import java.sql.PreparedStatement;
import com.sk89q.worldguard.util.io.Closer;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import com.sk89q.worldguard.util.sql.DataSourceConfig;

class RegionRemover
{
    private final DataSourceConfig config;
    private final Connection conn;
    private final int worldId;
    private final List<String> regionQueue;
    private final List<String> cuboidGeometryQueue;
    private final List<String> polygonGeometryQueue;
    
    RegionRemover(final DataUpdater updater) {
        this.regionQueue = new ArrayList<String>();
        this.cuboidGeometryQueue = new ArrayList<String>();
        this.polygonGeometryQueue = new ArrayList<String>();
        this.config = updater.config;
        this.conn = updater.conn;
        this.worldId = updater.worldId;
    }
    
    public void removeRegionsEntirely(final Collection<String> names) {
        this.regionQueue.addAll(names);
    }
    
    public void removeGeometry(final ProtectedRegion region, final String currentType) {
        if (currentType.equals("cuboid")) {
            this.cuboidGeometryQueue.add(region.getId());
        }
        else if (currentType.equals("poly2d")) {
            this.polygonGeometryQueue.add(region.getId());
        }
        else if (!currentType.equals("global")) {
            throw new RuntimeException("Unknown type of region in the database: " + currentType);
        }
    }
    
    private void removeRows(final Collection<String> names, final String table, final String field) throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("DELETE FROM " + this.config.getTablePrefix() + table + " WHERE " + field + " = ? AND world_id = " + this.worldId));
            final StatementBatch batch = new StatementBatch(stmt, 100);
            for (final String name : names) {
                stmt.setString(1, name);
                batch.addBatch();
            }
            batch.executeRemaining();
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    public void apply() throws SQLException {
        this.removeRows(this.regionQueue, "region", "id");
        this.removeRows(this.cuboidGeometryQueue, "region_cuboid", "region_id");
        this.removeRows(this.polygonGeometryQueue, "region_poly2d", "region_id");
    }
}
