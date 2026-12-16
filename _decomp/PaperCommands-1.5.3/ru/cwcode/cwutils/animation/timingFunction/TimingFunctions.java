// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.animation.timingFunction;

import ru.cwcode.cwutils.animation.timingFunction.cubicBezier.CubicBezier;

public class TimingFunctions
{
    public static TimingFunction ease;
    public static TimingFunction linear;
    public static TimingFunction easeIn;
    public static TimingFunction easeOut;
    public static TimingFunction easeInOut;
    
    public static CubicBezier ofCubicBezier(final double p0, final double p1, final double p2, final double p3) {
        return new CubicBezier(p0, p1, p2, p3);
    }
    
    static {
        TimingFunctions.ease = new CubicBezier(0.25, 0.1, 0.25, 1.0);
        TimingFunctions.linear = new Linear();
        TimingFunctions.easeIn = new CubicBezier(0.42, 0.0, 1.0, 1.0);
        TimingFunctions.easeOut = new CubicBezier(0.0, 0.0, 0.58, 1.0);
        TimingFunctions.easeInOut = new CubicBezier(0.42, 0.0, 0.58, 1.0);
    }
}
