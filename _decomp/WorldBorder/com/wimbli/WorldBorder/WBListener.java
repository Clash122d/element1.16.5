// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.Listener;

public class WBListener implements Listener
{
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPlayerTeleport(final PlayerTeleportEvent event) {
        if (Config.KnockBack() == 0.0) {
            return;
        }
        if (Config.Debug()) {
            Config.log("Teleport cause: " + event.getCause().toString());
        }
        final Location newLoc = BorderCheckTask.checkPlayer(event.getPlayer(), event.getTo(), true, true);
        if (newLoc != null) {
            if (event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL && Config.getDenyEnderpearl()) {
                event.setCancelled(true);
                return;
            }
            event.setTo(newLoc);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPlayerPortal(final PlayerPortalEvent event) {
        if (Config.KnockBack() == 0.0 || !Config.portalRedirection()) {
            return;
        }
        final Location newLoc = BorderCheckTask.checkPlayer(event.getPlayer(), event.getTo(), true, false);
        if (newLoc != null) {
            event.setTo(newLoc);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onChunkLoad(final ChunkLoadEvent event) {
        if (Config.isBorderTimerRunning()) {
            return;
        }
        Config.logWarn("Border-checking task was not running! Something on your server apparently killed it. It will now be restarted.");
        Config.StartBorderTimer();
    }
}
