// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util.collision;

import org.bukkit.util.Vector;

public interface Collider
{
    boolean intersects(final AABB p0);
    
    boolean intersects(final Sphere p0);
    
    Vector getPosition();
    
    Vector getHalfExtents();
    
    boolean contains(final Vector p0);
}
