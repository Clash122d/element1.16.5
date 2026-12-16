// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import org.bukkit.entity.Vehicle;
import org.bukkit.util.Vector;
import org.bukkit.Location;

public interface LocationManipulation
{
    String locationToString(final Location p0);
    
    Location getBlockLocation(final Location p0);
    
    Location stringToLocation(final String p0);
    
    String strCoords(final Location p0);
    
    String strCoordsRaw(final Location p0);
    
    String getDirection(final Location p0);
    
    float getYaw(final String p0);
    
    float getSpeed(final Vector p0);
    
    Vector getTranslatedVector(final Vector p0, final String p1);
    
    Location getNextBlock(final Vehicle p0);
}
