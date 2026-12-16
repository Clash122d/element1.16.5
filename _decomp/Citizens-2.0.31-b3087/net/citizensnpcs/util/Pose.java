// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

public class Pose
{
    private final String name;
    private final float pitch;
    private final float yaw;
    
    public Pose(final String name, final float pitch, final float yaw) {
        this.yaw = yaw;
        this.pitch = pitch;
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public float getYaw() {
        return this.yaw;
    }
    
    public String stringValue() {
        return this.name + ';' + this.pitch + ';' + this.yaw;
    }
    
    @Override
    public String toString() {
        return "Pose{Name='" + this.name + "';Pitch='" + this.pitch + "';Yaw='" + this.yaw + "';}";
    }
}
