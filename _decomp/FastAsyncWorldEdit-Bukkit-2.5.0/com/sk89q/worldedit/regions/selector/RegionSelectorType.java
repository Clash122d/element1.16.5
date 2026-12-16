// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.selector;

import com.sk89q.worldedit.regions.RegionSelector;

public enum RegionSelectorType
{
    CUBOID((Class<? extends RegionSelector>)CuboidRegionSelector.class), 
    EXTENDING_CUBOID((Class<? extends RegionSelector>)ExtendingCuboidRegionSelector.class), 
    CYLINDER((Class<? extends RegionSelector>)CylinderRegionSelector.class), 
    SPHERE((Class<? extends RegionSelector>)SphereRegionSelector.class), 
    ELLIPSOID((Class<? extends RegionSelector>)EllipsoidRegionSelector.class), 
    POLYGON((Class<? extends RegionSelector>)Polygonal2DRegionSelector.class), 
    CONVEX_POLYHEDRON((Class<? extends RegionSelector>)ConvexPolyhedralRegionSelector.class);
    
    private final Class<? extends RegionSelector> selectorClass;
    
    private RegionSelectorType(final Class<? extends RegionSelector> selectorClass) {
        this.selectorClass = selectorClass;
    }
    
    public Class<? extends RegionSelector> getSelectorClass() {
        return this.selectorClass;
    }
    
    public RegionSelector createSelector() {
        try {
            return (RegionSelector)this.getSelectorClass().newInstance();
        }
        catch (final InstantiationException | IllegalAccessException e) {
            throw new RuntimeException("Could not create selector", e);
        }
    }
}
