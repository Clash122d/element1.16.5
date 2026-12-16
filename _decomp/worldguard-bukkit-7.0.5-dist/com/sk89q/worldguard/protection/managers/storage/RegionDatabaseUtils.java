// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage;

import java.util.Iterator;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Map;
import java.util.logging.Logger;

public final class RegionDatabaseUtils
{
    private static final Logger log;
    
    private RegionDatabaseUtils() {
    }
    
    public static void relinkParents(final Map<String, ProtectedRegion> regions, final Map<ProtectedRegion, String> parentSets) {
        Preconditions.checkNotNull((Object)regions);
        Preconditions.checkNotNull((Object)parentSets);
        for (final Map.Entry<ProtectedRegion, String> entry : parentSets.entrySet()) {
            final ProtectedRegion target = entry.getKey();
            final ProtectedRegion parent = regions.get(entry.getValue());
            if (parent != null) {
                try {
                    target.setParent(parent);
                }
                catch (final ProtectedRegion.CircularInheritanceException e) {
                    RegionDatabaseUtils.log.warning("Circular inheritance detected! Can't set the parent of '" + target + "' to parent '" + parent.getId() + "'");
                }
            }
            else {
                RegionDatabaseUtils.log.warning("Unknown region parent: " + entry.getValue());
            }
        }
    }
    
    static {
        log = Logger.getLogger(RegionDatabaseUtils.class.getCanonicalName());
    }
}
