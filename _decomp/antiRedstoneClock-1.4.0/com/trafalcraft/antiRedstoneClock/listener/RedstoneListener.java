// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.listener;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.trafalcraft.antiRedstoneClock.util.CheckTPS;
import org.bukkit.event.block.BlockRedstoneEvent;
import org.bukkit.Material;
import org.bukkit.event.Listener;

public class RedstoneListener implements Listener
{
    private Material repeaterMaterial;
    
    public RedstoneListener(final Material repeaterMaterial) {
        this.repeaterMaterial = repeaterMaterial;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onRedstoneClock(final BlockRedstoneEvent e) {
        if (CheckTPS.isTpsOK() && (e.getBlock().getType() == Material.REDSTONE_WIRE || e.getBlock().getType() == this.repeaterMaterial) && e.getOldCurrent() == 0 && !Util.checkIgnoreWorldsAndRegions(e.getBlock())) {
            Util.checkAndUpdateRedstoneClockState(e.getBlock());
        }
    }
}
