// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.factory;

import com.sk89q.worldedit.regions.EllipsoidRegion;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;

public class SphereRegionFactory implements RegionFactory
{
    @Override
    public Region createCenteredAt(final BlockVector3 position, final double size) {
        return new EllipsoidRegion(position, Vector3.at(size, size, size));
    }
}
