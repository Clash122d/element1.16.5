// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.block;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;

public class BiomeCopy implements RegionFunction
{
    protected final Extent source;
    protected final Extent destination;
    private final MutableBlockVector3 mutableVector;
    
    public BiomeCopy(final Extent source, final Extent destination) {
        this.source = source;
        this.destination = destination;
        (this.mutableVector = new MutableBlockVector3()).setComponents(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        final int x = position.getBlockX();
        final int y = position.getBlockY();
        final int z = position.getBlockZ();
        if (x != this.mutableVector.getBlockX() || z != this.mutableVector.getBlockZ() || y != this.mutableVector.getBlockY()) {
            this.mutableVector.setComponents(x, y, z);
            return this.destination.setBiome(this.mutableVector, this.source.getBiome(this.mutableVector));
        }
        return false;
    }
}
