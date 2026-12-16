// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.mask.Mask;

public class WallMakeMask implements Mask
{
    private final Region region;
    
    public WallMakeMask(final Region region) {
        this.region = region.clone();
    }
    
    @Override
    public boolean test(final BlockVector3 position) {
        final int x = position.getBlockX();
        final int z = position.getBlockZ();
        return !this.region.contains(x, z + 1) || !this.region.contains(x, z - 1) || !this.region.contains(x + 1, z) || !this.region.contains(x - 1, z);
    }
    
    @Override
    public Mask copy() {
        return new WallMakeMask(this.region);
    }
}
