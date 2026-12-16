// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.debug;

import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockBreakEvent;

public class LoggingBlockBreakEvent extends BlockBreakEvent implements CancelLogging
{
    private final CancelLogger logger;
    
    public LoggingBlockBreakEvent(final Block block, final Player player) {
        super(block, player);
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
