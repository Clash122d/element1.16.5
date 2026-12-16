// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.association;

import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.domains.Association;
import java.util.List;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.regions.RegionQuery;

public class DelayedRegionOverlapAssociation extends AbstractRegionOverlapAssociation
{
    private final RegionQuery query;
    private final Location location;
    
    public DelayedRegionOverlapAssociation(final RegionQuery query, final Location location) {
        this(query, location, false);
    }
    
    public DelayedRegionOverlapAssociation(final RegionQuery query, final Location location, final boolean useMaxPriorityAssociation) {
        super(null, useMaxPriorityAssociation);
        Preconditions.checkNotNull((Object)query);
        Preconditions.checkNotNull((Object)location);
        this.query = query;
        this.location = location;
    }
    
    @Override
    public Association getAssociation(final List<ProtectedRegion> regions) {
        if (this.source == null) {
            final ApplicableRegionSet result = this.query.getApplicableRegions(this.location);
            this.source = result.getRegions();
            this.calcMaxPriority();
        }
        return super.getAssociation(regions);
    }
}
