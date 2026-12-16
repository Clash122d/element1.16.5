// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.java2d;

import java.io.Serializable;
import java.awt.geom.Dimension2D;

public class Dimension2DDouble extends Dimension2D implements Serializable
{
    private static final long serialVersionUID = 7909028357685520189L;
    private double width;
    private double height;
    
    public Dimension2DDouble() {
        this.width = 0.0;
        this.height = 0.0;
    }
    
    public Dimension2DDouble(final double width, final double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double getWidth() {
        return this.width;
    }
    
    @Override
    public double getHeight() {
        return this.height;
    }
    
    @Override
    public void setSize(final double w, final double h) {
        this.width = w;
        this.height = h;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Dimension2DDouble) {
            final Dimension2DDouble other = (Dimension2DDouble)obj;
            return Double.doubleToLongBits(this.height) == Double.doubleToLongBits(other.height) && Double.doubleToLongBits(this.width) == Double.doubleToLongBits(other.width);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final double sum = this.width + this.height;
        return (int)(sum * (sum + 1.0) / 2.0 + this.width);
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "[width=" + this.width + ",height=" + this.height + "]";
    }
}
