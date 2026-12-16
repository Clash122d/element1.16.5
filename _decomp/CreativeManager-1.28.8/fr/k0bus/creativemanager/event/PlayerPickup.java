// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventHandler;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import fr.k0bus.creativemanager.settings.Protections;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.Listener;

public class PlayerPickup implements Listener
{
    @EventHandler
    public void onPickup(final EntityPickupItemEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.PICKUP)) {
            return;
        }
        if (!(e.getEntity() instanceof Player)) {
            return;
        }
        final Player p = (Player)e.getEntity();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (!p.hasPermission("creativemanager.bypass.pickup")) {
            e.setCancelled(true);
        }
    }
}
