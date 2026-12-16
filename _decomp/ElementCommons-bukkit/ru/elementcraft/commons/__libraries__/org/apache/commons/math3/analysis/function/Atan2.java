// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.function;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.FastMath;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.BivariateFunction;

public class Atan2 implements BivariateFunction
{
    public double value(final double x, final double y) {
        return FastMath.atan2(x, y);
    }
}
