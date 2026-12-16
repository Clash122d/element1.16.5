// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.collision;

import java.util.Iterator;
import org.bukkit.Location;
import com.jedk1.jedcore.util.TempFallingBlock;
import java.util.List;
import com.projectkorra.projectkorra.ability.util.Collision;

public final class CollisionUtil
{
    private CollisionUtil() {
    }
    
    public static void handleFallingBlockCollisions(final Collision collision, final List<TempFallingBlock> fallingBlocks) {
        if (collision.isRemovingFirst()) {
            final Location location = collision.getLocationSecond();
            final double firstRadius = collision.getAbilityFirst().getCollisionRadius();
            final double secondRadius = collision.getAbilitySecond().getCollisionRadius();
            final double collisionRadiusSq = (firstRadius + secondRadius) * (firstRadius + secondRadius);
            final Iterator<TempFallingBlock> iterator = fallingBlocks.iterator();
            while (iterator.hasNext()) {
                final TempFallingBlock tfb = iterator.next();
                if (tfb.getLocation().distanceSquared(location) <= collisionRadiusSq) {
                    tfb.remove();
                    iterator.remove();
                }
            }
        }
    }
}
