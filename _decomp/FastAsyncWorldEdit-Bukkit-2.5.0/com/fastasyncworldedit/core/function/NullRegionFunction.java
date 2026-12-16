// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.RegionFunction;

public class NullRegionFunction implements RegionFunction
{
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        return false;
    }
}
