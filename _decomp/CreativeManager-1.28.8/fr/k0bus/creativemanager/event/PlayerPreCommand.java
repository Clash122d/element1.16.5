// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import fr.k0bus.creativemanager.utils.SearchUtils;
import org.bukkit.GameMode;
import fr.k0bus.creativemanager.settings.Protections;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class PlayerPreCommand implements Listener
{
    final CreativeManager plugin;
    
    public PlayerPreCommand(final CreativeManager plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerCommand(final PlayerCommandPreprocessEvent e) {
        if (!CreativeManager.getSettings().getProtection(Protections.COMMANDS)) {
            return;
        }
        if (!e.getPlayer().getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (e.getPlayer().hasPermission("creativemanager.bypass.blacklist.commands")) {
            return;
        }
        final String cmd = e.getMessage().toLowerCase().substring(1);
        if (SearchUtils.inList(CreativeManager.getSettings().getCommandBL(), cmd)) {
            e.setCancelled(true);
            if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                K0busCore.sendMessage((HumanEntity)e.getPlayer(), CreativeManager.TAG + CreativeManager.getLang().getString("blacklist.commands"));
            }
        }
    }
}
