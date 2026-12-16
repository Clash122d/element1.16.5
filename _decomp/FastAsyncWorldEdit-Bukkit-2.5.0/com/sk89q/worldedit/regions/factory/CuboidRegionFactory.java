// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.factory;

import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;

public class CuboidRegionFactory implements RegionFactory
{
    @Override
    public Region createCenteredAt(final BlockVector3 position, final double size) {
        return CuboidRegion.fromCenter(position, (int)size);
    }
}
