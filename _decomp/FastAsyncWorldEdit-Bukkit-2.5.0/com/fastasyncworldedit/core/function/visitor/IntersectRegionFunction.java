// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.visitor;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.RegionFunction;

record IntersectRegionFunction(RegionFunction... functions) implements RegionFunction {
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        boolean ret = false;
        for (final RegionFunction function : this.functions) {
            if (!function.apply(position)) {
                return ret;
            }
            ret = true;
        }
        return ret;
    }
}
