// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.function.mask.Mask;

public class GroundFunction implements LayerFunction
{
    private Mask mask;
    private final RegionFunction function;
    private int affected;
    
    public GroundFunction(final Mask mask, final RegionFunction function) {
        Preconditions.checkNotNull((Object)mask);
        Preconditions.checkNotNull((Object)function);
        this.mask = mask;
        this.function = function;
    }
    
    public Mask getMask() {
        return this.mask;
    }
    
    public void setMask(final Mask mask) {
        Preconditions.checkNotNull((Object)mask);
        this.mask = mask;
    }
    
    public int getAffected() {
        return this.affected;
    }
    
    @Override
    public boolean isGround(final BlockVector3 position) {
        return this.mask.test(position);
    }
    
    @Override
    public boolean apply(final BlockVector3 position, final int depth) throws WorldEditException {
        if (depth == 0 && this.function.apply(position)) {
            ++this.affected;
            return true;
        }
        return false;
    }
}
