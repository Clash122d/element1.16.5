// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.block;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.RegionFunction;

public class Counter implements RegionFunction
{
    private int count;
    
    public int getCount() {
        return this.count;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        ++this.count;
        return false;
    }
}
