// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.location;

import org.bukkit.World;
import org.bukkit.Location;

public class Location2D extends Location
{
    protected Location2D(final World world, final double x, final double z) {
        super(world, x, 0.0, z);
    }
    
    public static Location2D from(final World world, final double x, final double z) {
        return new Location2D(world, x, z);
    }
}
