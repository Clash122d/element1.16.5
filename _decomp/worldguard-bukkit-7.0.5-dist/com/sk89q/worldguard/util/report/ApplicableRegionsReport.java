// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.report;

import java.util.Iterator;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.util.report.DataReport;

public class ApplicableRegionsReport extends DataReport
{
    public ApplicableRegionsReport(final LocalPlayer player) {
        super("Applicable regions");
        final BlockVector3 position = player.getBlockIn().toVector().toBlockPoint();
        this.append("Location", player.getWorld().getName() + " @ " + position);
        final RegionManager mgr = WorldGuard.getInstance().getPlatform().getRegionContainer().get(player.getWorld());
        if (mgr == null) {
            this.append("Regions", "Disabled for current world");
        }
        else {
            final ApplicableRegionSet rgs = mgr.getApplicableRegions(position);
            if (rgs.getRegions().isEmpty()) {
                this.append("Regions", "None");
            }
            else {
                final DataReport regions = new DataReport("Regions");
                for (final ProtectedRegion region : rgs.getRegions()) {
                    final boolean inherited = !region.contains(position);
                    regions.append(region.getId() + (inherited ? "*" : ""), (Object)new RegionReport(region));
                }
                this.append(regions.getTitle(), (Object)regions);
            }
        }
    }
}
