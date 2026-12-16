// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.change;

import com.sk89q.worldedit.extent.inventory.BlockBagException;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.history.UndoContext;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.history.change.Change;

public class MutableFullBlockChange implements Change
{
    public int z;
    public int y;
    public int x;
    public int from;
    public int to;
    public BlockBag blockBag;
    public boolean allowFetch;
    public boolean allowStore;
    
    public MutableFullBlockChange(final BlockBag blockBag, final int mode, final boolean redo) {
        this.blockBag = blockBag;
        this.allowFetch = (redo || mode == 1);
        this.allowStore = (!redo || mode == 1);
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
        final BlockState fromState = BlockState.getFromOrdinal(this.from);
        if (this.blockBag != null) {
            final BlockState toState = BlockState.getFromOrdinal(this.to);
            if (fromState != toState) {
                if (this.allowFetch && this.from != 0) {
                    try {
                        this.blockBag.fetchPlacedBlock(fromState);
                    }
                    catch (final BlockBagException e) {
                        return;
                    }
                }
                if (this.allowStore && this.to != 0) {
                    try {
                        this.blockBag.storeDroppedBlock(toState);
                    }
                    catch (final BlockBagException ex) {}
                }
            }
        }
        context.getExtent().setBlock(this.x, this.y, this.z, fromState);
    }
}
