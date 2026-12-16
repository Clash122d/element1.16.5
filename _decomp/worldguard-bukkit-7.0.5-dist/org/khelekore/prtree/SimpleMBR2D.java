// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public class SimpleMBR2D implements MBR2D
{
    private final double xmin;
    private final double ymin;
    private final double xmax;
    private final double ymax;
    
    public SimpleMBR2D(final double xmin, final double ymin, final double xmax, final double ymax) {
        this.xmin = xmin;
        this.ymin = ymin;
        this.xmax = xmax;
        this.ymax = ymax;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{xmin: " + this.xmin + ", ymin: " + this.ymin + ", xmax: " + this.xmax + ", ymax: " + this.ymax + "}";
    }
    
    @Override
    public double getMinX() {
        return this.xmin;
    }
    
    @Override
    public double getMinY() {
        return this.ymin;
    }
    
    @Override
    public double getMaxX() {
        return this.xmax;
    }
    
    @Override
    public double getMaxY() {
        return this.ymax;
    }
    
    @Override
    public MBR2D union(final MBR2D other) {
        final double uxmin = Math.min(this.xmin, other.getMinX());
        final double uymin = Math.min(this.ymin, other.getMinY());
        final double uxmax = Math.max(this.xmax, other.getMaxX());
        final double uymax = Math.max(this.ymax, other.getMaxY());
        return new SimpleMBR2D(uxmin, uymin, uxmax, uymax);
    }
    
    @Override
    public boolean intersects(final MBR2D other) {
        return other.getMaxX() >= this.xmin && other.getMinX() <= this.xmax && other.getMaxY() >= this.ymin && other.getMinY() <= this.ymax;
    }
}
