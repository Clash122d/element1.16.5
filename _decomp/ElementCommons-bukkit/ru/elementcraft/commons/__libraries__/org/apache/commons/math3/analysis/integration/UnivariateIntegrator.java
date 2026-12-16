// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.integration;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NullArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MaxCountExceededException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.TooManyEvaluationsException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;

public interface UnivariateIntegrator
{
    double getRelativeAccuracy();
    
    double getAbsoluteAccuracy();
    
    int getMinimalIterationCount();
    
    int getMaximalIterationCount();
    
    double integrate(final int p0, final UnivariateFunction p1, final double p2, final double p3) throws TooManyEvaluationsException, MaxCountExceededException, MathIllegalArgumentException, NullArgumentException;
    
    int getEvaluations();
    
    int getIterations();
}
