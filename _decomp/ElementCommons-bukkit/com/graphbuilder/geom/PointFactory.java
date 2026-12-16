// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.geom;

public class PointFactory
{
    public static Point2d create(final double x, final double y) {
        return new Point2D(x, y);
    }
    
    static class Point2D implements Point2d
    {
        double[] pts;
        
        public Point2D(final double x, final double y) {
            this.pts = new double[] { x, y };
        }
        
        public double getX() {
            return this.pts[0];
        }
        
        public double getY() {
            return this.pts[1];
        }
        
        public void setLocation(final double[] p) {
            this.pts[0] = p[0];
            this.pts[1] = p[1];
        }
        
        public void setLocation(final double x, final double y) {
            this.pts[0] = x;
            this.pts[1] = y;
        }
        
        public double[] getLocation() {
            return this.pts;
        }
    }
}
