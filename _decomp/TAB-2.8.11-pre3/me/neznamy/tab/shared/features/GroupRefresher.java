// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import java.util.Arrays;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.Feature;

public class GroupRefresher implements Feature
{
    private TAB tab;
    public boolean groupsByPermissions;
    public boolean usePrimaryGroup;
    private List<String> primaryGroupFindingList;
    
    public GroupRefresher(final TAB tab) {
        this.tab = tab;
        this.usePrimaryGroup = tab.getConfiguration().config.getBoolean("use-primary-group", true);
        this.groupsByPermissions = tab.getConfiguration().config.getBoolean("assign-groups-by-permissions", false);
        this.primaryGroupFindingList = tab.getConfiguration().config.getStringList("primary-group-finding-list", Arrays.asList("Owner", "Admin", "Helper", "default"));
        tab.getCPUManager().startRepeatingMeasuredTask(1000, "refreshing permission groups", this.getFeatureType(), UsageType.REPEATING_TASK, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer p : tab.getPlayers()) {
                    p.setGroup(GroupRefresher.this.detectPermissionGroup(p), true);
                }
            }
        });
    }
    
    public String detectPermissionGroup(final TabPlayer p) {
        if (this.groupsByPermissions) {
            return this.getByPermission(p);
        }
        if (this.usePrimaryGroup) {
            return this.getByPrimary(p);
        }
        return this.getFromList(p);
    }
    
    public String getByPrimary(final TabPlayer p) {
        try {
            return this.tab.getPermissionPlugin().getPrimaryGroup(p);
        }
        catch (final Throwable e) {
            return this.tab.getErrorManager().printError("<null>", "Failed to get permission group of " + p.getName() + " using " + this.tab.getPermissionPlugin().getName() + " v" + this.tab.getPermissionPlugin().getVersion(), e);
        }
    }
    
    public String getFromList(final TabPlayer p) {
        try {
            final String[] playerGroups = this.tab.getPermissionPlugin().getAllGroups(p);
            if (playerGroups != null && playerGroups.length > 0) {
                for (final Object groupFromList : this.primaryGroupFindingList) {
                    for (final String playerGroup : playerGroups) {
                        if (playerGroup.equalsIgnoreCase(groupFromList + "")) {
                            return playerGroup;
                        }
                    }
                }
                return playerGroups[0];
            }
            return "<null>";
        }
        catch (final Throwable e) {
            return this.tab.getErrorManager().printError("<null>", "Failed to get permission groups of " + p.getName() + " using " + this.tab.getPermissionPlugin().getName() + " v" + this.tab.getPermissionPlugin().getVersion(), e);
        }
    }
    
    public String getByPermission(final TabPlayer p) {
        for (final Object group : this.primaryGroupFindingList) {
            if (p.hasPermission("tab.group." + group)) {
                return String.valueOf(group);
            }
        }
        this.tab.getErrorManager().oneTimeConsoleError("Player " + p.getName() + " does not have any group permission while assign-groups-by-permissions is enabled! Did you forget to add his group to primary-group-finding-list?");
        return "<null>";
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.GROUP_REFRESHING;
    }
}
