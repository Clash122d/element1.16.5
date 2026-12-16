// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.inventory;

import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.block.BlockState;

public abstract class BlockBag
{
    public void storeDroppedBlock(final BlockState blockState) throws BlockBagException {
        final BlockState dropped = blockState;
        if (dropped == null) {
            return;
        }
        if (dropped.getBlockType().getMaterial().isAir()) {
            return;
        }
        this.storeBlock(dropped);
    }
    
    public void fetchPlacedBlock(final BlockState blockState) throws BlockBagException {
        try {
            if (blockState.getBlockType().getMaterial().isReplacedDuringPlacement()) {
                return;
            }
            this.fetchBlock(blockState);
        }
        catch (final OutOfBlocksException e) {
            final BlockState placed = blockState;
            if (placed.getBlockType().getMaterial().isAir()) {
                throw e;
            }
            this.fetchBlock(placed);
        }
    }
    
    public abstract void fetchBlock(final BlockState blockState) throws BlockBagException;
    
    public void storeBlock(final BlockState blockState) throws BlockBagException {
        this.storeBlock(blockState, 1);
    }
    
    public abstract void storeBlock(final BlockState blockState, final int amount) throws BlockBagException;
    
    public boolean peekBlock(final BlockState blockState) {
        try {
            this.fetchBlock(blockState);
            this.storeBlock(blockState);
            return true;
        }
        catch (final BlockBagException e) {
            return false;
        }
    }
    
    public abstract void flushChanges();
    
    public abstract void addSourcePosition(final Location pos);
    
    public abstract void addSingleSourcePosition(final Location pos);
}
