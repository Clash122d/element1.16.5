// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.association;

import com.sk89q.worldguard.domains.Association;
import java.util.List;
import java.util.Collections;
import com.sk89q.worldguard.protection.flags.Flags;
import java.util.Collection;
import java.util.Iterator;
import java.util.HashSet;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;

public abstract class AbstractRegionOverlapAssociation implements RegionAssociable
{
    @Nullable
    protected Set<ProtectedRegion> source;
    private boolean useMaxPriorityAssociation;
    private int maxPriority;
    private Set<ProtectedRegion> maxPriorityRegions;
    
    protected AbstractRegionOverlapAssociation(@Nullable final Set<ProtectedRegion> source, final boolean useMaxPriorityAssociation) {
        this.source = source;
        this.useMaxPriorityAssociation = useMaxPriorityAssociation;
    }
    
    protected void calcMaxPriority() {
        Preconditions.checkNotNull((Object)this.source);
        int best = 0;
        final Set<ProtectedRegion> bestRegions = new HashSet<ProtectedRegion>();
        for (final ProtectedRegion region : this.source) {
            final int priority = region.getPriority();
            if (priority > best) {
                best = priority;
                bestRegions.clear();
                bestRegions.add(region);
            }
            else {
                if (priority != best) {
                    continue;
                }
                bestRegions.add(region);
            }
        }
        this.maxPriority = best;
        this.maxPriorityRegions = bestRegions;
    }
    
    private boolean checkNonplayerProtectionDomains(final Iterable<? extends ProtectedRegion> source, final Collection<?> domains) {
        if (source == null || domains == null || domains.isEmpty()) {
            return false;
        }
        for (final ProtectedRegion region : source) {
            final Set<String> regionDomains = region.getFlag(Flags.NONPLAYER_PROTECTION_DOMAINS);
            if (regionDomains != null) {
                if (regionDomains.isEmpty()) {
                    continue;
                }
                if (!Collections.disjoint(regionDomains, domains)) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @Override
    public Association getAssociation(final List<ProtectedRegion> regions) {
        Preconditions.checkNotNull((Object)this.source);
        for (final ProtectedRegion region : regions) {
            if (region.getId().equals("__global__") && this.source.isEmpty()) {
                return Association.OWNER;
            }
            if (this.source.contains(region)) {
                if (!this.useMaxPriorityAssociation) {
                    return Association.OWNER;
                }
                final int priority = region.getPriority();
                if (priority == this.maxPriority) {
                    return Association.OWNER;
                }
            }
            Set<ProtectedRegion> source;
            if (this.useMaxPriorityAssociation) {
                source = this.maxPriorityRegions;
            }
            else {
                source = this.source;
            }
            if (this.checkNonplayerProtectionDomains(source, region.getFlag(Flags.NONPLAYER_PROTECTION_DOMAINS))) {
                return Association.OWNER;
            }
        }
        return Association.NON_MEMBER;
    }
}
