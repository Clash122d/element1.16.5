// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.Material;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.logging.Level;
import org.bukkit.PortalType;
import org.bukkit.event.world.PortalCreateEvent;
import org.bukkit.event.EventHandler;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.event.entity.EntityCreatePortalEvent;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public class MVPortalListener implements Listener
{
    private MultiverseCore plugin;
    
    public MVPortalListener(final MultiverseCore core) {
        this.plugin = core;
    }
    
    @EventHandler
    public void entityPortalCreate(final EntityCreatePortalEvent event) {
        if (event.isCancelled() || event.getBlocks().size() == 0) {
            return;
        }
        final MultiverseWorld world = this.plugin.getMVWorldManager().getMVWorld(event.getEntity().getWorld());
        if (world != null && !world.getAllowedPortals().isPortalAllowed(event.getPortalType())) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void portalForm(final PortalCreateEvent event) {
        final MultiverseWorld world = this.plugin.getMVWorldManager().getMVWorld(event.getWorld());
        if (world != null && !world.getAllowedPortals().isPortalAllowed(PortalType.NETHER)) {
            this.plugin.log(Level.FINE, "Cancelling creation of nether portal because portalForm disallows.");
            event.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    public void portalForm(final PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (event.getClickedBlock().getType() != Material.ENDER_PORTAL_FRAME) {
            return;
        }
        if (event.getItem() == null || event.getItem().getType() != Material.EYE_OF_ENDER) {
            return;
        }
        final MultiverseWorld world = this.plugin.getMVWorldManager().getMVWorld(event.getPlayer().getWorld());
        if (world != null && !world.getAllowedPortals().isPortalAllowed(PortalType.ENDER)) {
            this.plugin.log(Level.FINE, "Cancelling creation of ender portal because portalForm disallows.");
            event.setCancelled(true);
        }
    }
}
