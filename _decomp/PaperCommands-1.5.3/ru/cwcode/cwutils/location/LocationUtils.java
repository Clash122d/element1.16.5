// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.location;

import ru.cwcode.cwutils.particles.ParticlesUtils;
import org.bukkit.Particle;
import org.bukkit.block.BlockFace;
import org.bukkit.Chunk;
import org.bukkit.util.BoundingBox;
import java.util.Optional;
import org.bukkit.entity.Entity;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;
import org.bukkit.FluidCollisionMode;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.LivingEntity;
import java.util.Collection;
import org.bukkit.World;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import java.util.List;
import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.Location;

public class LocationUtils
{
    public static Location randomLocation(final Location pos1, final Location pos2) {
        final int x1 = Math.min(pos1.getBlockX(), pos2.getBlockX());
        final int y1 = Math.min(pos1.getBlockY(), pos2.getBlockY());
        final int z1 = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        final int x2 = Math.max(pos1.getBlockX(), pos2.getBlockX());
        final int y2 = Math.max(pos1.getBlockY(), pos2.getBlockY());
        final int z2 = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
        return new Location(pos1.getWorld(), (double)(Rand.ofInt(x2 - x1 + 1) + x1), (double)(Rand.ofInt(y2 - y1 + 1) + y1), (double)(Rand.ofInt(z2 - z1 + 1) + z1));
    }
    
    public static List<Block> getAllBlocksBetween(final Location pos1, final Location pos2) {
        if (pos1.getWorld() != pos2.getWorld()) {
            Bukkit.getLogger().warning("getAllBlocksBetween(Location pos1, Location pos2) got positions in different dimensions");
            return List.of();
        }
        final int xMin = Math.min(pos1.getBlockX(), pos2.getBlockX());
        final int yMin = Math.min(pos1.getBlockY(), pos2.getBlockY());
        final int zMin = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        final int xMax = Math.max(pos1.getBlockX(), pos2.getBlockX());
        final int yMax = Math.max(pos1.getBlockY(), pos2.getBlockY());
        final int zMax = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
        final World world = pos1.getWorld();
        final List<Block> blocks = new ArrayList<Block>();
        for (int y = yMin; y <= yMax; ++y) {
            for (int z = zMin; z <= zMax; ++z) {
                for (int x = xMin; x <= xMax; ++x) {
                    blocks.add(world.getBlockAt(x, y, z));
                }
            }
        }
        return blocks;
    }
    
    public static Location getHighestLocationUnder(final Location location) {
        final double minHeight = location.getWorld().getMinHeight();
        while (location.getY() >= minHeight && location.getBlock().getType().isAir()) {
            location.subtract(0.0, 1.0, 0.0);
        }
        return location.add(0.0, 1.0, 0.0);
    }
    
    public static Collection<LivingEntity> getEntitiesInRadius(final Location location, final double radius, final boolean thruBlocks) {
        Stream<LivingEntity> stream = location.getNearbyLivingEntities(radius).stream();
        if (!thruBlocks) {
            stream = stream.filter(x -> !hasBlockBetweenLocations(location, x.getLocation()));
        }
        return stream.collect((Collector<? super LivingEntity, ?, Collection<LivingEntity>>)Collectors.toList());
    }
    
    public static boolean hasBlockBetweenLocations(final Location pos1, final Location pos2) {
        if (!pos1.getWorld().equals(pos2.getWorld())) {
            Bukkit.getLogger().warning("hasBlockBetweenLocations(Location pos1, Location pos2) got positions in different dimensions");
            return true;
        }
        final Vector direction = pos2.toVector().subtract(pos1.toVector()).normalize();
        final double distance = pos1.distance(pos2);
        final RayTraceResult result = pos1.getWorld().rayTraceBlocks(pos1, direction, distance, FluidCollisionMode.NEVER, true);
        return result != null && result.getHitBlock() != null && !result.getHitBlock().getType().isAir();
    }
    
