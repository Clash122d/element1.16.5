// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.GameMode;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.Listener;

public class PlayerDeath implements Listener
{
    @EventHandler
    public void onPlayerDeath(final PlayerDeathEvent e) {
        final Player p = e.getEntity();
        if (p.getGameMode().equals((Object)GameMode.CREATIVE) && !p.hasPermission("creativemanager.bypass.deathdrop")) {
            e.setDroppedExp(0);
            e.getDrops().clear();
        }
    }
}
