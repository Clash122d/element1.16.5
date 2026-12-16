// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import java.util.Collection;
import java.util.logging.Level;
import com.sk89q.worldguard.protection.flags.Flag;
import java.util.Map;
import java.sql.SQLException;
import com.google.common.collect.Lists;
import java.sql.PreparedStatement;
import com.sk89q.worldguard.util.io.Closer;
import java.util.Iterator;
import com.sk89q.worldguard.domains.DefaultDomain;
import java.util.ArrayList;
import java.util.HashSet;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.List;
import org.yaml.snakeyaml.Yaml;
import java.util.UUID;
import java.util.Set;
import java.sql.Connection;
import com.sk89q.worldguard.util.sql.DataSourceConfig;
import java.util.logging.Logger;

class RegionUpdater
{
    private static final Logger log;
    private final DataSourceConfig config;
    private final Connection conn;
    private final int worldId;
    private final DomainTableCache domainTableCache;
    private final Set<String> userNames;
    private final Set<UUID> userUuids;
    private final Set<String> groupNames;
    private final Yaml yaml;
    private final List<ProtectedRegion> typesToUpdate;
    private final List<ProtectedRegion> parentsToSet;
    private final List<ProtectedRegion> flagsToReplace;
    private final List<ProtectedRegion> domainsToReplace;
    
    RegionUpdater(final DataUpdater updater) {
        this.userNames = new HashSet<String>();
        this.userUuids = new HashSet<UUID>();
        this.groupNames = new HashSet<String>();
        this.yaml = SQLRegionDatabase.createYaml();
        this.typesToUpdate = new ArrayList<ProtectedRegion>();
        this.parentsToSet = new ArrayList<ProtectedRegion>();
        this.flagsToReplace = new ArrayList<ProtectedRegion>();
        this.domainsToReplace = new ArrayList<ProtectedRegion>();
        this.config = updater.config;
        this.conn = updater.conn;
        this.worldId = updater.worldId;
        this.domainTableCache = updater.domainTableCache;
    }
    
    public void updateRegionType(final ProtectedRegion region) {
        this.typesToUpdate.add(region);
    }
    
    public void updateRegionProperties(final ProtectedRegion region) {
        if (region.getParent() != null) {
            this.parentsToSet.add(region);
        }
        this.flagsToReplace.add(region);
        this.domainsToReplace.add(region);
        this.addDomain(region.getOwners());
        this.addDomain(region.getMembers());
    }
    
    private void addDomain(final DefaultDomain domain) {
        for (final String name : domain.getPlayers()) {
            this.userNames.add(name.toLowerCase());
        }
        for (final UUID uuid : domain.getUniqueIds()) {
            this.userUuids.add(uuid);
        }
        for (final String name : domain.getGroups()) {
            this.groupNames.add(name.toLowerCase());
        }
    }
    
