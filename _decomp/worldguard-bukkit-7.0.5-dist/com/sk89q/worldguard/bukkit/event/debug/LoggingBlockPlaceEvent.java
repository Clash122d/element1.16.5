// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.debug;

import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.BlockState;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPlaceEvent;

public class LoggingBlockPlaceEvent extends BlockPlaceEvent implements CancelLogging
{
    private final CancelLogger logger;
    
    public LoggingBlockPlaceEvent(final Block placedBlock, final BlockState replacedBlockState, final Block placedAgainst, final ItemStack itemInHand, final Player thePlayer, final boolean canBuild) {
        super(placedBlock, replacedBlockState, placedAgainst, itemInHand, thePlayer, canBuild);
        this.logger = new CancelLogger();
    }
    
    public List<CancelAttempt> getCancels() {
        return this.logger.getCancels();
    }
    
    public void setCancelled(final boolean cancel) {
        this.logger.log(this.isCancelled(), cancel, new Exception().getStackTrace());
        super.setCancelled(cancel);
    }
}
