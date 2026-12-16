// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import java.util.Objects;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;

public final class LocatedBlock
{
    private final BlockVector3 location;
    private final BaseBlock block;
    
    public LocatedBlock(final BlockVector3 location, final BaseBlock block) {
        this.location = (BlockVector3)Preconditions.checkNotNull((Object)location);
        this.block = (BaseBlock)Preconditions.checkNotNull((Object)block);
    }
    
    public BlockVector3 getLocation() {
        return this.location;
    }
    
    public BaseBlock getBlock() {
        return this.block;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.location, this.block);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final LocatedBlock lb = (LocatedBlock)obj;
        return Objects.equals(this.location, lb.location) && Objects.equals(this.block, lb.block);
    }
}
