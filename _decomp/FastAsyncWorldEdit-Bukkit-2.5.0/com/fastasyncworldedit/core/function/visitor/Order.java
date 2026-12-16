// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.visitor;

import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;

public enum Order permits Order$1
{
    YZX {
        @Override
        public Iterator<BlockVector3> create(Region region) {
            if (!(region instanceof CuboidRegion)) {
                region = new CuboidRegion(region.getMinimumPoint(), region.getMaximumPoint());
            }
            return ((CuboidRegion)region).iterator_old();
        }
    };
    
    public abstract Iterator<BlockVector3> create(final Region region);
}
