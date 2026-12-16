// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.interpolation;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NonMonotonicSequenceException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NoDataException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.TrivariateFunction;

public interface TrivariateGridInterpolator
{
    TrivariateFunction interpolate(final double[] p0, final double[] p1, final double[] p2, final double[][][] p3) throws NoDataException, NumberIsTooSmallException, DimensionMismatchException, NonMonotonicSequenceException;
}
