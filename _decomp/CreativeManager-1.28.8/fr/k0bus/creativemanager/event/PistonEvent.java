// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.Location;
import fr.k0bus.creativemanager.log.BlockLog;
import java.util.Iterator;
import java.util.Collections;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.EventHandler;
import java.util.List;
import org.bukkit.block.BlockFace;
import java.util.Collection;
import org.bukkit.block.Block;
import java.util.ArrayList;
import org.bukkit.event.block.BlockPistonExtendEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class PistonEvent implements Listener
{
    private final CreativeManager plugin;
    
    public PistonEvent(final CreativeManager instance) {
        this.plugin = instance;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onExtend(final BlockPistonExtendEvent event) {
        final BlockFace pistonDirection = event.getDirection();
        final List<Block> blocks = new ArrayList<Block>(event.getBlocks());
        this.pistonCheck(pistonDirection, blocks);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onRetract(final BlockPistonRetractEvent event) {
        final BlockFace pistonDirection = event.getDirection();
        final List<Block> blocks = new ArrayList<Block>(event.getBlocks());
        this.pistonCheck(pistonDirection, blocks);
    }
    
    private void pistonCheck(final BlockFace blockFace, final List<Block> blocks) {
        Collections.reverse(blocks);
        for (final Block toMoveBlock : blocks) {
            final BlockLog blockLog = this.plugin.getDataManager().getBlockFrom(toMoveBlock.getLocation());
            if (blockLog != null && blockLog.isCreative()) {
                final Location movedBlock = toMoveBlock.getRelative(blockFace).getLocation();
                this.plugin.getDataManager().moveBlock(toMoveBlock.getLocation(), movedBlock);
            }
        }
    }
}
