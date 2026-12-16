// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.animation.timingFunction.cubicBezier;

import ru.cwcode.cwutils.animation.timingFunction.TimingFunction;

public class CubicBezier implements TimingFunction
{
    CubicBezierInst inst;
    
    public CubicBezier(final double p0, final double p1, final double p2, final double p3) {
        this.inst = new CubicBezierInst(new Point(p0, p1), new Point(p2, p3));
    }
    
    @Override
    public double transform(final double value) {
        return this.inst.getValue(value);
    }
}
