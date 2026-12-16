// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.destination;

import org.bukkit.entity.Entity;
import java.util.List;
import java.util.Arrays;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;
import com.onarandombox.MultiverseCore.MultiverseCore;
import org.bukkit.Location;
import com.onarandombox.MultiverseCore.api.MVDestination;

public class AnchorDestination implements MVDestination
{
    private boolean isValid;
    private Location location;
    private MultiverseCore plugin;
    private String name;
    
    @Override
    public String getIdentifier() {
        return "a";
    }
    
    @Override
    public Vector getVelocity() {
        return new Vector(0, 0, 0);
    }
    
    @Override
    public boolean isThisType(final JavaPlugin plugin, final String destination) {
        if (!(plugin instanceof MultiverseCore)) {
            return false;
        }
        this.plugin = (MultiverseCore)plugin;
        final List<String> parsed = Arrays.asList(destination.split(":"));
        return parsed.size() == 2 && parsed.get(0).equalsIgnoreCase("a");
    }
    
    @Override
    public Location getLocation(final Entity e) {
        return this.location;
    }
    
    @Override
    public boolean isValid() {
        return this.isValid;
    }
    
    @Override
    public void setDestination(final JavaPlugin plugin, final String destination) {
        if (!(plugin instanceof MultiverseCore)) {
            return;
        }
        this.plugin = (MultiverseCore)plugin;
        final List<String> parsed = Arrays.asList(destination.split(":"));
        if (parsed.size() != 2) {
            this.isValid = false;
            return;
        }
        this.name = parsed.get(1);
        this.location = this.plugin.getAnchorManager().getAnchorLocation(parsed.get(1));
        if (this.location == null) {
            this.isValid = false;
            return;
        }
        if (!parsed.get(0).equalsIgnoreCase(this.getIdentifier())) {
            this.isValid = false;
        }
        this.isValid = true;
    }
    
    @Override
    public String getType() {
        return "Anchor";
    }
    
    @Override
    public String getName() {
        return "Anchor: " + this.name;
    }
    
    @Override
    public String toString() {
        if (this.isValid) {
            return "a:" + this.name;
        }
        return "i:Invalid Destination";
    }
    
    @Override
    public String getRequiredPermission() {
        return "multiverse.access." + this.location.getWorld().getName();
    }
    
    @Override
    public boolean useSafeTeleporter() {
        return false;
    }
}
