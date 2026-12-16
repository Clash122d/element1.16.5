// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.interpolation;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;

public interface UnivariateInterpolator
{
    UnivariateFunction interpolate(final double[] p0, final double[] p1) throws MathIllegalArgumentException, DimensionMismatchException;
}
