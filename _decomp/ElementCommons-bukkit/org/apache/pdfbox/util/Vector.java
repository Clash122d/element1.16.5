// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

public final class Vector
{
    private final float x;
    private final float y;
    
    public Vector(final float x, final float y) {
        this.x = x;
        this.y = y;
    }
    
    public float getX() {
        return this.x;
    }
    
    public float getY() {
        return this.y;
    }
    
    public Vector scale(final float sxy) {
        return new Vector(this.x * sxy, this.y * sxy);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}
