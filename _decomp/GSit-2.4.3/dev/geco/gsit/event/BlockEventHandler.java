// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.event;

import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.Cancellable;
import org.bukkit.event.block.BlockFadeEvent;
import java.util.ArrayList;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import java.util.Iterator;
import java.util.Set;
import dev.geco.gsit.object.GStopReason;
import java.util.Collection;
import dev.geco.gsit.object.IGPose;
import dev.geco.gsit.object.GSeat;
import java.util.HashSet;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.event.block.BlockPistonEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import dev.geco.gsit.GSitMain;
import org.bukkit.event.Listener;

public class BlockEventHandler implements Listener
{
    private final GSitMain gSitMain;
    
    public BlockEventHandler(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void blockPistonExtendEvent(final BlockPistonExtendEvent event) {
        this.handleBlockPistonEvent((BlockPistonEvent)event, event.getBlocks());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void blockPistonRetractEvent(final BlockPistonRetractEvent event) {
        this.handleBlockPistonEvent((BlockPistonEvent)event, event.getBlocks());
    }
    
    private void handleBlockPistonEvent(final BlockPistonEvent event, final List<Block> blocks) {
        final Set<GSeat> moveList = new HashSet<GSeat>();
        final Set<IGPose> breakList = new HashSet<IGPose>();
        for (final Block block : blocks) {
            moveList.addAll(this.gSitMain.getSitService().getSeatsByBlock(block));
            if (!this.gSitMain.getConfigService().GET_UP_BREAK) {
                continue;
            }
            breakList.addAll(this.gSitMain.getPoseService().getPosesByBlock(block));
        }
        for (final GSeat seat : moveList) {
            this.gSitMain.getSitService().moveSeat(seat, event.getDirection());
        }
        for (final IGPose poseSeat : breakList) {
            this.gSitMain.getPoseService().removePose(poseSeat, GStopReason.BLOCK_BREAK);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void blockExplodeEvent(final BlockExplodeEvent event) {
        this.handleExplodeEvent(event.blockList());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void entityExplodeEvent(final EntityExplodeEvent event) {
        this.handleExplodeEvent(event.blockList());
    }
    
    private void handleExplodeEvent(final List<Block> blocks) {
        if (!this.gSitMain.getConfigService().GET_UP_BREAK) {
            return;
        }
    Label_0026:
        for (final Block block : new ArrayList(blocks)) {
            for (final GSeat seat : this.gSitMain.getSitService().getSeatsByBlock(block)) {
                if (!this.gSitMain.getSitService().removeSeat(seat, GStopReason.BLOCK_BREAK)) {
                    blocks.remove(block);
                    continue Label_0026;
                }
            }
            for (final IGPose poseSeat : this.gSitMain.getPoseService().getPosesByBlock(block)) {
                if (!this.gSitMain.getPoseService().removePose(poseSeat, GStopReason.BLOCK_BREAK)) {
                    blocks.remove(block);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void blockFadeEvent(final BlockFadeEvent event) {
        this.handleBlockEvent((Cancellable)event, event.getBlock());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void leavesDecayEvent(final LeavesDecayEvent event) {
        this.handleBlockEvent((Cancellable)event, event.getBlock());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void blockBurnEvent(final BlockBurnEvent event) {
        this.handleBlockEvent((Cancellable)event, event.getBlock());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void entityChangeBlockEvent(final EntityChangeBlockEvent event) {
        this.handleBlockEvent((Cancellable)event, event.getBlock());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void blockBreakEvent(final BlockBreakEvent event) {
        this.handleBlockEvent((Cancellable)event, event.getBlock());
    }
    
    private void handleBlockEvent(final Cancellable event, final Block block) {
        if (!this.gSitMain.getConfigService().GET_UP_BREAK) {
            return;
        }
        for (final GSeat seat : this.gSitMain.getSitService().getSeatsByBlock(block)) {
            if (!this.gSitMain.getSitService().removeSeat(seat, GStopReason.BLOCK_BREAK)) {
                event.setCancelled(true);
            }
        }
        if (!event.isCancelled()) {
            for (final IGPose poseSeat : this.gSitMain.getPoseService().getPosesByBlock(block)) {
                if (!this.gSitMain.getPoseService().removePose(poseSeat, GStopReason.BLOCK_BREAK)) {
                    event.setCancelled(true);
                }
            }
        }
    }
}
