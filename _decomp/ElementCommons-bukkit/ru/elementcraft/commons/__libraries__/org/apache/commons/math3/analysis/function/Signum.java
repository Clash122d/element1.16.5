// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.function;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.FastMath;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;

public class Signum implements UnivariateFunction
{
    public double value(final double x) {
        return FastMath.signum(x);
    }
}
