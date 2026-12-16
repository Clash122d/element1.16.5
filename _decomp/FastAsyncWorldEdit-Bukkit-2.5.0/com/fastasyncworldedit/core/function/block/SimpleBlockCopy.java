// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.block;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;

public class SimpleBlockCopy implements RegionFunction
{
    protected final Extent source;
    protected final Extent destination;
    
    public SimpleBlockCopy(final Extent source, final Extent destination) {
        this.source = source;
        this.destination = destination;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        return this.destination.setBlock(position, this.source.getFullBlock(position));
    }
}
