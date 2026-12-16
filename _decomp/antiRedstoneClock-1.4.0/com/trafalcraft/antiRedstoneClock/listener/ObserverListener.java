// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.listener;

import org.bukkit.block.Block;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.trafalcraft.antiRedstoneClock.object.RedstoneClock;
import com.trafalcraft.antiRedstoneClock.exception.DuplicateRedstoneClockObjectException;
import java.util.logging.Level;
import com.trafalcraft.antiRedstoneClock.Main;
import com.trafalcraft.antiRedstoneClock.object.RedstoneClockController;
import org.bukkit.Material;
import com.trafalcraft.antiRedstoneClock.util.CheckTPS;
import org.bukkit.event.block.BlockRedstoneEvent;
import org.bukkit.event.Listener;

public class ObserverListener implements Listener
{
    @EventHandler(priority = EventPriority.LOWEST)
    public void onRedstoneComparatorClock(final BlockRedstoneEvent e) {
        if (CheckTPS.isTpsOK() && e.getOldCurrent() == 0 && e.getBlock().getType() == Material.OBSERVER) {
            if (Util.checkIgnoreWorldsAndRegions(e.getBlock())) {
                return;
            }
            final RedstoneClock redstoneClock = RedstoneClockController.getRedstoneClock(e.getBlock().getLocation());
            if (redstoneClock == null) {
                try {
                    RedstoneClockController.addRedstone(e.getBlock().getLocation());
                }
                catch (final DuplicateRedstoneClockObjectException e2) {
                    Main.getInstance().getLogger().log(Level.SEVERE, "[antiRedstoneClock]", e2);
                }
            }
            else {
                this.updateOrRemoveRedstoneClock(redstoneClock, e.getBlock());
            }
        }
    }
    
    private void updateOrRemoveRedstoneClock(final RedstoneClock redstoneClock, final Block block) {
        if (redstoneClock.getLastStatus() == 1) {
            if (redstoneClock.isTimedOut()) {
                RedstoneClockController.removeRedstoneByObject(redstoneClock);
            }
            else if (redstoneClock.getNumberOfClock() >= Main.getInstance().getConfig().getInt("MaxPulses")) {
                Util.removeRedstoneClock(redstoneClock, block);
            }
            else {
                redstoneClock.addOneToClock();
                redstoneClock.updateStatus(0);
            }
        }
        else {
            redstoneClock.updateStatus(1);
        }
    }
}
