// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.util;

import com.sk89q.worldedit.regions.selector.Polygonal2DRegionSelector;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.regions.RegionSelector;
import java.util.List;
import com.sk89q.worldedit.regions.Polygonal2DRegion;
import com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

public final class WorldEditRegionConverter
{
    private WorldEditRegionConverter() {
    }
    
    public static Region convertToRegion(final ProtectedRegion region) {
        if (region instanceof ProtectedCuboidRegion) {
            return (Region)new CuboidRegion((World)null, region.getMinimumPoint(), region.getMaximumPoint());
        }
        if (region instanceof ProtectedPolygonalRegion) {
            return (Region)new Polygonal2DRegion((World)null, (List)region.getPoints(), region.getMinimumPoint().getY(), region.getMaximumPoint().getY());
        }
        return null;
    }
    
    public static RegionSelector convertToSelector(final ProtectedRegion region) {
        if (region instanceof ProtectedCuboidRegion) {
            return (RegionSelector)new CuboidRegionSelector((World)null, region.getMinimumPoint(), region.getMaximumPoint());
        }
        if (region instanceof ProtectedPolygonalRegion) {
            return (RegionSelector)new Polygonal2DRegionSelector((World)null, (List)region.getPoints(), region.getMinimumPoint().getY(), region.getMaximumPoint().getY());
        }
        return null;
    }
}