    public static boolean hasEntityAtLocation(final Location location, final boolean onlyAlive) {
        for (final Entity entity : location.getChunk().getEntities()) {
            if (!onlyAlive || entity.getType().isAlive()) {
                if (entity.getBoundingBox().contains(location.toVector())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static <T extends Entity> Optional<T> getEntityAtLocation(final Location location, final Class<T> entityClass) {
        for (final Entity entity : location.getChunk().getEntities()) {
            if (entity.getClass().isAssignableFrom(entityClass)) {
                if (entity.getBoundingBox().contains(location.toVector())) {
                    return Optional.of(entity);
                }
            }
        }
        return Optional.empty();
    }
    
    public static Collection<Entity> getEntitiesBetween(final Location pos1, final Location pos2) {
        if (!pos1.getWorld().equals(pos2.getWorld())) {
            Bukkit.getLogger().warning("getEntitiesBetween(Location pos1, Location pos2) got positions in different dimensions");
            return (Collection<Entity>)List.of();
        }
        final BoundingBox boundingBox = new BoundingBox((double)pos1.getBlockX(), (double)pos1.getBlockY(), (double)pos1.getBlockZ(), (double)pos2.getBlockX(), (double)pos2.getBlockY(), (double)pos2.getBlockZ());
        return pos1.getWorld().getNearbyEntities(boundingBox);
    }
    
    public static boolean isIn(final Location locationToTest, final Chunk chunk) {
        return Chunk.getChunkKey(locationToTest) == chunk.getChunkKey();
    }
    
    public static boolean isInRegion(final Location tested, final Location pos1, final Location pos2) {
        if (!tested.getWorld().equals(pos1.getWorld()) || !tested.getWorld().equals(pos2.getWorld())) {
            return false;
        }
        final double x1 = Math.min(pos1.getX(), pos2.getX());
        final double y1 = Math.min(pos1.getY(), pos2.getY());
        final double z1 = Math.min(pos1.getZ(), pos2.getZ());
        final double x2 = Math.max(pos1.getX(), pos2.getX());
        final double y2 = Math.max(pos1.getY(), pos2.getY());
        final double z2 = Math.max(pos1.getZ(), pos2.getZ());
        final double x3 = tested.getX();
        final double y3 = tested.getY();
        final double z3 = tested.getZ();
        return x3 >= x1 && x3 <= x2 && y3 >= y1 && y3 <= y2 && z3 >= z1 && z3 <= z2;
    }
    
    public static float getYawRotatedToGiven(final float yaw) {
        return Location.normalizeYaw((float)(Math.round(yaw / 90.0f) * 90 - 180));
    }
    
    public static BlockFace getBlockFaceFromYaw(final float yaw) {
        switch (Math.round((180.0f + yaw) / 90.0f)) {
            case 0: {
                return BlockFace.NORTH;
            }
            case 1: {
                return BlockFace.EAST;
            }
            case 2: {
                return BlockFace.SOUTH;
            }
            case 3: {
                return BlockFace.WEST;
            }
            default: {
                throw new IllegalStateException("Unexpected value: " + Math.round((180.0f + yaw) / 90.0f));
            }
        }
    }
    
    public static int packChunkCoords(final int x, final int z, final int y) {
        return (x & 0xF) << 28 | (z & 0xF) << 24 | (y & 0xFFFFFF);
    }
    
    public static int unpackChunkX(final int packed) {
        return packed >> 28 & 0xF;
    }
    
    public static int unpackChunkY(final int packed) {
        return packed << 8 >> 8;
    }
    
    public static int unpackChunkZ(final int packed) {
        return packed >> 24 & 0xF;
    }
    
    public static int packChunkCoords(final Location location) {
        final int x = (int)location.getX() - location.getChunk().getX() * 16;
        final int z = (int)location.getZ() - location.getChunk().getZ() * 16;
        final int y = (int)location.getY();
        return packChunkCoords(x, z, y);
    }
    
    public static boolean validateAir(final Location location) {
        if (location.getBlock().getType().isAir()) {
            return true;
        }
        ParticlesUtils.drawHollowCuboid(location, location.clone().add(1.0, 1.0, 1.0), Particle.ASH, 0.2);
        return false;
    }
    
    public static boolean validateSolid(final Location location) {
        if (location.getBlock().getType().isSolid()) {
            return true;
        }
        ParticlesUtils.drawHollowCuboid(location, location.clone().add(1.0, 1.0, 1.0), Particle.ASH, 0.2);
        return false;
    }
    
    public static boolean validateNoEntities(final Location pos1, final Location pos2) {
        final Collection<Entity> nearbyEntities = pos1.getWorld().getNearbyEntities(BoundingBox.of(pos1, pos2));
        if (!nearbyEntities.isEmpty()) {
            ParticlesUtils.drawHollowCuboid(pos1, pos2, Particle.ASH, 0.2);
            return false;
        }
        return true;
    }
    
    public static Vector getCoordinatesInsideChunk(final Location location) {
        final int x = location.getBlockX() & 0xF;
        final int y = location.getBlockY();
        final int z = location.getBlockZ() & 0xF;
        return new Vector(x, y, z);
    }
}
