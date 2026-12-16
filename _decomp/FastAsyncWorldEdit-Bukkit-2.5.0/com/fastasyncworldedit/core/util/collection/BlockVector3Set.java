// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Set;

public interface BlockVector3Set extends Set<BlockVector3>
{
    default BlockVector3Set getAppropriateVectorSet(final Region region) {
        final BlockVector3 max = region.getMaximumPoint();
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 size = region.getDimensions();
        if (size.getBlockX() > 2048 || size.getBlockZ() > 2048 || size.getBlockY() > 512) {
            return new BlockVectorSet();
        }
        final int offsetX = (int)Math.ceil((min.getX() + max.getX()) / 2.0);
        final int offsetZ = (int)Math.ceil((min.getZ() + max.getZ()) / 2.0);
        int offsetY;
        if (region.getMinimumY() < -128 || region.getMaximumY() > 320) {
            offsetY = (min.getY() + max.getY()) / 2;
        }
        else {
            offsetY = 128;
        }
        return new LocalBlockVectorSet(offsetX, offsetY, offsetZ);
    }
    
    boolean add(final int x, final int y, final int z);
    
    boolean contains(final int x, final int y, final int z);
}
