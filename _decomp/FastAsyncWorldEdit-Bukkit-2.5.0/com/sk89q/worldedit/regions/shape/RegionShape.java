// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.shape;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.regions.Region;

public class RegionShape extends ArbitraryShape
{
    public RegionShape(final Region extent) {
        super(extent);
    }
    
    @Override
    protected BaseBlock getMaterial(final int x, final int y, final int z, final BaseBlock defaultMaterial) {
        if (!this.extent.contains(BlockVector3.at(x, y, z))) {
            return null;
        }
        return defaultMaterial;
    }
}
