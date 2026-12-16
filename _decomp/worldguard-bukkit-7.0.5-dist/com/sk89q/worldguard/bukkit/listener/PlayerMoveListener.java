// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.spigotmc.event.entity.EntityMountEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;
import org.bukkit.entity.Horse;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.EventHandler;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.plugin.PluginManager;
import com.sk89q.worldguard.bukkit.paperlib.PaperLib;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

public class PlayerMoveListener implements Listener
{
    private final WorldGuardPlugin plugin;
    
    public PlayerMoveListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        if (WorldGuard.getInstance().getPlatform().getGlobalStateManager().usePlayerMove) {
            final PluginManager pm = this.plugin.getServer().getPluginManager();
            pm.registerEvents((Listener)this, (Plugin)this.plugin);
            if (PaperLib.isSpigot()) {
                pm.registerEvents((Listener)new EntityMountListener(), (Plugin)this.plugin);
            }
        }
    }
    
    @EventHandler
    public void onPlayerRespawn(final PlayerRespawnEvent event) {
        final LocalPlayer player = this.plugin.wrapPlayer(event.getPlayer());
        final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().get(player);
        session.testMoveTo(player, BukkitAdapter.adapt(event.getRespawnLocation()), MoveType.RESPAWN, true);
    }
    
    @EventHandler
    public void onVehicleEnter(final VehicleEnterEvent event) {
        final Entity entity = event.getEntered();
        if (entity instanceof Player) {
            final LocalPlayer player = this.plugin.wrapPlayer((Player)entity);
            final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().get(player);
            if (null != session.testMoveTo(player, BukkitAdapter.adapt(event.getVehicle().getLocation()), MoveType.EMBARK, true)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerMove(final PlayerMoveEvent event) {
        final Location from = event.getFrom();
        final Location to = event.getTo();
        if (from.getBlockX() == to.getBlockX() && from.getBlockY() == to.getBlockY() && from.getBlockZ() == to.getBlockZ()) {
            return;
        }
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().get(localPlayer);
        MoveType moveType = MoveType.MOVE;
        if (event.getPlayer().isGliding()) {
            moveType = MoveType.GLIDE;
        }
        else if (event.getPlayer().isSwimming()) {
            moveType = MoveType.SWIM;
        }
        else if (event.getPlayer().getVehicle() != null && event.getPlayer().getVehicle() instanceof Horse) {
            moveType = MoveType.RIDE;
        }
        final com.sk89q.worldedit.util.Location weLocation = session.testMoveTo(localPlayer, BukkitAdapter.adapt(to), moveType);
        if (weLocation != null) {
            final Location override = BukkitAdapter.adapt(weLocation);
            override.setX(override.getBlockX() + 0.5);
            override.setY((double)override.getBlockY());
            override.setZ(override.getBlockZ() + 0.5);
            override.setPitch(to.getPitch());
            override.setYaw(to.getYaw());
            event.setTo(override.clone());
            final Entity vehicle = player.getVehicle();
            if (vehicle != null) {
                vehicle.eject();
                for (Entity current = vehicle; current != null; current = current.getVehicle()) {
                    current.eject();
                    vehicle.setVelocity(new Vector());
                    if (vehicle instanceof LivingEntity) {
                        vehicle.teleport(override.clone());
                    }
                    else {
                        vehicle.teleport(override.clone().add(0.0, 1.0, 0.0));
                    }
                }
                player.teleport(override.clone().add(0.0, 1.0, 0.0));
                Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, () -> player.teleport(override.clone().add(0.0, 1.0, 0.0)), 1L);
            }
        }
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
        final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().get(localPlayer);
        final com.sk89q.worldedit.util.Location loc = session.testMoveTo(localPlayer, BukkitAdapter.adapt(event.getPlayer().getLocation()), MoveType.OTHER_CANCELLABLE);
        if (loc != null) {
            player.teleport(BukkitAdapter.adapt(loc));
        }
    }
    
    private class EntityMountListener implements Listener
    {
        @EventHandler
        public void onEntityMount(final EntityMountEvent event) {
            final Entity entity = event.getEntity();
            if (entity instanceof Player) {
                final LocalPlayer player = PlayerMoveListener.this.plugin.wrapPlayer((Player)entity);
                final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().get(player);
                if (null != session.testMoveTo(player, BukkitAdapter.adapt(event.getMount().getLocation()), MoveType.EMBARK, true)) {
                    event.setCancelled(true);
                }
            }
        }
    }
}
