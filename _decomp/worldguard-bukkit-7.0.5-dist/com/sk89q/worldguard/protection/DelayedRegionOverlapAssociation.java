// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection;

import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.regions.RegionQuery;

@Deprecated
public class DelayedRegionOverlapAssociation extends com.sk89q.worldguard.protection.association.DelayedRegionOverlapAssociation
{
    public DelayedRegionOverlapAssociation(final RegionQuery query, final Location location) {
        super(query, location, false);
    }
}
