// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import org.bukkit.GameMode;
import fr.k0bus.creativemanager.settings.Protections;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.Listener;

public class PlayerDrop implements Listener
{
    @EventHandler(ignoreCancelled = true)
    public void onDrop(final PlayerDropItemEvent e) {
        final Player p = e.getPlayer();
        if (CreativeManager.getSettings().getProtection(Protections.DROP) && p.getGameMode().equals((Object)GameMode.CREATIVE) && !p.hasPermission("creativemanager.bypass.drop")) {
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.drop"));
            }
            e.setCancelled(true);
        }
    }
}
