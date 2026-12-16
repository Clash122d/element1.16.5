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

public class ComparatorListener implements Listener
{
    private Material comparatorMaterial;
    
    public ComparatorListener(final Material comparatorMaterial) {
        this.comparatorMaterial = comparatorMaterial;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onRedstoneComparatorClock(final BlockRedstoneEvent e) {
        if (CheckTPS.isTpsOK() && this.comparatorMaterial == e.getBlock().getType() && e.getOldCurrent() == 0 && !Util.checkIgnoreWorldsAndRegions(e.getBlock())) {
            Util.checkAndUpdateRedstoneClockState(e.getBlock());
        }
    }
}
