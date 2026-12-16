// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import com.sk89q.worldedit.world.World;

public abstract class AbstractFlatRegion extends AbstractRegion implements FlatRegion
{
    protected AbstractFlatRegion(final World world) {
        super(world);
    }
    
    @Override
    public int getMinimumY() {
        return this.getMinimumPoint().getBlockY();
    }
    
    @Override
    public int getMaximumY() {
        return this.getMaximumPoint().getBlockY();
    }
}
