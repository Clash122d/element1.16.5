// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util.collision;

import org.bukkit.Location;
import org.bukkit.util.Vector;

public class Ray
{
    public Vector origin;
    public Vector direction;
    public Vector directionReciprocal;
    
    public Ray(final Vector origin, final Vector direction) {
        this.direction = direction;
        this.origin = origin;
        this.directionReciprocal = new Vector(0, 0, 0);
        if (direction.getX() == 0.0) {
            this.directionReciprocal.setX(Double.MAX_VALUE);
        }
        else {
            this.directionReciprocal.setX(1.0 / direction.getX());
        }
        if (direction.getY() == 0.0) {
            this.directionReciprocal.setY(Double.MAX_VALUE);
        }
        else {
            this.directionReciprocal.setY(1.0 / direction.getY());
        }
        if (direction.getZ() == 0.0) {
            this.directionReciprocal.setZ(Double.MAX_VALUE);
        }
        else {
            this.directionReciprocal.setZ(1.0 / direction.getZ());
        }
    }
    
    public Ray(final Location origin, final Vector direction) {
        this(origin.toVector(), direction);
    }
}
