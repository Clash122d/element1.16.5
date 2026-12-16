// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventHandler;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import org.bukkit.GameMode;
import fr.k0bus.creativemanager.settings.Protections;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.Listener;

public class ProjectileThrow implements Listener
{
    @EventHandler(ignoreCancelled = true)
    public void onDrop(final ProjectileLaunchEvent e) {
        final ProjectileSource source = e.getEntity().getShooter();
        if (source instanceof Player) {
            final Player p = (Player)source;
            if (CreativeManager.getSettings().getProtection(Protections.THROW) && p.getGameMode().equals((Object)GameMode.CREATIVE) && !p.hasPermission("creativemanager.bypass.throw")) {
                if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                    K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.throw"));
                }
                e.setCancelled(true);
            }
        }
    }
}
