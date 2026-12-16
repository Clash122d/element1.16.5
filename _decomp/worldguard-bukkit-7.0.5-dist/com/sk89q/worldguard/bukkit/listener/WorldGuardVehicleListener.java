// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener;

import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Iterator;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.config.ConfigurationManager;
import org.bukkit.World;
import org.bukkit.entity.Vehicle;
import org.bukkit.util.Vector;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.util.Locations;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.plugin.Plugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.event.Listener;

public class WorldGuardVehicleListener implements Listener
{
    private WorldGuardPlugin plugin;
    
    public WorldGuardVehicleListener(final WorldGuardPlugin plugin) {
        this.plugin = plugin;
    }
    
    public void registerEvents() {
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler
    public void onVehicleMove(final VehicleMoveEvent event) {
        final Vehicle vehicle = event.getVehicle();
        if (vehicle.getPassengers().isEmpty()) {
            return;
        }
        final List<Player> playerPassengers = (List<Player>)vehicle.getPassengers().stream().filter(ent -> ent instanceof Player).map(ent -> (Player)ent).collect(Collectors.toList());
        if (playerPassengers.isEmpty()) {
            return;
        }
        final World world = vehicle.getWorld();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final WorldConfiguration wcfg = cfg.get(BukkitAdapter.adapt(world));
        if (wcfg.useRegions && Locations.isDifferentBlock(BukkitAdapter.adapt(event.getFrom()), BukkitAdapter.adapt(event.getTo()))) {
            for (final Player player : playerPassengers) {
                final LocalPlayer localPlayer = this.plugin.wrapPlayer(player);
                final Location lastValid;
                if ((lastValid = WorldGuard.getInstance().getPlatform().getSessionManager().get(localPlayer).testMoveTo(localPlayer, BukkitAdapter.adapt(event.getTo()), MoveType.RIDE)) != null) {
                    vehicle.setVelocity(new Vector(0, 0, 0));
                    vehicle.teleport(event.getFrom());
                    if (Locations.isDifferentBlock(lastValid, BukkitAdapter.adapt(event.getFrom()))) {
                        final Vector dir = player.getLocation().getDirection();
                        player.teleport(BukkitAdapter.adapt(lastValid).setDirection(dir));
                    }
                }
            }
        }
    }
}
