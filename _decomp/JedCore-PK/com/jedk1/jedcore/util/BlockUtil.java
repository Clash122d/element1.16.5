// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import org.bukkit.Location;
import com.jedk1.jedcore.collision.AABB;
import org.bukkit.entity.FallingBlock;

public final class BlockUtil
{
    private BlockUtil() {
    }
    
    public static AABB getFallingBlockBoundsFull(final FallingBlock fb) {
        final Location loc = fb.getLocation();
        return AABB.BlockBounds.at(loc.subtract(0.5, 0.0, 0.5));
    }
}
