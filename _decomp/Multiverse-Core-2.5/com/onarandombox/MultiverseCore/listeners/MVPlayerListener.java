// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.GameMode;
import com.dumptruckman.minecraft.util.Logging;
import org.bukkit.plugin.Plugin;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import com.onarandombox.MultiverseCore.api.MultiverseWorld;
import org.bukkit.World;
import org.bukkit.event.Event;
import com.onarandombox.MultiverseCore.event.MVRespawnEvent;
import java.util.logging.Level;
import org.bukkit.event.player.PlayerRespawnEvent;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import com.onarandombox.MultiverseCore.utils.PermissionTools;
import com.onarandombox.MultiverseCore.api.MVWorldManager;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.event.Listener;

public class MVPlayerListener implements Listener
{
    private final MultiverseCore plugin;
    private final MVWorldManager worldManager;
    private final PermissionTools pt;
    private final Map<String, String> playerWorld;
    
    public MVPlayerListener(final MultiverseCore plugin) {
        this.playerWorld = new ConcurrentHashMap<String, String>();
        this.plugin = plugin;
        this.worldManager = plugin.getMVWorldManager();
        this.pt = new PermissionTools(plugin);
    }
    
    public Map<String, String> getPlayerWorld() {
        return this.playerWorld;
    }
    
    @EventHandler(priority = EventPriority.LOW)
    public void playerRespawn(final PlayerRespawnEvent event) {
        World world = event.getPlayer().getWorld();
        final MultiverseWorld mvWorld = this.worldManager.getMVWorld(world.getName());
        if (mvWorld == null) {
            return;
        }
        if (mvWorld.getBedRespawn() && event.isBedSpawn()) {
            this.plugin.log(Level.FINE, "Spawning " + event.getPlayer().getName() + " at their bed");
            return;
        }
        MultiverseWorld respawnWorld = null;
        if (this.worldManager.isMVWorld(mvWorld.getRespawnToWorld())) {
            respawnWorld = this.worldManager.getMVWorld(mvWorld.getRespawnToWorld());
        }
        if (respawnWorld != null) {
            world = respawnWorld.getCBWorld();
        }
        final Location respawnLocation = this.getMostAccurateRespawnLocation(world);
        final MVRespawnEvent respawnEvent = new MVRespawnEvent(respawnLocation, event.getPlayer(), "compatability");
        this.plugin.getServer().getPluginManager().callEvent((Event)respawnEvent);
        event.setRespawnLocation(respawnEvent.getPlayersRespawnLocation());
    }
    
    private Location getMostAccurateRespawnLocation(final World w) {
        final MultiverseWorld mvw = this.worldManager.getMVWorld(w.getName());
        if (mvw != null) {
            return mvw.getSpawnLocation();
        }
        return w.getSpawnLocation();
    }
    
