// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.interpolation;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.BivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NonMonotonicSequenceException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.MathArrays;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NoDataException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NullArgumentException;

public class PiecewiseBicubicSplineInterpolator implements BivariateGridInterpolator
{
    public PiecewiseBicubicSplineInterpolatingFunction interpolate(final double[] xval, final double[] yval, final double[][] fval) throws DimensionMismatchException, NullArgumentException, NoDataException, NonMonotonicSequenceException {
        if (xval == null || yval == null || fval == null || fval[0] == null) {
            throw new NullArgumentException();
        }
        if (xval.length == 0 || yval.length == 0 || fval.length == 0) {
            throw new NoDataException();
        }
        MathArrays.checkOrder(xval);
        MathArrays.checkOrder(yval);
        return new PiecewiseBicubicSplineInterpolatingFunction(xval, yval, fval);
    }
}
