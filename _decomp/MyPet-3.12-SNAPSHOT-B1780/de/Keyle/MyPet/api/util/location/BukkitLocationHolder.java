// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.location;

import org.bukkit.Location;

public class BukkitLocationHolder extends LocationHolder<Location>
{
    private Location location;
    
    public BukkitLocationHolder(final Location location) {
        this.location = location;
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public Location getHolder() {
        return this.location;
    }
    
    @Override
    public boolean isValid() {
        return true;
    }
}
