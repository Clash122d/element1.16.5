// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.destination;

import org.bukkit.util.Vector;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;
import com.onarandombox.MultiverseCore.api.MVDestination;

public class InvalidDestination implements MVDestination
{
    @Override
    public String getIdentifier() {
        return "i";
    }
    
    @Override
    public boolean isThisType(final JavaPlugin plugin, final String destination) {
        return false;
    }
    
    @Override
    public Location getLocation(final Entity e) {
        return null;
    }
    
    @Override
    public boolean isValid() {
        return false;
    }
    
    @Override
    public void setDestination(final JavaPlugin plugin, final String destination) {
    }
    
    @Override
    public String getType() {
        return ChatColor.RED + "Invalid Destination";
    }
    
    @Override
    public String getName() {
        return ChatColor.RED + "Invalid Destination";
    }
    
    @Override
    public String toString() {
        return "i:Invalid Destination";
    }
    
    @Override
    public String getRequiredPermission() {
        return null;
    }
    
    @Override
    public Vector getVelocity() {
        return new Vector(0, 0, 0);
    }
    
    @Override
    public boolean useSafeTeleporter() {
        return false;
    }
}
