// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector2;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.mask.Mask2D;

public class FlatRegionMaskingFilter implements FlatRegionFunction
{
    private final FlatRegionFunction function;
    private final Mask2D mask;
    
    public FlatRegionMaskingFilter(final Mask2D mask, final FlatRegionFunction function) {
        Preconditions.checkNotNull((Object)function);
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
        this.function = function;
    }
    
    @Override
    public boolean apply(final BlockVector2 position) throws WorldEditException {
        return this.mask.test(position) && this.function.apply(position);
    }
}
