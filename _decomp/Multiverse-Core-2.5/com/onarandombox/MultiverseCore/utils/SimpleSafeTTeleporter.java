// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.Material;
import org.bukkit.entity.Vehicle;
import org.bukkit.entity.Minecart;
import org.bukkit.util.Vector;
import org.bukkit.entity.Player;
import com.onarandombox.MultiverseCore.destination.InvalidDestination;
import com.onarandombox.MultiverseCore.enums.TeleportResult;
import com.onarandombox.MultiverseCore.api.MVDestination;
import org.bukkit.entity.Entity;
import org.bukkit.command.CommandSender;
import java.util.logging.Level;
import org.bukkit.Location;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.SafeTTeleporter;

public class SimpleSafeTTeleporter implements SafeTTeleporter
{
    private MultiverseCore plugin;
    private static final int DEFAULT_TOLERANCE = 6;
    private static final int DEFAULT_RADIUS = 9;
    
    public SimpleSafeTTeleporter(final MultiverseCore plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public Location getSafeLocation(final Location l) {
        return this.getSafeLocation(l, 6, 9);
    }
    
    @Override
    public Location getSafeLocation(final Location l, final int tolerance, final int radius) {
        final Location safe = this.checkAboveAndBelowLocation(l, tolerance, radius);
        if (safe != null) {
            safe.setX(safe.getBlockX() + 0.5);
            safe.setZ(safe.getBlockZ() + 0.5);
            this.plugin.log(Level.FINE, "Hey! I found one: " + this.plugin.getLocationManipulation().strCoordsRaw(safe));
        }
        else {
            this.plugin.log(Level.FINE, "Uh oh! No safe place found!");
        }
        return safe;
    }
    
    private Location checkAboveAndBelowLocation(final Location l, int tolerance, final int radius) {
        if (tolerance % 2 != 0) {
            ++tolerance;
        }
        tolerance /= 2;
        this.plugin.log(Level.FINER, "Given Location of: " + this.plugin.getLocationManipulation().strCoordsRaw(l));
        this.plugin.log(Level.FINER, "Checking +-" + tolerance + " with a radius of " + radius);
        Location locToCheck = l.clone();
        Location safe = this.checkAroundLocation(locToCheck, radius);
        if (safe != null) {
            return safe;
        }
        for (int currentLevel = 1; currentLevel <= tolerance; ++currentLevel) {
            locToCheck = l.clone();
            locToCheck.add(0.0, (double)currentLevel, 0.0);
            safe = this.checkAroundLocation(locToCheck, radius);
            if (safe != null) {
                return safe;
            }
            locToCheck = l.clone();
            locToCheck.subtract(0.0, (double)currentLevel, 0.0);
            safe = this.checkAroundLocation(locToCheck, radius);
            if (safe != null) {
                return safe;
            }
        }
        return null;
    }
    
    private Location checkAroundLocation(final Location l, int diameter) {
        if (diameter % 2 == 0) {
            ++diameter;
        }
        Location checkLoc = l.clone();
        for (int loopcounter = 3; loopcounter <= diameter; loopcounter += 2) {
            final boolean foundSafeArea = this.checkAroundSpecificDiameter(checkLoc, loopcounter);
            if (foundSafeArea) {
                return checkLoc;
            }
            checkLoc = l.clone();
        }
        return null;
    }
    
    private boolean checkAroundSpecificDiameter(final Location checkLoc, final int circle) {
        final int adjustedCircle = (circle - 1) / 2;
        checkLoc.add((double)adjustedCircle, 0.0, 0.0);
        if (this.plugin.getBlockSafety().playerCanSpawnHereSafely(checkLoc)) {
            return true;
        }
        for (int i = 0; i < adjustedCircle; ++i) {
            checkLoc.add(0.0, 0.0, 1.0);
            if (this.plugin.getBlockSafety().playerCanSpawnHereSafely(checkLoc)) {
                return true;
            }
        }
        for (int i = 0; i < adjustedCircle * 2; ++i) {
            checkLoc.add(-1.0, 0.0, 0.0);
            if (this.plugin.getBlockSafety().playerCanSpawnHereSafely(checkLoc)) {
                return true;
            }
        }
        for (int i = 0; i < adjustedCircle * 2; ++i) {
            checkLoc.add(0.0, 0.0, -1.0);
            if (this.plugin.getBlockSafety().playerCanSpawnHereSafely(checkLoc)) {
                return true;
            }
        }
        for (int i = 0; i < adjustedCircle * 2; ++i) {
            checkLoc.add(1.0, 0.0, 0.0);
            if (this.plugin.getBlockSafety().playerCanSpawnHereSafely(checkLoc)) {
                return true;
            }
        }
        for (int i = 0; i < adjustedCircle - 1; ++i) {
            checkLoc.add(0.0, 0.0, 1.0);
            if (this.plugin.getBlockSafety().playerCanSpawnHereSafely(checkLoc)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public TeleportResult safelyTeleport(final CommandSender teleporter, final Entity teleportee, final MVDestination d) {
        if (d instanceof InvalidDestination) {
            this.plugin.log(Level.FINER, "Entity tried to teleport to an invalid destination");
            return TeleportResult.FAIL_INVALID;
        }
        Player teleporteePlayer = null;
        if (teleportee instanceof Player) {
            teleporteePlayer = (Player)teleportee;
        }
        else if (teleportee.getPassenger() instanceof Player) {
            teleporteePlayer = (Player)teleportee.getPassenger();
        }
        if (teleporteePlayer == null) {
            return TeleportResult.FAIL_INVALID;
        }
        MultiverseCore.addPlayerToTeleportQueue(teleporter.getName(), teleporteePlayer.getName());
        Location safeLoc = d.getLocation(teleportee);
        if (d.useSafeTeleporter()) {
            safeLoc = this.getSafeLocation(teleportee, d);
        }
        if (safeLoc == null) {
            return TeleportResult.FAIL_UNSAFE;
        }
        if (teleportee.teleport(safeLoc)) {
            if (!d.getVelocity().equals((Object)new Vector(0, 0, 0))) {
                teleportee.setVelocity(d.getVelocity());
            }
            return TeleportResult.SUCCESS;
        }
        return TeleportResult.FAIL_OTHER;
    }
    
    @Override
    public TeleportResult safelyTeleport(final CommandSender teleporter, final Entity teleportee, Location location, final boolean safely) {
        if (safely) {
            location = this.getSafeLocation(location);
        }
        if (location == null) {
            return TeleportResult.FAIL_UNSAFE;
        }
        if (teleportee.teleport(location)) {
            return TeleportResult.SUCCESS;
        }
        return TeleportResult.FAIL_OTHER;
    }
    
    @Override
    public Location getSafeLocation(final Entity e, final MVDestination d) {
        final Location l = d.getLocation(e);
        if (this.plugin.getBlockSafety().playerCanSpawnHereSafely(l)) {
            this.plugin.log(Level.FINE, "The first location you gave me was safe.");
            return l;
        }
        if (e instanceof Minecart) {
            final Minecart m = (Minecart)e;
            if (!this.plugin.getBlockSafety().canSpawnCartSafely(m)) {
                return null;
            }
        }
        else if (e instanceof Vehicle) {
            final Vehicle v = (Vehicle)e;
            if (!this.plugin.getBlockSafety().canSpawnVehicleSafely(v)) {
                return null;
            }
        }
        final Location safeLocation = this.getSafeLocation(l);
        if (safeLocation != null) {
            if (e instanceof Minecart && !this.plugin.getBlockSafety().isEntitiyOnTrack(safeLocation)) {
                safeLocation.setY(safeLocation.getBlockY() + 0.5);
                this.plugin.log(Level.FINER, "Player was inside a minecart. Offsetting Y location.");
            }
            this.plugin.log(Level.FINE, "Had to look for a bit, but I found a safe place for ya!");
            return safeLocation;
        }
        if (e instanceof Player) {
            final Player p = (Player)e;
            this.plugin.getMessaging().sendMessage((CommandSender)p, "No safe locations found!", false);
            this.plugin.log(Level.FINER, "No safe location found for " + p.getName());
        }
        else if (e.getPassenger() instanceof Player) {
            final Player p = (Player)e.getPassenger();
            this.plugin.getMessaging().sendMessage((CommandSender)p, "No safe locations found!", false);
            this.plugin.log(Level.FINER, "No safe location found for " + p.getName());
        }
        this.plugin.log(Level.FINE, "Sorry champ, you're basically trying to teleport into a minefield. I should just kill you now.");
        return null;
    }
    
    @Override
    public Location findPortalBlockNextTo(final Location l) {
        final Block b = l.getWorld().getBlockAt(l);
        Location foundLocation = null;
        if (b.getType() == Material.PORTAL) {
            return l;
        }
        if (b.getRelative(BlockFace.NORTH).getType() == Material.PORTAL) {
            foundLocation = getCloserBlock(l, b.getRelative(BlockFace.NORTH).getLocation(), foundLocation);
        }
        if (b.getRelative(BlockFace.SOUTH).getType() == Material.PORTAL) {
            foundLocation = getCloserBlock(l, b.getRelative(BlockFace.SOUTH).getLocation(), foundLocation);
        }
        if (b.getRelative(BlockFace.EAST).getType() == Material.PORTAL) {
            foundLocation = getCloserBlock(l, b.getRelative(BlockFace.EAST).getLocation(), foundLocation);
        }
        if (b.getRelative(BlockFace.WEST).getType() == Material.PORTAL) {
            foundLocation = getCloserBlock(l, b.getRelative(BlockFace.WEST).getLocation(), foundLocation);
        }
        return foundLocation;
    }
    
    private static Location getCloserBlock(final Location source, final Location blockA, final Location blockB) {
        if (blockB == null) {
            return blockA;
        }
        blockA.add(0.5, 0.0, 0.5);
        blockB.add(0.5, 0.0, 0.5);
        final double testA = source.distance(blockA);
        final double testB = source.distance(blockB);
        if (testA <= testB) {
            return blockA;
        }
        return blockB;
    }
    
    @Override
    public TeleportResult teleport(final CommandSender teleporter, final Player teleportee, final MVDestination destination) {
        return this.safelyTeleport(teleporter, (Entity)teleportee, destination);
    }
}
