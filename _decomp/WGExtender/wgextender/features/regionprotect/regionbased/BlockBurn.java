// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect.regionbased;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import wgextender.utils.WGRegionUtils;
import org.bukkit.event.block.BlockBurnEvent;
import wgextender.Config;
import org.bukkit.event.Listener;

public class BlockBurn implements Listener
{
    protected final Config config;
    
    public BlockBurn(final Config config) {
        this.config = config;
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onBlockBurn(final BlockBurnEvent event) {
        if (!this.config.disableBlockBurnInRegion) {
            return;
        }
        if (WGRegionUtils.isInWGRegion(event.getBlock().getLocation())) {
            event.setCancelled(true);
        }
    }
}
