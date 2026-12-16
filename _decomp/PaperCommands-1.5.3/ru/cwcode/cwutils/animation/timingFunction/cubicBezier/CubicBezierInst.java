// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.animation.timingFunction.cubicBezier;

public class CubicBezierInst
{
    private static final Point P1;
    private static final Point P4;
    private final Point p2;
    private final Point p3;
    
    public CubicBezierInst(final Point p2, final Point p3) {
        this.p2 = p2;
        this.p3 = p3;
    }
    
    public double getValue(final double t) {
        final double dt = 1.0 - t;
        final double dt2 = dt * dt;
        final double t2 = t * t;
        final Point temp = this.p2.copy();
        return CubicBezierInst.P1.copy().scale(dt2 * dt).add(temp.scale(3.0 * dt2 * t)).add(temp.set(this.p3).scale(3.0 * dt * t2)).add(temp.set(CubicBezierInst.P4).scale(t2 * t)).getY();
    }
    
    public Point getPoint(final double t) {
        final double dt = 1.0 - t;
        final double dt2 = dt * dt;
        final double t2 = t * t;
        final Point temp = this.p2.copy();
        return CubicBezierInst.P1.copy().scale(dt2 * dt).add(temp.scale(3.0 * dt2 * t)).add(temp.set(this.p3).scale(3.0 * dt * t2)).add(temp.set(CubicBezierInst.P4).scale(t2 * t));
    }
    
    static {
        P1 = new Point(0.0, 0.0);
        P4 = new Point(1.0, 1.0);
    }
}
