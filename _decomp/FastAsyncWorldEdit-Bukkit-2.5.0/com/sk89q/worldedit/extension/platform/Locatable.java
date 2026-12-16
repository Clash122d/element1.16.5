// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.util.Location;

public interface Locatable
{
    Location getLocation();
    
    default Location getBlockLocation() {
        final Location location = this.getLocation();
        return location.setPosition(location.toVector().floor());
    }
    
    boolean setLocation(final Location location);
    
    @Deprecated
    default void setPosition(final Vector3 pos) {
        this.trySetPosition(pos);
    }
    
    default boolean trySetPosition(final Vector3 pos) {
        return this.setLocation(new Location(this.getExtent(), pos));
    }
    
    Extent getExtent();
}
