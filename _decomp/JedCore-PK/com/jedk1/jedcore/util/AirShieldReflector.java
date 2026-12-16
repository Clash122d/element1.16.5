// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.airbending.AirShield;

public class AirShieldReflector
{
    private AirShieldReflector() {
    }
    
    public static void reflect(final AirShield shield, final Location location, final Vector direction) {
        final Location shieldLocation = shield.getPlayer().getEyeLocation().clone();
        final double radius = shield.getRadius();
        if (shieldLocation.distanceSquared(location) > radius * radius) {
            return;
        }
        final Vector normal = location.toVector().subtract(shieldLocation.toVector()).normalize();
        final Location newLocation = shieldLocation.clone().add(normal.clone().multiply(radius));
        location.setX(newLocation.getX());
        location.setY(newLocation.getY());
        location.setZ(newLocation.getZ());
        direction.subtract(normal.clone().multiply(2.0 * direction.dot(normal))).normalize();
    }
}
