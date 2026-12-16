// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.entity.Vehicle;
import org.bukkit.entity.Minecart;
import org.bukkit.material.Bed;
import java.util.Iterator;
import com.dumptruckman.minecraft.util.Logging;
import org.bukkit.World;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.EnumSet;
import org.bukkit.block.BlockFace;
import java.util.Set;
import com.onarandombox.MultiverseCore.api.Core;
import com.onarandombox.MultiverseCore.api.BlockSafety;

public class SimpleBlockSafety implements BlockSafety
{
    private final Core plugin;
    private static final Set<BlockFace> AROUND_BLOCK;
    
    static {
        (AROUND_BLOCK = EnumSet.noneOf(BlockFace.class)).add(BlockFace.NORTH);
        SimpleBlockSafety.AROUND_BLOCK.add(BlockFace.NORTH_EAST);
        SimpleBlockSafety.AROUND_BLOCK.add(BlockFace.EAST);
        SimpleBlockSafety.AROUND_BLOCK.add(BlockFace.SOUTH_EAST);
        SimpleBlockSafety.AROUND_BLOCK.add(BlockFace.SOUTH);
        SimpleBlockSafety.AROUND_BLOCK.add(BlockFace.SOUTH_WEST);
        SimpleBlockSafety.AROUND_BLOCK.add(BlockFace.WEST);
        SimpleBlockSafety.AROUND_BLOCK.add(BlockFace.NORTH_WEST);
    }
    
