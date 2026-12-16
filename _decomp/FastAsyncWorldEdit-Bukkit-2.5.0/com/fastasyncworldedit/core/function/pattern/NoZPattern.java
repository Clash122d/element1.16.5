// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class NoZPattern extends AbstractPattern
{
    private final Pattern pattern;
    private final MutableBlockVector3 mutable;
    
    public NoZPattern(final Pattern pattern) {
        this.mutable = new MutableBlockVector3();
        this.pattern = pattern;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 pos) {
        this.mutable.mutX(pos.getX());
        this.mutable.mutY(pos.getY());
        return this.pattern.applyBlock(this.mutable);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        this.mutable.mutX(get.getX());
        this.mutable.mutY(get.getY());
        return this.pattern.apply(extent, this.mutable, set);
    }
}