    private void setParents() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("UPDATE " + this.config.getTablePrefix() + "region SET parent = ? WHERE id = ? AND world_id = " + this.worldId));
            for (final List<ProtectedRegion> partition : Lists.partition((List)this.parentsToSet, 100)) {
                for (final ProtectedRegion region : partition) {
                    final ProtectedRegion parent = region.getParent();
                    if (parent != null) {
                        stmt.setString(1, parent.getId());
                        stmt.setString(2, region.getId());
                        stmt.addBatch();
                    }
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void replaceFlags() throws SQLException {
        Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("DELETE FROM " + this.config.getTablePrefix() + "region_flag WHERE region_id = ? AND world_id = " + this.worldId));
            for (final List<ProtectedRegion> partition : Lists.partition((List)this.flagsToReplace, 100)) {
                for (final ProtectedRegion region : partition) {
                    stmt.setString(1, region.getId());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
        closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "region_flag (id, region_id, world_id, flag, value) VALUES (null, ?, " + this.worldId + ", ?, ?)"));
            final StatementBatch batch = new StatementBatch(stmt, 100);
            for (final ProtectedRegion region2 : this.flagsToReplace) {
                for (final Map.Entry<Flag<?>, Object> entry : region2.getFlags().entrySet()) {
                    if (entry.getValue() == null) {
                        continue;
                    }
                    final Object flag = this.marshalFlagValue(entry.getKey(), entry.getValue());
                    stmt.setString(1, region2.getId());
                    stmt.setString(2, entry.getKey().getName());
                    stmt.setObject(3, flag);
                    batch.addBatch();
                }
            }
            batch.executeRemaining();
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void replaceDomainUsers() throws SQLException {
        Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("DELETE FROM " + this.config.getTablePrefix() + "region_players WHERE region_id = ? AND world_id = " + this.worldId));
            for (final List<ProtectedRegion> partition : Lists.partition((List)this.domainsToReplace, 100)) {
                for (final ProtectedRegion region : partition) {
                    stmt.setString(1, region.getId());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
        closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "region_players (region_id, world_id, user_id, owner) VALUES (?, " + this.worldId + ",  ?, ?)"));
            final StatementBatch batch = new StatementBatch(stmt, 100);
            for (final ProtectedRegion region2 : this.domainsToReplace) {
                this.insertDomainUsers(stmt, batch, region2, region2.getMembers(), false);
                this.insertDomainUsers(stmt, batch, region2, region2.getOwners(), true);
            }
            batch.executeRemaining();
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void insertDomainUsers(final PreparedStatement stmt, final StatementBatch batch, final ProtectedRegion region, final DefaultDomain domain, final boolean owner) throws SQLException {
        for (final String name : domain.getPlayers()) {
            final Integer id = this.domainTableCache.getUserNameCache().find(name);
            if (id != null) {
                stmt.setString(1, region.getId());
                stmt.setInt(2, id);
                stmt.setBoolean(3, owner);
                batch.addBatch();
            }
            else {
                RegionUpdater.log.log(Level.WARNING, "Did not find an ID for the user identified as '" + name + "'");
            }
        }
        for (final UUID uuid : domain.getUniqueIds()) {
            final Integer id = this.domainTableCache.getUserUuidCache().find(uuid);
            if (id != null) {
                stmt.setString(1, region.getId());
                stmt.setInt(2, id);
                stmt.setBoolean(3, owner);
                batch.addBatch();
            }
            else {
                RegionUpdater.log.log(Level.WARNING, "Did not find an ID for the user identified by '" + uuid + "'");
            }
        }
    }
    
    private void replaceDomainGroups() throws SQLException {
        Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("DELETE FROM " + this.config.getTablePrefix() + "region_groups WHERE region_id = ? AND world_id = " + this.worldId));
            for (final List<ProtectedRegion> partition : Lists.partition((List)this.domainsToReplace, 100)) {
                for (final ProtectedRegion region : partition) {
                    stmt.setString(1, region.getId());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
        closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("INSERT INTO " + this.config.getTablePrefix() + "region_groups (region_id, world_id, group_id, owner) VALUES (?, " + this.worldId + ",  ?, ?)"));
            final StatementBatch batch = new StatementBatch(stmt, 100);
            for (final ProtectedRegion region2 : this.domainsToReplace) {
                this.insertDomainGroups(stmt, batch, region2, region2.getMembers(), false);
                this.insertDomainGroups(stmt, batch, region2, region2.getOwners(), true);
            }
            batch.executeRemaining();
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    private void insertDomainGroups(final PreparedStatement stmt, final StatementBatch batch, final ProtectedRegion region, final DefaultDomain domain, final boolean owner) throws SQLException {
        for (final String name : domain.getGroups()) {
            final Integer id = this.domainTableCache.getGroupNameCache().find(name);
            if (id != null) {
                stmt.setString(1, region.getId());
                stmt.setInt(2, id);
                stmt.setBoolean(3, owner);
                batch.addBatch();
            }
            else {
                RegionUpdater.log.log(Level.WARNING, "Did not find an ID for the group identified as '" + name + "'");
            }
        }
    }
    
    private void updateRegionTypes() throws SQLException {
        final Closer closer = Closer.create();
        try {
            final PreparedStatement stmt = closer.register(this.conn.prepareStatement("UPDATE " + this.config.getTablePrefix() + "region SET type = ?, priority = ?, parent = NULL WHERE id = ? AND world_id = " + this.worldId));
            for (final List<ProtectedRegion> partition : Lists.partition((List)this.typesToUpdate, 100)) {
                for (final ProtectedRegion region : partition) {
                    stmt.setString(1, SQLRegionDatabase.getRegionTypeName(region));
                    stmt.setInt(2, region.getPriority());
                    stmt.setString(3, region.getId());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        }
        finally {
            closer.closeQuietly();
        }
    }
    
    public void apply() throws SQLException {
        this.domainTableCache.getUserNameCache().fetch(this.userNames);
        this.domainTableCache.getUserUuidCache().fetch(this.userUuids);
        this.domainTableCache.getGroupNameCache().fetch(this.groupNames);
        this.updateRegionTypes();
        this.setParents();
        this.replaceFlags();
        this.replaceDomainUsers();
        this.replaceDomainGroups();
    }
    
    private <V> Object marshalFlagValue(final Flag<V> flag, final Object val) {
        return this.yaml.dump(flag.marshal((V)val));
    }
    
    static {
        log = Logger.getLogger(RegionUpdater.class.getCanonicalName());
    }
}