    @EventHandler
    public void playerJoin(final PlayerJoinEvent event) {
        final Player p = event.getPlayer();
        if (!p.hasPlayedBefore()) {
            this.plugin.log(Level.FINER, "Player joined for the FIRST time!");
            if (this.plugin.getMVConfig().getFirstSpawnOverride()) {
                this.plugin.log(Level.FINE, "Moving NEW player to(firstspawnoverride): " + this.worldManager.getFirstSpawnWorld().getSpawnLocation());
                this.sendPlayerToDefaultWorld(p);
            }
            return;
        }
        this.plugin.log(Level.FINER, "Player joined AGAIN!");
        if (this.plugin.getMVConfig().getEnforceAccess() && !this.plugin.getMVPerms().hasPermission((CommandSender)p, "multiverse.access." + p.getWorld().getName(), false)) {
            p.sendMessage("[MV] - Sorry you can't be in this world anymore!");
            this.sendPlayerToDefaultWorld(p);
        }
        this.handleGameModeAndFlight(event.getPlayer(), event.getPlayer().getWorld());
        this.playerWorld.put(p.getName(), p.getWorld().getName());
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void playerChangedWorld(final PlayerChangedWorldEvent event) {
        this.handleGameModeAndFlight(event.getPlayer(), event.getPlayer().getWorld());
        this.playerWorld.put(event.getPlayer().getName(), event.getPlayer().getWorld().getName());
    }
    
    @EventHandler
    public void playerQuit(final PlayerQuitEvent event) {
        this.plugin.removePlayerSession(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void playerTeleport(final PlayerTeleportEvent event) {
        this.plugin.log(Level.FINER, "Got teleport event for player '" + event.getPlayer().getName() + "' with cause '" + event.getCause() + "'");
        if (event.isCancelled()) {
            return;
        }
        final Player teleportee = event.getPlayer();
        CommandSender teleporter = null;
        final String teleporterName = MultiverseCore.getPlayerTeleporter(teleportee.getName());
        if (teleporterName != null) {
            if (teleporterName.equals("CONSOLE")) {
                this.plugin.log(Level.FINER, "We know the teleporter is the console! Magical!");
                teleporter = (CommandSender)this.plugin.getServer().getConsoleSender();
            }
            else {
                teleporter = (CommandSender)this.plugin.getServer().getPlayer(teleporterName);
            }
        }
        this.plugin.log(Level.FINER, "Inferred sender '" + teleporter + "' from name '" + teleporterName + "', fetched from name '" + teleportee.getName() + "'");
        final MultiverseWorld fromWorld = this.worldManager.getMVWorld(event.getFrom().getWorld().getName());
        final MultiverseWorld toWorld = this.worldManager.getMVWorld(event.getTo().getWorld().getName());
        if (toWorld == null) {
            this.plugin.log(Level.FINE, "Player '" + teleportee.getName() + "' is teleporting to world '" + event.getTo().getWorld().getName() + "' which is not managed by Multiverse-Core.  No further " + "actions will be taken by Multiverse-Core.");
            return;
        }
        if (event.getFrom().getWorld().equals(event.getTo().getWorld())) {
            this.plugin.log(Level.FINER, "Player '" + teleportee.getName() + "' is teleporting to the same world.");
            this.stateSuccess(teleportee.getName(), toWorld.getAlias());
            return;
        }
        event.setCancelled(!this.pt.playerHasMoneyToEnter(fromWorld, toWorld, teleporter, teleportee, true));
        if (event.isCancelled() && teleporter != null) {
            this.plugin.log(Level.FINE, "Player '" + teleportee.getName() + "' was DENIED ACCESS to '" + toWorld.getAlias() + "' because '" + teleporter.getName() + "' don't have the FUNDS required to enter it.");
            return;
        }
        if (this.plugin.getMVConfig().getEnforceAccess()) {
            event.setCancelled(!this.pt.playerCanGoFromTo(fromWorld, toWorld, teleporter, teleportee));
            if (event.isCancelled() && teleporter != null) {
                this.plugin.log(Level.FINE, "Player '" + teleportee.getName() + "' was DENIED ACCESS to '" + toWorld.getAlias() + "' because '" + teleporter.getName() + "' don't have: multiverse.access." + event.getTo().getWorld().getName());
                return;
            }
        }
        else {
            this.plugin.log(Level.FINE, "Player '" + teleportee.getName() + "' was allowed to go to '" + toWorld.getAlias() + "' because enforceaccess is off.");
        }
        if (toWorld.getPlayerLimit() > -1 && toWorld.getCBWorld().getPlayers().size() >= toWorld.getPlayerLimit() && !this.pt.playerCanBypassPlayerLimit(toWorld, teleporter, teleportee)) {
            this.plugin.log(Level.FINE, "Player '" + teleportee.getName() + "' was DENIED ACCESS to '" + toWorld.getAlias() + "' because the world is full and '" + teleporter.getName() + "' doesn't have: mv.bypass.playerlimit." + event.getTo().getWorld().getName());
            event.setCancelled(true);
            return;
        }
        this.stateSuccess(teleportee.getName(), toWorld.getAlias());
    }
    
    private void stateSuccess(final String playerName, final String worldName) {
        this.plugin.log(Level.FINE, "MV-Core is allowing Player '" + playerName + "' to go to '" + worldName + "'.");
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void playerPortalCheck(final PlayerPortalEvent event) {
        if (event.isCancelled() || event.getFrom() == null) {
            return;
        }
        if (event.getFrom().getWorld().getBlockAt(event.getFrom()).getType() != Material.PORTAL) {
            final Location newloc = this.plugin.getSafeTTeleporter().findPortalBlockNextTo(event.getFrom());
            if (newloc != null) {
                event.setFrom(newloc);
            }
        }
        if (event.getTo() == null) {
            return;
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void playerPortal(final PlayerPortalEvent event) {
        if (event.isCancelled() || event.getFrom() == null) {
            return;
        }
        if (event.getTo() == null) {
            return;
        }
        final MultiverseWorld fromWorld = this.worldManager.getMVWorld(event.getFrom().getWorld().getName());
        final MultiverseWorld toWorld = this.worldManager.getMVWorld(event.getTo().getWorld().getName());
        if (event.getFrom().getWorld().equals(event.getTo().getWorld())) {
            this.plugin.log(Level.FINER, "Player '" + event.getPlayer().getName() + "' is portaling to the same world.");
            return;
        }
        event.setCancelled(!this.pt.playerHasMoneyToEnter(fromWorld, toWorld, (CommandSender)event.getPlayer(), event.getPlayer(), true));
        if (event.isCancelled()) {
            this.plugin.log(Level.FINE, "Player '" + event.getPlayer().getName() + "' was DENIED ACCESS to '" + event.getTo().getWorld().getName() + "' because they don't have the FUNDS required to enter.");
            return;
        }
        if (this.plugin.getMVConfig().getEnforceAccess()) {
            event.setCancelled(!this.pt.playerCanGoFromTo(fromWorld, toWorld, (CommandSender)event.getPlayer(), event.getPlayer()));
            if (event.isCancelled()) {
                this.plugin.log(Level.FINE, "Player '" + event.getPlayer().getName() + "' was DENIED ACCESS to '" + event.getTo().getWorld().getName() + "' because they don't have: multiverse.access." + event.getTo().getWorld().getName());
            }
        }
        else {
            this.plugin.log(Level.FINE, "Player '" + event.getPlayer().getName() + "' was allowed to go to '" + event.getTo().getWorld().getName() + "' because enforceaccess is off.");
        }
        if (!this.plugin.getMVConfig().isUsingDefaultPortalSearch() && event.getPortalTravelAgent() != null) {
            event.getPortalTravelAgent().setSearchRadius(this.plugin.getMVConfig().getPortalSearchRadius());
        }
    }
    
    private void sendPlayerToDefaultWorld(final Player player) {
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                player.teleport(MVPlayerListener.this.plugin.getMVWorldManager().getFirstSpawnWorld().getSpawnLocation());
            }
        }, 1L);
    }
    
    private void handleGameModeAndFlight(final Player player, final World world) {
        final MultiverseWorld mvWorld = this.worldManager.getMVWorld(world.getName());
        if (mvWorld != null) {
            this.handleGameModeAndFlight(player, mvWorld);
        }
        else {
            this.plugin.log(Level.FINER, "Not handling gamemode and flight for world '" + world.getName() + "' not managed by Multiverse.");
        }
    }
    
    public void handleGameModeAndFlight(final Player player, final MultiverseWorld world) {
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!MVPlayerListener.this.pt.playerCanIgnoreGameModeRestriction(world, player)) {
                    if (player.getWorld() == world.getCBWorld()) {
                        Logging.fine("Handling gamemode for player: %s, Changing to %s", player.getName(), world.getGameMode().toString());
                        Logging.finest("From World: %s", player.getWorld());
                        Logging.finest("To World: %s", world);
                        player.setGameMode(world.getGameMode());
                        if (player.getAllowFlight() && !world.getAllowFlight() && player.getGameMode() != GameMode.CREATIVE) {
                            player.setAllowFlight(false);
                            if (player.isFlying()) {
                                player.setFlying(false);
                            }
                        }
                        else if (world.getAllowFlight() && player.getGameMode() == GameMode.CREATIVE) {
                            player.setAllowFlight(true);
                        }
                    }
                    else {
                        Logging.fine("The gamemode/allowfly was NOT changed for player '%s' because he is now in world '%s' instead of world '%s'", player.getName(), player.getWorld().getName(), world.getName());
                    }
                }
                else {
                    MVPlayerListener.this.plugin.log(Level.FINE, "Player: " + player.getName() + " is IMMUNE to gamemode changes!");
                }
            }
        }, 1L);
    }
}
