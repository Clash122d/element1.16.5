// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.change;

import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.history.UndoContext;
import com.sk89q.worldedit.history.change.Change;

public class MutableBlockChange implements Change
{
    public int z;
    public int y;
    public int x;
    public int ordinal;
    
    public MutableBlockChange(final int x, final int y, final int z, final int ordinal) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.ordinal = ordinal;
    }
    
    @Override
    public void undo(final UndoContext context) throws WorldEditException {
        this.create(context);
    }
    
    @Override
    public void redo(final UndoContext context) throws WorldEditException {
        this.create(context);
    }
    
    public void create(final UndoContext context) {
        context.getExtent().setBlock(this.x, this.y, this.z, BlockState.getFromOrdinal(this.ordinal));
    }
}
