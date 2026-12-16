// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Arrays;
import com.sk89q.worldguard.domains.Association;
import java.util.Set;

public enum RegionGroup
{
    MEMBERS(new Association[] { Association.MEMBER, Association.OWNER }), 
    OWNERS(new Association[] { Association.OWNER }), 
    NON_MEMBERS(new Association[] { Association.NON_MEMBER }), 
    NON_OWNERS(new Association[] { Association.MEMBER, Association.NON_MEMBER }), 
    ALL(new Association[] { Association.OWNER, Association.MEMBER, Association.NON_MEMBER }), 
    NONE(new Association[0]);
    
    private final Set<Association> contained;
    
    private RegionGroup(final Association[] association) {
        this.contained = ((association.length > 0) ? EnumSet.copyOf(Arrays.asList(association)) : EnumSet.noneOf(Association.class));
    }
    
    public boolean contains(final Association association) {
        Preconditions.checkNotNull((Object)association);
        return this.contained.contains(association);
    }
}
