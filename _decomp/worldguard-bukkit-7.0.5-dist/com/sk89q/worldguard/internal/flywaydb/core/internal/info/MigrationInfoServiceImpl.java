// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.info;

import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationState;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationInfo;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashSet;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationType;
import java.util.TreeMap;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.AppliedMigration;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.ResolvedMigration;
import java.util.Collection;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;
import com.sk89q.worldguard.internal.flywaydb.core.internal.metadatatable.MetaDataTable;
import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.MigrationResolver;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationInfoService;

public class MigrationInfoServiceImpl implements MigrationInfoService
{
    private final MigrationResolver migrationResolver;
    private final MetaDataTable metaDataTable;
    private final MigrationVersion target;
    private boolean outOfOrder;
    private final boolean pending;
    private List<MigrationInfoImpl> migrationInfos;
    
    public MigrationInfoServiceImpl(final MigrationResolver migrationResolver, final MetaDataTable metaDataTable, final MigrationVersion target, final boolean outOfOrder, final boolean pending) {
        this.migrationResolver = migrationResolver;
        this.metaDataTable = metaDataTable;
        this.target = target;
        this.outOfOrder = outOfOrder;
        this.pending = pending;
    }
    
    public void refresh() {
        final Collection<ResolvedMigration> availableMigrations = this.migrationResolver.resolveMigrations();
        final List<AppliedMigration> appliedMigrations = this.metaDataTable.allAppliedMigrations();
        this.migrationInfos = this.mergeAvailableAndAppliedMigrations(availableMigrations, appliedMigrations);
    }
    
    List<MigrationInfoImpl> mergeAvailableAndAppliedMigrations(final Collection<ResolvedMigration> resolvedMigrations, final List<AppliedMigration> appliedMigrations) {
        final MigrationInfoContext context = new MigrationInfoContext();
        context.outOfOrder = this.outOfOrder;
        context.pending = this.pending;
        context.target = this.target;
        final Map<MigrationVersion, ResolvedMigration> resolvedMigrationsMap = new TreeMap<MigrationVersion, ResolvedMigration>();
        for (final ResolvedMigration resolvedMigration : resolvedMigrations) {
            final MigrationVersion version = resolvedMigration.getVersion();
            if (version.compareTo(context.lastResolved) > 0) {
                context.lastResolved = version;
            }
            resolvedMigrationsMap.put(version, resolvedMigration);
        }
        final Map<MigrationVersion, AppliedMigration> appliedMigrationsMap = new TreeMap<MigrationVersion, AppliedMigration>();
        for (final AppliedMigration appliedMigration : appliedMigrations) {
            final MigrationVersion version2 = appliedMigration.getVersion();
            if (version2.compareTo(context.lastApplied) > 0) {
                context.lastApplied = version2;
            }
            if (appliedMigration.getType() == MigrationType.SCHEMA) {
                context.schema = version2;
            }
            if (appliedMigration.getType() == MigrationType.INIT) {
                context.init = version2;
            }
            appliedMigrationsMap.put(version2, appliedMigration);
        }
        final Set<MigrationVersion> allVersions = new HashSet<MigrationVersion>();
        allVersions.addAll(resolvedMigrationsMap.keySet());
        allVersions.addAll(appliedMigrationsMap.keySet());
        final List<MigrationInfoImpl> migrationInfos = new ArrayList<MigrationInfoImpl>();
        for (final MigrationVersion version3 : allVersions) {
            final ResolvedMigration resolvedMigration2 = resolvedMigrationsMap.get(version3);
            final AppliedMigration appliedMigration2 = appliedMigrationsMap.get(version3);
            migrationInfos.add(new MigrationInfoImpl(resolvedMigration2, appliedMigration2, context));
        }
        Collections.sort(migrationInfos);
        return migrationInfos;
    }
    
    @Override
    public MigrationInfo[] all() {
        return this.migrationInfos.toArray(new MigrationInfoImpl[this.migrationInfos.size()]);
    }
    
    @Override
    public MigrationInfo current() {
        for (int i = this.migrationInfos.size() - 1; i >= 0; --i) {
            final MigrationInfo migrationInfo = this.migrationInfos.get(i);
            if (migrationInfo.getState().isApplied()) {
                return migrationInfo;
            }
        }
        return null;
    }
    
    @Override
    public MigrationInfoImpl[] pending() {
        final List<MigrationInfoImpl> pendingMigrations = new ArrayList<MigrationInfoImpl>();
        for (final MigrationInfoImpl migrationInfo : this.migrationInfos) {
            if (MigrationState.PENDING == migrationInfo.getState()) {
                pendingMigrations.add(migrationInfo);
            }
        }
        return pendingMigrations.toArray(new MigrationInfoImpl[pendingMigrations.size()]);
    }
    
    @Override
    public MigrationInfo[] applied() {
        final List<MigrationInfo> appliedMigrations = new ArrayList<MigrationInfo>();
        for (final MigrationInfo migrationInfo : this.migrationInfos) {
            if (migrationInfo.getState().isApplied()) {
                appliedMigrations.add(migrationInfo);
            }
        }
        return appliedMigrations.toArray(new MigrationInfo[appliedMigrations.size()]);
    }
    
    public MigrationInfo[] resolved() {
        final List<MigrationInfo> resolvedMigrations = new ArrayList<MigrationInfo>();
        for (final MigrationInfo migrationInfo : this.migrationInfos) {
            if (migrationInfo.getState().isResolved()) {
                resolvedMigrations.add(migrationInfo);
            }
        }
        return resolvedMigrations.toArray(new MigrationInfo[resolvedMigrations.size()]);
    }
    
    public MigrationInfo[] failed() {
        final List<MigrationInfo> failedMigrations = new ArrayList<MigrationInfo>();
        for (final MigrationInfo migrationInfo : this.migrationInfos) {
            if (migrationInfo.getState().isFailed()) {
                failedMigrations.add(migrationInfo);
            }
        }
        return failedMigrations.toArray(new MigrationInfo[failedMigrations.size()]);
    }
    
    public MigrationInfo[] future() {
        final List<MigrationInfo> futureMigrations = new ArrayList<MigrationInfo>();
        for (final MigrationInfo migrationInfo : this.migrationInfos) {
            if (migrationInfo.getState() == MigrationState.FUTURE_SUCCESS || migrationInfo.getState() == MigrationState.FUTURE_FAILED) {
                futureMigrations.add(migrationInfo);
            }
        }
        return futureMigrations.toArray(new MigrationInfo[futureMigrations.size()]);
    }
    
    public MigrationInfo[] outOfOrder() {
        final List<MigrationInfo> outOfOrderMigrations = new ArrayList<MigrationInfo>();
        for (final MigrationInfo migrationInfo : this.migrationInfos) {
            if (migrationInfo.getState() == MigrationState.OUT_OF_ORDER) {
                outOfOrderMigrations.add(migrationInfo);
            }
        }
        return outOfOrderMigrations.toArray(new MigrationInfo[outOfOrderMigrations.size()]);
    }
    
    public String validate() {
        for (final MigrationInfoImpl migrationInfo : this.migrationInfos) {
            final String message = migrationInfo.validate();
            if (message != null) {
                return message;
            }
        }
        return null;
    }
}
