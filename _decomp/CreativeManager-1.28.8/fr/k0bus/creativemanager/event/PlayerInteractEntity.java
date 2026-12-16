// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import java.util.HashMap;
import fr.k0bus.creativemanager.settings.Protections;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.Listener;

public class PlayerInteractEntity implements Listener
{
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onUse(final PlayerInteractEntityEvent e) {
        final Player p = e.getPlayer();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (Bukkit.getServer().getPluginManager().isPluginEnabled("Citizens") && e.getRightClicked().hasMetadata("NPC")) {
            if (CreativeManager.getSettings().getProtection(Protections.PL_CITIZENS) && !p.hasPermission("creativemanager.bypass.entity")) {
                final HashMap<String, String> replaceMap = new HashMap<String, String>();
                replaceMap.put("{PLUGIN}", "Citizens");
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.plugins", replaceMap));
                e.setCancelled(true);
            }
            return;
        }
        if (CreativeManager.getSettings().getProtection(Protections.ENTITY) && p.getGameMode().equals((Object)GameMode.CREATIVE) && !p.hasPermission("creativemanager.bypass.entity") && !p.hasPermission("creativemanager.bypass.entity") && !p.hasPermission("creativemanager.bypass.entity." + e.getRightClicked().getType().name().toLowerCase())) {
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("permission.entity"));
            }
            e.setCancelled(true);
        }
    }
}
