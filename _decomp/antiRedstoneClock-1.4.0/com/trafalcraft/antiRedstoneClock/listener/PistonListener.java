// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.listener;

import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import com.trafalcraft.antiRedstoneClock.object.RedstoneClock;
import com.trafalcraft.antiRedstoneClock.exception.DuplicateRedstoneClockObjectException;
import java.util.logging.Level;
import com.trafalcraft.antiRedstoneClock.Main;
import com.trafalcraft.antiRedstoneClock.object.RedstoneClockController;
import com.trafalcraft.antiRedstoneClock.util.CheckTPS;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.Listener;

public class PistonListener implements Listener
{
    @EventHandler
    public void onPistonExtendEvent(final BlockPistonExtendEvent e) {
        if (!CheckTPS.isTpsOK() && Util.checkIgnoreWorldsAndRegions(e.getBlock())) {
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
        else if (!redstoneClock.getDetected()) {
            this.updateOrRemoveRedstoneClock(redstoneClock, e.getBlock());
        }
    }
    
    private void updateOrRemoveRedstoneClock(final RedstoneClock redstoneClock, final Block block) {
        if (redstoneClock.getLastStatus() == 1) {
            if (!redstoneClock.isTimedOut()) {
                if (redstoneClock.getNumberOfClock() >= Main.getInstance().getConfig().getInt("MaxPulses")) {
                    Util.removeRedstoneClock(redstoneClock, block);
                }
                else {
                    redstoneClock.addOneToClock();
                    redstoneClock.updateStatus(0);
                }
            }
            else {
                RedstoneClockController.removeRedstoneByObject(redstoneClock);
            }
        }
    }
    
    @EventHandler
    public void onPistonRetractEvent(final BlockPistonRetractEvent e) {
        if (CheckTPS.isTpsOK()) {
            final RedstoneClock redstoneClock = RedstoneClockController.getRedstoneClock(e.getBlock().getLocation());
            if (redstoneClock != null) {
                redstoneClock.updateStatus(1);
            }
        }
    }
}
