// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.util;

import com.google.common.base.Preconditions;
import java.util.Collection;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.google.common.base.Predicate;

public class RegionCollectionConsumer implements Predicate<ProtectedRegion>
{
    private final Collection<ProtectedRegion> collection;
    private final boolean addParents;
    
    public RegionCollectionConsumer(final Collection<ProtectedRegion> collection, final boolean addParents) {
        Preconditions.checkNotNull((Object)collection);
        this.collection = collection;
        this.addParents = addParents;
    }
    
    public boolean apply(final ProtectedRegion region) {
        this.collection.add(region);
        if (this.addParents) {
            for (ProtectedRegion parent = region.getParent(); parent != null; parent = parent.getParent()) {
                this.collection.add(parent);
            }
        }
        return true;
    }
}
