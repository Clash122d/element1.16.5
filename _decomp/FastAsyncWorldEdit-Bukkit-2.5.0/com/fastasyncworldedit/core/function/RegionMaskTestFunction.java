// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.RegionFunction;

public class RegionMaskTestFunction implements RegionFunction
{
    private final RegionFunction pass;
    private final RegionFunction fail;
    private final Mask mask;
    
    public RegionMaskTestFunction(final Mask mask, final RegionFunction success, final RegionFunction failure) {
        Preconditions.checkNotNull((Object)success);
        Preconditions.checkNotNull((Object)failure);
        Preconditions.checkNotNull((Object)mask);
        this.pass = success;
        this.fail = failure;
        this.mask = mask;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        if (this.mask.test(position)) {
            return this.pass.apply(position);
        }
        return this.fail.apply(position);
    }
}
