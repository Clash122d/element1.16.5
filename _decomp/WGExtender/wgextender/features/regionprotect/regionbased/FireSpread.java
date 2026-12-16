// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect.regionbased;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import wgextender.utils.WGRegionUtils;
import org.bukkit.Material;
import org.bukkit.event.block.BlockSpreadEvent;
import wgextender.Config;
import org.bukkit.event.Listener;

public class FireSpread implements Listener
{
    protected final Config config;
    
    public FireSpread(final Config config) {
        this.config = config;
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onBlockIgniteBySpread(final BlockSpreadEvent event) {
        if (event.getNewState().getType() == Material.FIRE) {
            if (this.config.checkFireSpreadToRegion && !WGRegionUtils.isInTheSameRegionOrWild(event.getSource().getLocation(), event.getBlock().getLocation())) {
                event.setCancelled(true);
            }
            if (this.config.disableFireSpreadInRegion && WGRegionUtils.isInTheSameRegion(event.getSource().getLocation(), event.getBlock().getLocation())) {
                event.setCancelled(true);
            }
        }
    }
}
