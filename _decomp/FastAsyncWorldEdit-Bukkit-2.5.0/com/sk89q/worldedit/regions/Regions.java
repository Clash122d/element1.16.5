// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

public final class Regions
{
    private Regions() {
    }
    
    public static double minimumY(final Region region) {
        return region.getMinimumPoint().getY();
    }
    
    public static double maximumY(final Region region) {
        return region.getMaximumPoint().getY();
    }
    
    public static int minimumBlockY(final Region region) {
        return region.getMinimumPoint().getBlockY();
    }
    
    public static int maximumBlockY(final Region region) {
        return region.getMaximumPoint().getBlockY();
    }
    
    public static FlatRegion asFlatRegion(final Region region) {
        if (region instanceof final FlatRegion flatRegion) {
            return flatRegion;
        }
        return CuboidRegion.makeCuboid(region);
    }
}
