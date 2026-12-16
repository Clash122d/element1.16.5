// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.association;

import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.List;
import com.sk89q.worldguard.domains.Association;

class ConstantAssociation implements RegionAssociable
{
    private final Association association;
    
    ConstantAssociation(final Association association) {
        this.association = association;
    }
    
    @Override
    public Association getAssociation(final List<ProtectedRegion> regions) {
        return this.association;
    }
}
