// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import org.bukkit.util.Vector;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;

public interface MVDestination
{
    String getIdentifier();
    
    boolean isThisType(final JavaPlugin p0, final String p1);
    
    Location getLocation(final Entity p0);
    
    Vector getVelocity();
    
    void setDestination(final JavaPlugin p0, final String p1);
    
    boolean isValid();
    
    String getType();
    
    String getName();
    
    String toString();
    
    String getRequiredPermission();
    
    boolean useSafeTeleporter();
}
