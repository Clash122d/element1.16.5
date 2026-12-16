// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect.regionbased;

import wgextender.utils.WGRegionUtils;
import org.bukkit.Location;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Directional;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.block.BlockFromToEvent;
import wgextender.Config;
import org.bukkit.event.Listener;

public class LiquidFlow implements Listener
{
    protected final Config config;
    
    public LiquidFlow(final Config config) {
        this.config = config;
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onLiquidFlow(final BlockFromToEvent event) {
        final Block b = event.getBlock();
        switch (b.getType()) {
            case LAVA: {
                if (this.config.checkLavaFlow) {
                    this.check(b.getLocation(), event.getToBlock().getLocation(), (Cancellable)event);
                    break;
                }
                break;
            }
            case WATER: {
                if (this.config.checkWaterFlow) {
                    this.check(b.getLocation(), event.getToBlock().getLocation(), (Cancellable)event);
                    break;
                }
                break;
            }
            default: {
                if (this.config.checkOtherLiquidFlow) {
                    this.check(b.getLocation(), event.getToBlock().getLocation(), (Cancellable)event);
                    break;
                }
                break;
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onDispenserDispense(final BlockDispenseEvent event) {
        final Block block = event.getBlock();
        final BlockData blockData = block.getState().getBlockData();
        if (blockData instanceof final Directional directional) {
            final Block nextBlock = block.getRelative(directional.getFacing());
            switch (event.getItem().getType()) {
                case LAVA_BUCKET: {
                    if (this.config.checkLavaFlow) {
                        this.check(block.getLocation(), nextBlock.getLocation(), (Cancellable)event);
                        break;
                    }
                    break;
                }
                case WATER_BUCKET: {
                    if (this.config.checkWaterFlow) {
                        this.check(block.getLocation(), nextBlock.getLocation(), (Cancellable)event);
                        break;
                    }
                    break;
                }
                default: {
                    if (this.config.checkOtherLiquidFlow) {
                        this.check(block.getLocation(), nextBlock.getLocation(), (Cancellable)event);
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    protected void check(final Location source, final Location to, final Cancellable event) {
        if (!WGRegionUtils.isInTheSameRegionOrWild(source, to)) {
            event.setCancelled(true);
        }
    }
}
