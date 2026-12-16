// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.util;

import com.sk89q.worldedit.WorldEditException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.RegionFunction;

public class RegionOffset implements RegionFunction
{
    private BlockVector3 offset;
    private final RegionFunction function;
    
    public RegionOffset(final BlockVector3 offset, final RegionFunction function) {
        Preconditions.checkNotNull((Object)function);
        this.setOffset(offset);
        this.function = function;
    }
    
    public BlockVector3 getOffset() {
        return this.offset;
    }
    
    public void setOffset(final BlockVector3 offset) {
        Preconditions.checkNotNull((Object)offset);
        this.offset = offset;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        return this.function.apply(position.add(this.offset));
    }
}
