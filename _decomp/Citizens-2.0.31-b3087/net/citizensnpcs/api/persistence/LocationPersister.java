// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import java.math.RoundingMode;
import java.math.BigDecimal;
import org.bukkit.World;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.Location;

public class LocationPersister implements Persister<Location>
{
    @Override
    public Location create(final DataKey root) {
        if (!root.keyExists("world")) {
            return null;
        }
        final World world = Bukkit.getWorld(root.getString("world"));
        final double x = root.getDouble("x");
        final double y = root.getDouble("y");
        final double z = root.getDouble("z");
        final float yaw = this.normalise(root.getDouble("yaw"));
        final float pitch = this.normalise(root.getDouble("pitch"));
        return (world == null) ? new LazilyLoadedLocation(root.getString("world"), x, y, z, yaw, pitch) : new Location(world, x, y, z, yaw, pitch);
    }
    
    private float normalise(final double d) {
        if (Double.isNaN(d)) {
            return 0.0f;
        }
        return (float)(Double.isFinite(d) ? d : 0.0);
    }
    
    private double round(final double z) {
        if (Double.isInfinite(z) || Double.isNaN(z)) {
            return 0.0;
        }
        return new BigDecimal(z).setScale(4, RoundingMode.HALF_DOWN).doubleValue();
    }
    
    @Override
    public void save(final Location location, final DataKey root) {
        if (location.getWorld() != null) {
            root.setString("world", location.getWorld().getName());
        }
        root.setDouble("x", this.round(location.getX()));
        root.setDouble("y", this.round(location.getY()));
        root.setDouble("z", this.round(location.getZ()));
        root.setDouble("yaw", this.round(location.getYaw()));
        root.setDouble("pitch", this.round(location.getPitch()));
    }
    
    public static class LazilyLoadedLocation extends Location
    {
        private final String worldName;
        
        public LazilyLoadedLocation(final String world, final double x, final double y, final double z, final float yaw, final float pitch) {
            super((World)null, x, y, z, yaw, pitch);
            this.worldName = world;
        }
        
        public World getWorld() {
            if (super.getWorld() == null) {
                super.setWorld(Bukkit.getWorld(this.worldName));
            }
            return super.getWorld();
        }
    }
}
