// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

public class PlayerLocation extends WorldLocation
{
    private final float yaw;
    private final float pitch;
    
    public PlayerLocation() {
        super("", 0.0, 0.0, 0.0);
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }
    
    public PlayerLocation(final String worldName, final double posX, final double posY, final double posZ) {
        super(worldName, posX, posY, posZ);
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }
    
    public PlayerLocation(final String worldName, final double posX, final double posY, final double posZ, final float yaw, final float pitch) {
        super(worldName, posX, posY, posZ);
        this.yaw = yaw;
        this.pitch = pitch;
    }
    
    public double getPosX() {
        return this.x;
    }
    
    public double getPosY() {
        return this.y;
    }
    
    public double getPosZ() {
        return this.z;
    }
    
    public String getWorldName() {
        return this.worldName;
    }
    
    public float getYaw() {
        return this.yaw;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public Vector getDirection() {
        final double rotX = this.getYaw();
        final double rotY = this.getPitch();
        final double y = -Math.sin(Math.toRadians(rotY));
        final double xz = Math.cos(Math.toRadians(rotY));
        final double x = -xz * Math.sin(Math.toRadians(rotX));
        final double z = Math.cos(Math.toRadians(rotX));
        return new Vector(x, y, z);
    }
}
