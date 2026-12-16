// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import java.sql.ResultSet;
import java.sql.PreparedStatement;
import com.sk89q.worldguard.util.io.Closer;
import java.util.HashMap;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import java.sql.SQLException;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.util.sql.DataSourceConfig;
import java.sql.Connection;

class DataUpdater
{
    final Connection conn;
    final DataSourceConfig config;
    final int worldId;
    final DomainTableCache domainTableCache;
    
    DataUpdater(final SQLRegionDatabase regionStore, final Connection conn) throws SQLException {
        Preconditions.checkNotNull((Object)regionStore);
        this.conn = conn;
        this.config = regionStore.getDataSourceConfig();
        this.worldId = regionStore.getWorldId();
        this.domainTableCache = new DomainTableCache(this.config, conn);
    }
    
    public void saveAll(final Set<ProtectedRegion> regions) throws SQLException {
        this.executeSave(regions, null);
    }
    
    public void saveChanges(final Set<ProtectedRegion> changed, final Set<ProtectedRegion> removed) throws SQLException {
        this.executeSave(changed, removed);
    }
    
    private void executeSave(final Set<ProtectedRegion> toUpdate, @Nullable final Set<ProtectedRegion> toRemove) throws SQLException {
        final Map<String, String> existing = this.getExistingRegions();
        try {
            this.conn.setAutoCommit(false);
            final RegionUpdater updater = new RegionUpdater(this);
            final RegionInserter inserter = new RegionInserter(this);
            final RegionRemover remover = new RegionRemover(this);
            for (final ProtectedRegion region : toUpdate) {
                if (toRemove != null && toRemove.contains(region)) {
                    continue;
                }
                final String currentType = existing.get(region.getId());
                if (currentType != null) {
                    existing.remove(region.getId());
                    updater.updateRegionType(region);
                    remover.removeGeometry(region, currentType);
                }
                else {
                    inserter.insertRegionType(region);
                }
                inserter.insertGeometry(region);
                updater.updateRegionProperties(region);
            }
            if (toRemove != null) {
                final List<String> removeNames = new ArrayList<String>();
                for (final ProtectedRegion region2 : toRemove) {
                    removeNames.add(region2.getId());
                }
                remover.removeRegionsEntirely(removeNames);
            }
            else {
                remover.removeRegionsEntirely(existing.keySet());
            }
            remover.apply();
            inserter.apply();
            updater.apply();
            this.conn.commit();
        }
        catch (final SQLException e) {
            this.conn.rollback();
            throw e;
        }
        catch (final RuntimeException e2) {
            this.conn.rollback();
            throw e2;
        }
        finally {
            this.conn.setAutoCommit(true);
        }
    }
    
    private Map<String, String> getExistingRegions() throws SQLException {
        final Map<String, String> existing = new HashMap<String, String>();
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("SELECT id, type FROM " + this.config.getTablePrefix() + "region WHERE world_id = " + this.worldId));
            final ResultSet resultSet = closer.register(stmt.executeQuery());
            while (resultSet.next()) {
                existing.put(resultSet.getString("id"), resultSet.getString("type"));
            }
            return existing;
        }
        finally {
            closer.closeQuietly();
        }
    }
}
