// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.debug;

import org.bukkit.event.Event;
import java.util.List;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.block.Action;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;

public class LoggingPlayerInteractEvent extends PlayerInteractEvent implements CancelLogging
{
    private final CancelLogger logger;
    
    public LoggingPlayerInteractEvent(final Player who, final Action action, final ItemStack item, final Block clickedBlock, final BlockFace clickedFace) {
        super(who, action, item, clickedBlock, clickedFace);
        this.logger = new CancelLogger();
    }
    
    public List<CancelAttempt> getCancels() {
        return this.logger.getCancels();
    }
    
    public void setUseInteractedBlock(final Event.Result useInteractedBlock) {
        this.logger.log(this.useInteractedBlock() == Event.Result.DENY, useInteractedBlock == Event.Result.DENY, new Exception().getStackTrace());
        super.setUseInteractedBlock(useInteractedBlock);
    }
    
    public void setUseItemInHand(final Event.Result useItemInHand) {
        this.logger.log(this.useItemInHand() == Event.Result.DENY, useItemInHand == Event.Result.DENY, new Exception().getStackTrace());
        super.setUseItemInHand(useItemInHand);
    }
    
    public void setCancelled(final boolean cancel) {
        this.logger.log(this.isCancelled(), cancel, new Exception().getStackTrace());
        super.setCancelled(cancel);
    }
}
