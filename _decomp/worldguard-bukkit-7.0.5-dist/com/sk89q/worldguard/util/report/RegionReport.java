// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.report;

import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.util.report.DataReport;

public class RegionReport extends DataReport
{
    public RegionReport(final ProtectedRegion region) {
        super("\u0420\u0435\u0433\u0438\u043e\u043d: " + region.getId());
        this.append("Type", (Object)region.getType());
        this.append("Priority", region.getPriority());
        this.append("Parent", (region.getParent() == null) ? "<none>" : region.getParent().getId());
        this.append("Owners", (Object)region.getOwners());
        this.append("Members", (Object)region.getMembers());
        this.append("\u0424\u043b\u0430\u0433\u0438", (Object)region.getFlags());
        this.append("\u0413\u0440\u0430\u043d\u0438\u0446\u044b", region.getMinimumPoint() + " -> " + region.getMaximumPoint());
    }
}