    public SimpleBlockSafety(final Core plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean isBlockAboveAir(final Location l) {
        final Location downOne = l.clone();
        downOne.setY(downOne.getY() - 1.0);
        return downOne.getBlock().getType() == Material.AIR;
    }
    
    @Override
    public boolean playerCanSpawnHereSafely(final World world, final double x, final double y, final double z) {
        final Location l = new Location(world, x, y, z);
        return this.playerCanSpawnHereSafely(l);
    }
    
    @Override
    public boolean playerCanSpawnHereSafely(final Location l) {
        if (l == null) {
            return false;
        }
        final World world = l.getWorld();
        final Location actual = l.clone();
        final Location upOne = l.clone();
        final Location downOne = l.clone();
        upOne.setY(upOne.getY() + 1.0);
        downOne.setY(downOne.getY() - 1.0);
        if (isSolidBlock(world.getBlockAt(actual).getType()) || isSolidBlock(upOne.getBlock().getType())) {
            Logging.finer("Error Here (Actual)? (%s)[%s]", actual.getBlock().getType(), isSolidBlock(actual.getBlock().getType()));
            Logging.finer("Error Here (upOne)? (%s)[%s]", upOne.getBlock().getType(), isSolidBlock(upOne.getBlock().getType()));
            return false;
        }
        if (downOne.getBlock().getType() == Material.LAVA || downOne.getBlock().getType() == Material.STATIONARY_LAVA) {
            Logging.finer("Error Here (downOne)? (%s)[%s]", downOne.getBlock().getType(), isSolidBlock(downOne.getBlock().getType()));
            return false;
        }
        if (downOne.getBlock().getType() == Material.FIRE) {
            Logging.finer("There's fire below! (%s)[%s]", actual.getBlock().getType(), isSolidBlock(actual.getBlock().getType()));
            return false;
        }
        if (this.isBlockAboveAir(actual)) {
            Logging.finer("Is block above air [%s]", this.isBlockAboveAir(actual));
            Logging.finer("Has 2 blocks of water below [%s]", this.hasTwoBlocksofWaterBelow(actual));
            return this.hasTwoBlocksofWaterBelow(actual);
        }
        return true;
    }
    
    @Override
    public Location getSafeBedSpawn(final Location l) {
        if (l == null) {
            return null;
        }
        final Location trySpawn = this.getSafeSpawnAroundABlock(l);
        if (trySpawn != null) {
            return trySpawn;
        }
        final Location otherBlock = this.findOtherBedPiece(l);
        if (otherBlock == null) {
            return null;
        }
        return this.getSafeSpawnAroundABlock(otherBlock);
    }
    
    private Location getSafeSpawnAroundABlock(final Location l) {
        for (final BlockFace face : SimpleBlockSafety.AROUND_BLOCK) {
            if (this.playerCanSpawnHereSafely(l.getBlock().getRelative(face).getLocation())) {
                return l.getBlock().getRelative(face).getLocation().add(0.5, 0.0, 0.5);
            }
        }
        return null;
    }
    
    private Location findOtherBedPiece(final Location checkLoc) {
        if (checkLoc.getBlock().getType() != Material.BED_BLOCK) {
            return null;
        }
        final Bed b = new Bed(Material.BED_BLOCK, checkLoc.getBlock().getData());
        if (b.isHeadOfBed()) {
            return checkLoc.getBlock().getRelative(b.getFacing().getOppositeFace()).getLocation();
        }
        return checkLoc.getBlock().getRelative(b.getFacing()).getLocation();
    }
    
    @Override
    public Location getTopBlock(final Location l) {
        final Location check = l.clone();
        check.setY(127.0);
        while (check.getY() > 0.0) {
            if (this.playerCanSpawnHereSafely(check)) {
                return check;
            }
            check.setY(check.getY() - 1.0);
        }
        return null;
    }
    
    @Override
    public Location getBottomBlock(final Location l) {
        final Location check = l.clone();
        check.setY(0.0);
        while (check.getY() < 127.0) {
            if (this.playerCanSpawnHereSafely(check)) {
                return check;
            }
            check.setY(check.getY() + 1.0);
        }
        return null;
    }
    
    private static boolean isSolidBlock(final Material type) {
        switch (type) {
            case AIR: {
                return false;
            }
            case SNOW: {
                return false;
            }
            case TRAP_DOOR: {
                return false;
            }
            case TORCH: {
                return false;
            }
            case YELLOW_FLOWER: {
                return false;
            }
            case RED_ROSE: {
                return false;
            }
            case RED_MUSHROOM: {
                return false;
            }
            case BROWN_MUSHROOM: {
                return false;
            }
            case REDSTONE: {
                return false;
            }
            case REDSTONE_WIRE: {
                return false;
            }
            case RAILS: {
                return false;
            }
            case POWERED_RAIL: {
                return false;
            }
            case REDSTONE_TORCH_ON: {
                return false;
            }
            case REDSTONE_TORCH_OFF: {
                return false;
            }
            case DEAD_BUSH: {
                return false;
            }
            case SAPLING: {
                return false;
            }
            case STONE_BUTTON: {
                return false;
            }
            case LEVER: {
                return false;
            }
            case LONG_GRASS: {
                return false;
            }
            case PORTAL: {
                return false;
            }
            case STONE_PLATE: {
                return false;
            }
            case WOOD_PLATE: {
                return false;
            }
            case SEEDS: {
                return false;
            }
            case SUGAR_CANE_BLOCK: {
                return false;
            }
            case WALL_SIGN: {
                return false;
            }
            case SIGN_POST: {
                return false;
            }
            case WOODEN_DOOR: {
                return false;
            }
            case STATIONARY_WATER: {
                return false;
            }
            case WATER: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public boolean isEntitiyOnTrack(final Location l) {
        final Material currentBlock = l.getBlock().getType();
        return currentBlock == Material.POWERED_RAIL || currentBlock == Material.DETECTOR_RAIL || currentBlock == Material.RAILS;
    }
    
    private boolean hasTwoBlocksofWaterBelow(final Location l) {
        if (l.getBlockY() < 0) {
            return false;
        }
        final Location oneBelow = l.clone();
        oneBelow.subtract(0.0, 1.0, 0.0);
        if (oneBelow.getBlock().getType() == Material.WATER || oneBelow.getBlock().getType() == Material.STATIONARY_WATER) {
            final Location twoBelow = oneBelow.clone();
            twoBelow.subtract(0.0, 1.0, 0.0);
            return oneBelow.getBlock().getType() == Material.WATER || oneBelow.getBlock().getType() == Material.STATIONARY_WATER;
        }
        return oneBelow.getBlock().getType() == Material.AIR && this.hasTwoBlocksofWaterBelow(oneBelow);
    }
    
    @Override
    public boolean canSpawnCartSafely(final Minecart cart) {
        return this.isBlockAboveAir(cart.getLocation()) || this.isEntitiyOnTrack(this.plugin.getLocationManipulation().getNextBlock((Vehicle)cart));
    }
    
    @Override
    public boolean canSpawnVehicleSafely(final Vehicle vehicle) {
        return this.isBlockAboveAir(vehicle.getLocation());
    }
}
