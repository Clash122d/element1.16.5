// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener.debounce;

import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.block.Block;

public class BlockPistonRetractKey
{
    private final Block piston;
    private final Block retract;
    
    public BlockPistonRetractKey(final BlockPistonRetractEvent event) {
        this.piston = event.getBlock();
        this.retract = event.getRetractLocation().getBlock();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BlockPistonRetractKey that = (BlockPistonRetractKey)o;
        return this.piston.equals(that.piston) && this.retract.equals(that.retract);
    }
    
    @Override
    public int hashCode() {
        int result = this.piston.hashCode();
        result = 31 * result + this.retract.hashCode();
        return result;
    }
}
