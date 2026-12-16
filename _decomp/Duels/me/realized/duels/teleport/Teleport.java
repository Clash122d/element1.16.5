// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.teleport;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.realized.duels.arena.ArenaImpl;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import me.realized.duels.util.metadata.MetadataUtil;
import me.realized.duels.util.Log;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import me.realized.duels.hook.hooks.EssentialsHook;
import me.realized.duels.DuelsPlugin;
import org.bukkit.event.Listener;
import me.realized.duels.util.Loadable;

public final class Teleport implements Loadable, Listener
{
    public static final String METADATA_KEY = "Duels-Teleport";
    private final DuelsPlugin plugin;
    private EssentialsHook essentials;
    
    public Teleport(final DuelsPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void handleLoad() {
        this.essentials = this.plugin.getHookManager().getHook(EssentialsHook.class);
        this.plugin.doSyncAfter(() -> this.plugin.registerListener((Listener)this), 1L);
    }
    
    @Override
    public void handleUnload() {
    }
    
    public void tryTeleport(final Player player, final Location location) {
        if (location == null || location.getWorld() == null) {
            Log.warn((Loadable)this, "Could not teleport " + player.getName() + "! Location is null");
            return;
        }
        if (this.essentials != null) {
            this.essentials.setBackLocation(player, location);
        }
        MetadataUtil.put((Plugin)this.plugin, (Entity)player, "Duels-Teleport", location.clone());
        if (!player.teleport(location)) {
            Log.warn((Loadable)this, "Could not teleport " + player.getName() + "! Player is dead or is vehicle");
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void on(final PlayerTeleportEvent event) {
        final Player player = event.getPlayer();
        final Object value = MetadataUtil.removeAndGet((Plugin)this.plugin, (Entity)player, "Duels-Teleport");
        if (value != null) {
            event.setTo((Location)value);
            event.setCancelled(false);
            return;
        }
        final ArenaImpl playerArena = this.plugin.getArenaManager().get(event.getPlayer());
        final boolean isRestrictedTeleportCause = event.getCause() == PlayerTeleportEvent.TeleportCause.COMMAND || event.getCause() == PlayerTeleportEvent.TeleportCause.PLUGIN;
        if (playerArena != null && isRestrictedTeleportCause) {
            final boolean isTeleportInArena = playerArena.getPositions().values().stream().anyMatch(p -> p.getWorld().equals(event.getTo().getWorld()) && event.getTo().distance(p) < 100.0);
            if (!isTeleportInArena) {
                event.setCancelled(true);
            }
        }
    }
}
