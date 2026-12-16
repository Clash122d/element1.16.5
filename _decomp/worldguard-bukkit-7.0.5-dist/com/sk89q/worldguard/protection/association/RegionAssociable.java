// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.association;

import com.sk89q.worldguard.domains.Association;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.List;

public interface RegionAssociable
{
    Association getAssociation(final List<ProtectedRegion> p0);
}
