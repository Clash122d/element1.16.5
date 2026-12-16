// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.association;

import javax.annotation.Nonnull;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;

public class RegionOverlapAssociation extends AbstractRegionOverlapAssociation
{
    public RegionOverlapAssociation(@Nonnull final Set<ProtectedRegion> source) {
        this(source, false);
    }
    
    public RegionOverlapAssociation(@Nonnull final Set<ProtectedRegion> source, final boolean useMaxPriorityAssociation) {
        super(source, useMaxPriorityAssociation);
        this.calcMaxPriority();
    }
}
