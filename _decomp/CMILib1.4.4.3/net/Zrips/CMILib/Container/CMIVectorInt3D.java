// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.Location;
import org.bukkit.util.Vector;

public class CMIVectorInt3D
{
    private int x;
    private int y;
    private int z;
    
    public CMIVectorInt3D(final int x, final int y, final int z) {
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public CMIVectorInt3D(final Vector vector) {
        this(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }
    
    public CMIVectorInt3D(final Location loc) {
        this(loc.toVector());
    }
    
    public CMIVectorInt3D(final CMILocation loc) {
        this(loc.toVector());
    }
    
    public CMIVectorInt3D plus(final CMIVectorInt3D v) {
        return new CMIVectorInt3D(this.x + v.x, this.y + v.y, this.z + v.z);
    }
    
    public CMIVectorInt3D minus(final CMIVectorInt3D v) {
        return new CMIVectorInt3D(this.x - v.x, this.y - v.y, this.z - v.z);
    }
    
    public CMIVectorInt3D times(final int s) {
        return new CMIVectorInt3D(s * this.x, s * this.y, s * this.z);
    }
    
    public double dot(final CMIVectorInt3D v) {
        return this.x * v.x + this.y * v.y + this.z * v.z;
    }
    
    public int getX() {
        return this.x;
    }
    
    public void setX(final int x) {
        this.x = x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public void setY(final int y) {
        this.y = y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public void setZ(final int z) {
        this.z = z;
    }
}
