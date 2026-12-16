// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;

public interface UnivariateDifferentiableFunction extends UnivariateFunction
{
    DerivativeStructure value(final DerivativeStructure p0) throws DimensionMismatchException;
}
