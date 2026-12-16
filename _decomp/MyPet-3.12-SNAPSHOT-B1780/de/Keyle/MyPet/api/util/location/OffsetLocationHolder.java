// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.location;

import org.bukkit.Location;

public class OffsetLocationHolder extends LocationHolder<LocationHolder>
{
    private LocationHolder location;
    protected double x;
    protected double y;
    protected double z;
    
    public OffsetLocationHolder(final LocationHolder location, final double x, final double y, final double z) {
        this.location = location;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public Location getLocation() {
        final Location clone = this.location.getLocation().clone();
        clone.add(this.x, this.y, this.z);
        return clone;
    }
    
    @Override
    public LocationHolder getHolder() {
        return this.location;
    }
    
    @Override
    public boolean isValid() {
        return this.location.isValid();
    }
}
