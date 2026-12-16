// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.blocks;

import lombok.Generated;
import org.bukkit.block.data.BlockData;

public final class WrappedBlockData
{
    private final BlockPosition position;
    private final BlockData blockData;
    
    @Generated
    public WrappedBlockData(final BlockPosition position, final BlockData blockData) {
        this.position = position;
        this.blockData = blockData;
    }
    
    @Generated
    public BlockPosition getPosition() {
        return this.position;
    }
    
    @Generated
    public BlockData getBlockData() {
        return this.blockData;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WrappedBlockData)) {
            return false;
        }
        final WrappedBlockData other = (WrappedBlockData)o;
        final Object this$position = this.getPosition();
        final Object other$position = other.getPosition();
        Label_0055: {
            if (this$position == null) {
                if (other$position == null) {
                    break Label_0055;
                }
            }
            else if (this$position.equals(other$position)) {
                break Label_0055;
            }
            return false;
        }
        final Object this$blockData = this.getBlockData();
        final Object other$blockData = other.getBlockData();
        if (this$blockData == null) {
            if (other$blockData == null) {
                return true;
            }
        }
        else if (this$blockData.equals(other$blockData)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $position = this.getPosition();
        result = result * 59 + (($position == null) ? 43 : $position.hashCode());
        final Object $blockData = this.getBlockData();
        result = result * 59 + (($blockData == null) ? 43 : $blockData.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "WrappedBlockData(position=" + String.valueOf(this.getPosition()) + ", blockData=" + String.valueOf(this.getBlockData());
    }
}
