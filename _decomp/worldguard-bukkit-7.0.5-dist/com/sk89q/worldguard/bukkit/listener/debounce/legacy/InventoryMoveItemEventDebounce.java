// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener.debounce.legacy;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.block.DoubleChest;
import org.bukkit.block.BlockState;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.Cancellable;
import org.bukkit.event.inventory.InventoryMoveItemEvent;

public class InventoryMoveItemEventDebounce extends AbstractEventDebounce<Key>
{
    public InventoryMoveItemEventDebounce(final int debounceTime) {
        super(debounceTime);
    }
    
    public Entry tryDebounce(final InventoryMoveItemEvent event) {
        return super.getEntry(new Key(event), (Cancellable)event);
    }
    
    protected static class Key
    {
        private final Object cause;
        private final Object source;
        private final Object target;
        
        public Key(final InventoryMoveItemEvent event) {
            this.cause = this.transform(event.getInitiator().getHolder());
            this.source = this.transform(event.getSource().getHolder());
            this.target = this.transform(event.getDestination().getHolder());
        }
        
        private Object transform(final InventoryHolder holder) {
            if (holder instanceof BlockState) {
                return new BlockMaterialKey(((BlockState)holder).getBlock());
            }
            if (!(holder instanceof DoubleChest)) {
                return holder;
            }
            final InventoryHolder left = ((DoubleChest)holder).getLeftSide();
            if (left instanceof Chest) {
                return new BlockMaterialKey(((Chest)left).getBlock());
            }
            return holder;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Key key = (Key)o;
            Label_0062: {
                if (this.cause != null) {
                    if (this.cause.equals(key.cause)) {
                        break Label_0062;
                    }
                }
                else if (key.cause == null) {
                    break Label_0062;
                }
                return false;
            }
            Label_0095: {
                if (this.source != null) {
                    if (this.source.equals(key.source)) {
                        break Label_0095;
                    }
                }
                else if (key.source == null) {
                    break Label_0095;
                }
                return false;
            }
            if (this.target != null) {
                if (this.target.equals(key.target)) {
                    return true;
                }
            }
            else if (key.target == null) {
                return true;
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            int result = (this.cause != null) ? this.cause.hashCode() : 0;
            result = 31 * result + ((this.source != null) ? this.source.hashCode() : 0);
            result = 31 * result + ((this.target != null) ? this.target.hashCode() : 0);
            return result;
        }
    }
    
    private static class BlockMaterialKey
    {
        private final Block block;
        private final Material material;
        
        private BlockMaterialKey(final Block block) {
            this.block = block;
            this.material = block.getType();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final BlockMaterialKey that = (BlockMaterialKey)o;
            return this.block.equals(that.block) && this.material == that.material;
        }
        
        @Override
        public int hashCode() {
            int result = this.block.hashCode();
            result = 31 * result + this.material.hashCode();
            return result;
        }
    }
}
