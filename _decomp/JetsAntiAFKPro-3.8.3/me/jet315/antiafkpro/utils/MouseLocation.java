// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.utils;

import org.bukkit.entity.Player;
import org.bukkit.Location;

public class MouseLocation
{
    private float yaw;
    private float pitch;
    private int xLoc;
    private int yLoc;
    
    public MouseLocation(final Location location) {
        this.xLoc = 0;
        this.yLoc = 0;
        this.yaw = location.getYaw();
        this.pitch = location.getPitch();
    }
    
    public MouseLocation(final float yaw, final float pitch) {
        this.xLoc = 0;
        this.yLoc = 0;
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    public MouseLocation(final Player player) {
        this.xLoc = 0;
        this.yLoc = 0;
        this.yaw = player.getLocation().getYaw();
        this.pitch = player.getLocation().getPitch();
        this.xLoc = player.getLocation().getBlockX();
        this.yLoc = player.getLocation().getBlockY();
    }
    
    public float getYaw() {
        return this.yaw;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public boolean isMouseLocationEqual(final MouseLocation mouseLocation) {
        return round(mouseLocation.pitch, 2) == round(this.pitch, 2) || round(mouseLocation.yaw, 2) == round(this.yaw, 2) || (this.xLoc - mouseLocation.xLoc >= 10 || this.xLoc - mouseLocation.xLoc <= -10 || this.yLoc - mouseLocation.yLoc >= 10 || this.yLoc - mouseLocation.yLoc <= -10);
    }
    
    private static double round(final double n, final int n2) {
        final int n3 = (int)Math.pow(10.0, n2);
        return Math.round(n * n3) / (double)n3;
    }
}
