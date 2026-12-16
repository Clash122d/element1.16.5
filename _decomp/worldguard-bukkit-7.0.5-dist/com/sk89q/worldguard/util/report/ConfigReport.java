// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.report;

import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.blacklist.Blacklist;
import com.sk89q.worldguard.config.WorldConfiguration;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.util.report.HierarchyObjectReport;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.report.DataReport;

public class ConfigReport extends DataReport
{
    public ConfigReport() {
        super("WorldGuard Configuration");
        final List<? extends World> worlds = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds();
        this.append("Configuration", (Object)new HierarchyObjectReport("Configuration", (Object)WorldGuard.getInstance().getPlatform().getGlobalStateManager()));
        for (final World world : worlds) {
            final WorldConfiguration config = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world);
            final DataReport report = new DataReport("World: " + world.getName());
            report.append("Configuration", (Object)new HierarchyObjectReport("Configuration", (Object)config));
            final Blacklist blacklist = config.getBlacklist();
            if (blacklist != null) {
                final DataReport section = new DataReport("Blacklist");
                section.append("Rule Count", blacklist.getItemCount());
                section.append("Whitelist Mode?", blacklist.isWhitelist());
                report.append(section.getTitle(), (Object)section);
            }
            else {
                report.append("Blacklist", "<Disabled>");
            }
            final RegionManager regions = WorldGuard.getInstance().getPlatform().getRegionContainer().get(world);
            if (regions != null) {
                final DataReport section2 = new DataReport("Regions");
                section2.append("Region Count", regions.size());
                final ProtectedRegion global = regions.getRegion("__global__");
                if (global != null) {
                    section2.append("__global__", (Object)new RegionReport(global));
                }
                else {
                    section2.append("__global__", "<Undefined>");
                }
                report.append(section2.getTitle(), (Object)section2);
            }
            else {
                report.append("Regions", "<Disabled>");
            }
            this.append(report.getTitle(), (Object)report);
        }
    }
}
