// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.differentiation;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateMatrixFunction;

public interface UnivariateDifferentiableMatrixFunction extends UnivariateMatrixFunction
{
    DerivativeStructure[][] value(final DerivativeStructure p0) throws MathIllegalArgumentException;
}
