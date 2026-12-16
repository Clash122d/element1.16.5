// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.listeners;

import org.bukkit.event.player.PlayerTeleportEvent;
import eu.decentsoftware.holograms.api.Settings;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import eu.decentsoftware.holograms.api.Lang;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import org.bukkit.event.player.PlayerJoinEvent;
import eu.decentsoftware.holograms.api.DecentHolograms;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final DecentHolograms decentHolograms;
    
    public PlayerListener(final DecentHolograms decentHolograms) {
        this.decentHolograms = decentHolograms;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        S.async(() -> this.decentHolograms.getHologramManager().updateVisibility(player));
        S.sync(() -> this.decentHolograms.getPacketListener().hook(player), 20L);
        if (this.decentHolograms.isUpdateAvailable() && player.hasPermission("dh.admin")) {
            Lang.sendUpdateMessage((CommandSender)player);
        }
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent e) {
        final Player player = e.getPlayer();
        S.async(() -> this.decentHolograms.getHologramManager().onQuit(player));
        S.sync(() -> this.decentHolograms.getPacketListener().unhook(player));
    }
    
    @EventHandler
    public void onRespawn(final PlayerRespawnEvent e) {
        if (Settings.UPDATE_VISIBILITY_ON_TELEPORT) {
            S.async(() -> this.decentHolograms.getHologramManager().hideAll(e.getPlayer()));
        }
    }
    
    @EventHandler
    public void onTeleport(final PlayerTeleportEvent e) {
        if (Settings.UPDATE_VISIBILITY_ON_TELEPORT) {
            S.async(() -> this.decentHolograms.getHologramManager().hideAll(e.getPlayer()));
        }
    }
}
