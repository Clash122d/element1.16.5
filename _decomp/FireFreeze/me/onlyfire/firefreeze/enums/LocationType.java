// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.enums;

import org.bukkit.Bukkit;
import me.onlyfire.firefreeze.Firefreeze;
import lombok.Generated;
import org.bukkit.World;

public enum LocationType
{
    FROZEN(Bukkit.getWorld(Firefreeze.getInstance().getLocationFile().getString("frozen.world")), Firefreeze.getInstance().getLocationFile().getDouble("frozen.x"), Firefreeze.getInstance().getLocationFile().getDouble("frozen.y"), Firefreeze.getInstance().getLocationFile().getDouble("frozen.z"), (float)Firefreeze.getInstance().getLocationFile().getDouble("frozen.yaw"), (float)Firefreeze.getInstance().getLocationFile().getDouble("frozen.pitch"), Firefreeze.getInstance().getLocationFile().getBoolean("frozen.use"), "Frozen"), 
    STAFF(Bukkit.getWorld(Firefreeze.getInstance().getLocationFile().getString("staff.world")), Firefreeze.getInstance().getLocationFile().getDouble("staff.x"), Firefreeze.getInstance().getLocationFile().getDouble("staff.y"), Firefreeze.getInstance().getLocationFile().getDouble("staff.z"), (float)Firefreeze.getInstance().getLocationFile().getDouble("staff.yaw"), (float)Firefreeze.getInstance().getLocationFile().getDouble("staff.pitch"), Firefreeze.getInstance().getLocationFile().getBoolean("staff.use"), "Staff"), 
    FINAL(Bukkit.getWorld(Firefreeze.getInstance().getLocationFile().getString("final.world")), Firefreeze.getInstance().getLocationFile().getDouble("final.x"), Firefreeze.getInstance().getLocationFile().getDouble("final.y"), Firefreeze.getInstance().getLocationFile().getDouble("final.z"), (float)Firefreeze.getInstance().getLocationFile().getDouble("final.yaw"), (float)Firefreeze.getInstance().getLocationFile().getDouble("final.pitch"), Firefreeze.getInstance().getLocationFile().getBoolean("final.use"), "Final");
    
    private World world;
    private double x;
    private double y;
    private double z;
    private float yaw;
    private float pitch;
    private boolean enabled;
    private String name;
    
    @Generated
    private LocationType(final World world, final double x, final double y, final double z, final float yaw, final float pitch, final boolean enabled, final String name) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
        this.enabled = enabled;
        this.name = name;
    }
    
    @Generated
    public World getWorld() {
        return this.world;
    }
    
    @Generated
    public double getX() {
        return this.x;
    }
    
    @Generated
    public double getY() {
        return this.y;
    }
    
    @Generated
    public double getZ() {
        return this.z;
    }
    
    @Generated
    public float getYaw() {
        return this.yaw;
    }
    
    @Generated
    public float getPitch() {
        return this.pitch;
    }
    
    @Generated
    public boolean isEnabled() {
        return this.enabled;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
}
