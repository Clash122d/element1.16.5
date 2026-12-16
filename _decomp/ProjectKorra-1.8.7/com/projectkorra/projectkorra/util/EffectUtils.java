// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import java.util.Iterator;
import org.bukkit.util.Vector;
import org.bukkit.Particle;
import org.bukkit.Location;

public final class EffectUtils
{
    public static void spawnCircle(final Location loc, final double radius, final Particle particle) {
        spawnCircle(loc, radius, particle, new Vector(0, 3, 0));
    }
    
    public static void spawnCircle(final Location loc, final double radius, final Particle particle, final Vector direction) {
        for (final Vector vector : VectorUtils.createCircle(loc, radius, direction)) {
            loc.getWorld().spawnParticle(particle, new Location(loc.getWorld(), vector.getX(), vector.getY(), vector.getZ()), 1, 0.0, 0.0, 0.0, 0.0, (Object)null);
        }
    }
    
    @Generated
    private EffectUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
