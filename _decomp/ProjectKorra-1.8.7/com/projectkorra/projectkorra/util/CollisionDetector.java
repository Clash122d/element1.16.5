// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.Optional;
import com.projectkorra.projectkorra.util.collision.Ray;
import java.util.Set;
import java.util.Collections;
import org.bukkit.block.Block;
import org.bukkit.Material;
import java.util.Iterator;
import org.bukkit.World;
import com.projectkorra.projectkorra.util.collision.AABB;
import org.bukkit.entity.LivingEntity;
import org.bukkit.GameMode;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.collision.Collider;
import org.bukkit.entity.Player;

public class CollisionDetector
{
    public static boolean checkEntityCollisions(final Player player, final Collider collider, final CollisionCallback function) {
        return checkEntityCollisions(player, collider, function, true);
    }
    
    public static boolean checkEntityCollisions(final Player player, final Collider collider, final CollisionCallback callback, final boolean livingOnly) {
        final Vector extent = collider.getHalfExtents().add(new Vector(4.0, 4.0, 4.0));
        final World world = player.getWorld();
        final Vector pos = collider.getPosition();
        final Location location = new Location(world, pos.getX(), pos.getY(), pos.getZ());
        boolean hit = false;
        for (final Entity entity : location.getWorld().getNearbyEntities(location, extent.getX(), extent.getY(), extent.getZ())) {
            if (entity == player) {
                continue;
            }
            if (entity instanceof ArmorStand) {
                continue;
            }
            if (entity instanceof Player && ((Player)entity).getGameMode().equals((Object)GameMode.SPECTATOR)) {
                continue;
            }
            if (livingOnly && !(entity instanceof LivingEntity)) {
                continue;
            }
            final AABB entityBounds = new AABB(entity).at(entity.getLocation());
            if (!collider.intersects(entityBounds)) {
                continue;
            }
            if (callback.onCollision(entity)) {
                return true;
            }
            hit = true;
        }
        return hit;
    }
    
    public static boolean isOnGround(final Entity entity) {
        final Location location = entity.getLocation();
        final AABB entityBounds = new AABB(entity).at(location.clone().subtract(0.0, 0.01, 0.0));
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                final Block checkBlock = location.clone().add((double)x, -0.01, (double)z).getBlock();
                if (checkBlock.getType() != Material.AIR) {
                    final AABB checkBounds = new AABB(checkBlock).at(checkBlock.getLocation());
                    if (entityBounds.intersects(checkBounds)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public static double distanceAboveGround(final Entity entity) {
        return distanceAboveGround(entity, Collections.emptySet());
    }
    
    public static double distanceAboveGround(final Entity entity, final Set<Material> groundMaterials) {
        final Location location = entity.getLocation().clone();
        final Ray ray = new Ray(location, new Vector(0, -1, 0));
        for (double y = location.getY() - 1.0; y >= 0.0; --y) {
            location.setY(y);
            final Block block = location.getBlock();
            AABB checkBounds;
            if (groundMaterials.contains(block.getType())) {
                checkBounds = AABB.BlockBounds;
            }
            else {
                checkBounds = new AABB(block);
            }
            checkBounds = checkBounds.at(block.getLocation());
            final Optional<Double> rayHit = checkBounds.intersects(ray);
            if (rayHit.isPresent()) {
                return rayHit.get();
            }
        }
        return Double.MAX_VALUE;
    }
    
    public interface CollisionCallback
    {
        boolean onCollision(final Entity p0);
    }
}
