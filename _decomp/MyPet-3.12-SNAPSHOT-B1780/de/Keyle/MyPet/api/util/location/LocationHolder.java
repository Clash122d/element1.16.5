// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.location;

import org.bukkit.Location;

public abstract class LocationHolder<T>
{
    public abstract Location getLocation();
    
    public abstract T getHolder();
    
    public abstract boolean isValid();
}
