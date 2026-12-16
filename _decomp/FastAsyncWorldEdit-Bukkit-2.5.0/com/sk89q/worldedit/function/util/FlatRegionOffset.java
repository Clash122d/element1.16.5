// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.util;

import com.sk89q.worldedit.WorldEditException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.function.FlatRegionFunction;

public class FlatRegionOffset implements FlatRegionFunction
{
    private BlockVector2 offset;
    private final FlatRegionFunction function;
    
    public FlatRegionOffset(final BlockVector2 offset, final FlatRegionFunction function) {
        Preconditions.checkNotNull((Object)function);
        this.setOffset(offset);
        this.function = function;
    }
    
    public BlockVector2 getOffset() {
        return this.offset;
    }
    
    public void setOffset(final BlockVector2 offset) {
        Preconditions.checkNotNull((Object)offset);
        this.offset = offset;
    }
    
    @Override
    public boolean apply(final BlockVector2 position) throws WorldEditException {
        return this.function.apply(position.add(this.offset));
    }
}
