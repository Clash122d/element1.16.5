// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.listeners;

import me.realized.duels.arena.MatchImpl;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.api.spectate.SpectateManager;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.command.CommandSender;
import java.util.Collection;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.EventPriority;
import ru.elementcraft.rtp.events.PlayerRTPEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.spectate.SpectateManagerImpl;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Lang;
import org.bukkit.event.Listener;

public class TeleportListener implements Listener
{
    private final Lang lang;
    private final ArenaManagerImpl arenaManager;
    private final SpectateManagerImpl spectateManager;
    
    public TeleportListener(final DuelsPlugin plugin) {
        this.lang = plugin.getLang();
        this.arenaManager = plugin.getArenaManager();
        this.spectateManager = plugin.getSpectateManager();
        if (plugin.getConfiguration().isPreventTpToMatchPlayers()) {
            Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
        }
    }
    
    private boolean isSimilar(final Location first, final Location second) {
        return Math.abs(first.getX() - second.getX()) + Math.abs(first.getY() - second.getY()) + Math.abs(first.getZ() - second.getZ()) < 5.0;
    }
    
    @EventHandler
    public void onTeleport(final PlayerPortalEvent e) {
        final Player player = e.getPlayer();
        if (this.arenaManager.isInMatch(player)) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    void on(final PlayerRTPEvent event) {
        final Player player = event.getPlayer();
        if (!this.arenaManager.isInMatch(player)) {
            return;
        }
        event.setCancelled(true);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void on(final PlayerTeleportEvent event) {
        final Player player = event.getPlayer();
        if (player.isOp() || player.isDead() || player.hasPermission("duels.admin") || player.hasPermission("duels.teleport.bypass") || player.hasMetadata("Duels-Teleport") || this.arenaManager.isInMatch(player) || this.spectateManager.isSpectating(player)) {
            return;
        }
        final Location to = event.getTo();
        final Set<Player> players = this.arenaManager.getPlayers();
        players.addAll(this.spectateManager.getAllSpectators());
        for (final Player target : players) {
            if (target != null && !player.equals(target) && target.isOnline()) {
                if (!this.isSimilar(target.getLocation(), to)) {
                    continue;
                }
                final SpectateManager.Result result = this.spectateManager.startSpectatingTeleport(player, target);
                switch (result) {
                    case EVENT_CANCELLED: {
                        continue;
                    }
                    case IN_MATCH: {
                        this.lang.sendMessage((CommandSender)player, "ERROR.spectate.already-spectating.sender", new Object[0]);
                        continue;
                    }
                    case SUCCESS: {
                        final ArenaImpl arena = this.arenaManager.get(target);
                        if (arena == null) {
                            continue;
                        }
                        final MatchImpl match = arena.getMatch();
                        if (match == null) {
                            continue;
                        }
                        final String kit = (match.getKit() != null) ? match.getKit().getName() : this.lang.getMessage("GENERAL.none");
                        this.lang.sendMessage((CommandSender)player, "COMMAND.spectate.start-spectate", "name", target.getName(), "opponent", arena.getOpponent(target).getName(), "kit", kit, "arena", arena.getName(), "bet_amount", match.getBet());
                    }
                }
            }
        }
    }
}
