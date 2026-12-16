// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.BlockVector2;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.FlatRegionFunction;

public class SurfaceRegionFunction implements FlatRegionFunction
{
    private final Extent extent;
    private final RegionFunction function;
    private final int minY;
    private final int maxY;
    private int lastY;
    private final MutableBlockVector3 mutable;
    
    public SurfaceRegionFunction(final Extent extent, final RegionFunction function, final int minY, final int maxY) {
        this.mutable = new MutableBlockVector3();
        this.extent = extent;
        this.minY = minY;
        this.maxY = maxY;
        this.lastY = maxY;
        this.function = function;
    }
    
    @Override
    public boolean apply(final BlockVector2 position) throws WorldEditException {
        final int x = position.getBlockX();
        final int z = position.getBlockZ();
        final int layer = this.extent.getNearestSurfaceTerrainBlock(x, z, this.lastY, this.minY, this.maxY, false);
        if (layer != -1) {
            this.lastY = layer;
            return this.function.apply(this.mutable.setComponents(x, layer, z));
        }
        return false;
    }
}
