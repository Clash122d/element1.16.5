// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.block;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;

public class BlockReplace implements RegionFunction
{
    private final Extent extent;
    private final Pattern pattern;
    
    public BlockReplace(final Extent extent, final Pattern pattern) {
        Preconditions.checkNotNull((Object)extent);
        Preconditions.checkNotNull((Object)pattern);
        this.extent = extent;
        this.pattern = pattern;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        return this.pattern.apply(this.extent, position, position);
    }
}
