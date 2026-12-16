// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.solvers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.TooManyEvaluationsException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;

public interface BaseUnivariateSolver<FUNC extends UnivariateFunction>
{
    int getMaxEvaluations();
    
    int getEvaluations();
    
    double getAbsoluteAccuracy();
    
    double getRelativeAccuracy();
    
    double getFunctionValueAccuracy();
    
    double solve(final int p0, final FUNC p1, final double p2, final double p3) throws MathIllegalArgumentException, TooManyEvaluationsException;
    
    double solve(final int p0, final FUNC p1, final double p2, final double p3, final double p4) throws MathIllegalArgumentException, TooManyEvaluationsException;
    
    double solve(final int p0, final FUNC p1, final double p2);
}
