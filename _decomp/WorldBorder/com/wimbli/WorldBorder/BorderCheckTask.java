// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import java.util.Collections;
import java.util.LinkedHashSet;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Entity;
import org.bukkit.World;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.Vector;
import org.bukkit.entity.LivingEntity;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import org.bukkit.Bukkit;
import java.util.Set;

public class BorderCheckTask implements Runnable
{
    private static final Set<String> handlingPlayers;
    
    @Override
    public void run() {
        if (Config.KnockBack() == 0.0) {
            return;
        }
        final Collection<Player> players = (Collection<Player>)ImmutableList.copyOf(Bukkit.getServer().getOnlinePlayers());
        for (final Player player : players) {
            checkPlayer(player, null, false, true);
        }
    }
    
    public static Location checkPlayer(final Player player, final Location targetLoc, final boolean returnLocationOnly, final boolean notify) {
        if (player == null || !player.isOnline()) {
            return null;
        }
        final Location loc = (targetLoc == null) ? player.getLocation().clone() : targetLoc;
        if (loc == null) {
            return null;
        }
        final World world = loc.getWorld();
        if (world == null) {
            return null;
        }
        final BorderData border = Config.Border(world.getName());
        if (border == null) {
            return null;
        }
        if (border.insideBorder(loc.getX(), loc.getZ(), Config.ShapeRound())) {
            return null;
        }
        if (Config.isPlayerBypassing(player.getUniqueId()) || BorderCheckTask.handlingPlayers.contains(player.getName().toLowerCase())) {
            return null;
        }
        BorderCheckTask.handlingPlayers.add(player.getName().toLowerCase());
        final Location newLoc = newLocation(player, loc, border, notify);
        boolean handlingVehicle = false;
        if (player.isInsideVehicle()) {
            final Entity ride = player.getVehicle();
            player.leaveVehicle();
            if (ride != null) {
                final double vertOffset = (ride instanceof LivingEntity) ? 0.0 : (ride.getLocation().getY() - loc.getY());
                final Location rideLoc = newLoc.clone();
                rideLoc.setY(newLoc.getY() + vertOffset);
                if (Config.Debug()) {
                    Config.logWarn("Player was riding a \"" + ride.toString() + "\".");
                }
                ride.setVelocity(new Vector(0, 0, 0));
                ride.teleport(rideLoc, PlayerTeleportEvent.TeleportCause.PLUGIN);
                if (Config.RemountTicks() > 0) {
                    setPassengerDelayed(ride, player, player.getName(), Config.RemountTicks());
                    handlingVehicle = true;
                }
            }
        }
        if (player.getPassenger() != null) {
            final Entity rider = player.getPassenger();
            player.eject();
            rider.teleport(newLoc, PlayerTeleportEvent.TeleportCause.PLUGIN);
            player.sendMessage("Your passenger has been ejected.");
            if (Config.Debug()) {
                Config.logWarn("Player had a passenger riding on them: " + String.valueOf(rider.getType()));
            }
        }
        Config.showWhooshEffect(loc);
        if (!returnLocationOnly) {
            player.teleport(newLoc, PlayerTeleportEvent.TeleportCause.PLUGIN);
        }
        if (!handlingVehicle) {
            BorderCheckTask.handlingPlayers.remove(player.getName().toLowerCase());
        }
        if (returnLocationOnly) {
            return newLoc;
        }
        return null;
    }
    
    public static Location checkPlayer(final Player player, final Location targetLoc, final boolean returnLocationOnly) {
        return checkPlayer(player, targetLoc, returnLocationOnly, true);
    }
    
    private static Location newLocation(final Player player, final Location loc, final BorderData border, final boolean notify) {
        if (Config.Debug()) {
            Config.logWarn((notify ? "Border crossing" : "Check was run") + " in \"" + loc.getWorld().getName() + "\". Border " + border.toString());
            Config.logWarn("Player position X: " + Config.coord.format(loc.getX()) + " Y: " + Config.coord.format(loc.getY()) + " Z: " + Config.coord.format(loc.getZ()));
        }
        Location newLoc = border.correctedPosition(loc, Config.ShapeRound(), player.isFlying() || player.isGliding());
        if (newLoc == null) {
            if (Config.Debug()) {
                Config.logWarn("Target new location unviable, using spawn or killing player.");
            }
            if (Config.getIfPlayerKill()) {
                player.setHealth(0.0);
                return null;
            }
            newLoc = player.getWorld().getSpawnLocation();
        }
        if (Config.Debug()) {
            Config.logWarn("New position in world \"" + newLoc.getWorld().getName() + "\" at X: " + Config.coord.format(newLoc.getX()) + " Y: " + Config.coord.format(newLoc.getY()) + " Z: " + Config.coord.format(newLoc.getZ()));
        }
        if (notify) {
            player.sendMessage(Config.Message());
        }
        return newLoc;
    }
    
    private static void setPassengerDelayed(final Entity vehicle, final Player player, final String playerName, final long delay) {
        Bukkit.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)WorldBorder.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                BorderCheckTask.handlingPlayers.remove(playerName.toLowerCase());
                if (vehicle == null || player == null) {
                    return;
                }
                vehicle.setPassenger((Entity)player);
            }
        }, delay);
    }
    
    static {
        handlingPlayers = Collections.synchronizedSet(new LinkedHashSet<String>());
    }
}
