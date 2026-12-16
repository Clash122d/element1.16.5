// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.Mask;

public class RegionMaskingFilter implements RegionFunction
{
    private final RegionFunction function;
    private final Mask mask;
    private final Extent extent;
    
    public RegionMaskingFilter(final Extent extent, final Mask mask, final RegionFunction function) {
        Preconditions.checkNotNull((Object)function);
        Preconditions.checkNotNull((Object)mask);
        Preconditions.checkNotNull((Object)extent);
        this.extent = extent;
        this.mask = mask;
        this.function = function;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        return this.mask.test(position) && this.function.apply(position);
    }
}
