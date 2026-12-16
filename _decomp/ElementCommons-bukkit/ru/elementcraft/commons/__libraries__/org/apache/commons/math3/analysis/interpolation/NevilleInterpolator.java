// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.interpolation;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NonMonotonicSequenceException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.polynomials.PolynomialFunctionLagrangeForm;
import java.io.Serializable;

public class NevilleInterpolator implements UnivariateInterpolator, Serializable
{
    static final long serialVersionUID = 3003707660147873733L;
    
    public PolynomialFunctionLagrangeForm interpolate(final double[] x, final double[] y) throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException {
        return new PolynomialFunctionLagrangeForm(x, y);
    }
}
