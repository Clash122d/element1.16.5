// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit;

import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import me.neznamy.tab.api.TabPlayer;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.neznamy.tab.shared.TAB;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.Listener;

public class BukkitEventListener implements Listener
{
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onQuit(final PlayerQuitEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        TAB.getInstance().getCPUManager().runTask("processing PlayerQuitEvent", () -> TAB.getInstance().getFeatureManager().onQuit(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId())));
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(final PlayerJoinEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        TAB.getInstance().getCPUManager().runTask("processing PlayerJoinEvent", () -> TAB.getInstance().getFeatureManager().onJoin(new BukkitTabPlayer(e.getPlayer())));
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onWorldChange(final PlayerChangedWorldEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        TAB.getInstance().getCPUManager().runTask("processing PlayerChangedWorldEvent", () -> TAB.getInstance().getFeatureManager().onWorldChange(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId()), e.getPlayer().getWorld().getName()));
    }
    
    @EventHandler
    public void onCommand(final PlayerCommandPreprocessEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        if (TAB.getInstance().getFeatureManager().onCommand(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId()), e.getMessage())) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onRespawn(final PlayerRespawnEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        TAB.getInstance().getCPUManager().runTask("processing PlayerRespawnEvent", () -> TAB.getInstance().getFeatureManager().onRespawn(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId())));
    }
}
