// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.factory;

import com.sk89q.worldedit.regions.CylinderRegion;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;

public class CylinderRegionFactory implements RegionFactory
{
    private final double height;
    
    public CylinderRegionFactory(final double height) {
        this.height = height;
    }
    
    @Override
    public Region createCenteredAt(final BlockVector3 position, final double size) {
        return new CylinderRegion(position, Vector2.at(size, size), position.getBlockY() - (int)(this.height / 2.0), position.getBlockY() + (int)(this.height / 2.0));
    }
}
