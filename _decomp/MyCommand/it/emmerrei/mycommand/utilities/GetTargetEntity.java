// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.util.Vector;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class GetTargetEntity
{
    public static Player getTargetPlayer(final Player player) {
        return getTarget((Entity)player, (Iterable<Player>)player.getWorld().getPlayers());
    }
    
    public static Entity getTargetEntity(final Entity entity) {
        return getTarget(entity, (Iterable<Entity>)entity.getWorld().getEntities());
    }
    
    public static <T extends Entity> T getTarget(final Entity entity, final Iterable<T> entities) {
        if (entity == null) {
            return null;
        }
        T target = null;
        final double threshold = 1.0;
        for (final T other : entities) {
            final Vector n = other.getLocation().toVector().subtract(entity.getLocation().toVector());
            if (entity.getLocation().getDirection().normalize().crossProduct(n).lengthSquared() < 1.0 && n.normalize().dot(entity.getLocation().getDirection().normalize()) >= 0.0 && (target == null || target.getLocation().distanceSquared(entity.getLocation()) > other.getLocation().distanceSquared(entity.getLocation()))) {
                target = other;
            }
        }
        return target;
    }
}
