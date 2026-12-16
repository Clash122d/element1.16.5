// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.animation.timingFunction.cubicBezier;

public class Point
{
    private double x;
    private double y;
    
    public Point(final Point point) {
        this.x = point.x;
        this.y = point.y;
    }
    
    public Point(final double x, final double y) {
        this.x = x;
        this.y = y;
    }
    
    public Point copy() {
        return new Point(this);
    }
    
    public Point set(final Point point) {
        this.x = point.x;
        this.y = point.y;
        return this;
    }
    
    public Point add(final double scalar) {
        this.x += scalar;
        this.y += scalar;
        return this;
    }
    
    public Point add(final double x, final double y) {
        this.x += x;
        this.y += y;
        return this;
    }
    
    public Point add(final Point point) {
        return this.add(point.x, point.y);
    }
    
    public Point scale(final double scalar) {
        this.x *= scalar;
        this.y *= scalar;
        return this;
    }
    
    public Point scale(final double x, final double y) {
        this.x *= x;
        this.y *= y;
        return this;
    }
    
    public Point scale(final Point point) {
        return this.scale(point.x, point.y);
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getX() {
        return this.x;
    }
}
