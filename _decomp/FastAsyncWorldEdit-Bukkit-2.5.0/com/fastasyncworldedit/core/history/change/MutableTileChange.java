// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.change;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.history.UndoContext;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.history.change.Change;

public class MutableTileChange implements Change
{
    public CompoundTag tag;
    public boolean create;
    
    public MutableTileChange(final CompoundTag tag, final boolean create) {
        this.tag = tag;
        this.create = create;
    }
    
    @Override
    public void undo(final UndoContext context) throws WorldEditException {
        if (!this.create) {
            this.create(context);
        }
    }
    
    @Override
    public void redo(final UndoContext context) throws WorldEditException {
        if (this.create) {
            this.create(context);
        }
    }
    
    public void create(final UndoContext context) {
        final int x = this.tag.getInt("x");
        final int y = this.tag.getInt("y");
        final int z = this.tag.getInt("z");
        context.getExtent().setTile(x, y, z, this.tag);
    }
}
