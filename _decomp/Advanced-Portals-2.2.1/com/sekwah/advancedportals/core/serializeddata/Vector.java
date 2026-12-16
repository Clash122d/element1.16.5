// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

public class Vector
{
    protected final double x;
    protected final double y;
    protected final double z;
    
    public Vector(final double X, final double Y, final double Z) {
        this.x = X;
        this.y = Y;
        this.z = Z;
    }
    
    public Vector add(final Vector vec) {
        return new Vector(this.x + vec.x, this.y + vec.y, this.z + vec.z);
    }
    
    public Vector multiply(final double value) {
        return new Vector(this.x * value, this.y * value, this.z * value);
    }
    
    public Vector setY(final double y) {
        return new Vector(this.x, y, this.z);
    }
    
    public double distanceTo(final Vector pos) {
        return Math.sqrt(this.distanceToSq(pos));
    }
    
    private double distanceToSq(final Vector pos) {
        final double dx = this.x - pos.x;
        final double dy = this.y - pos.y;
        final double dz = this.z - pos.z;
        return dx * dx + dy * dy + dz * dz;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getZ() {
        return this.z;
    }
    
    public Vector normalize() {
        return this.multiply(1.0 / this.length());
    }
    
    public double length() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    public Vector subtract(final Vector vec) {
        return new Vector(this.x - vec.x, this.y - vec.y, this.z - vec.z);
    }
}
