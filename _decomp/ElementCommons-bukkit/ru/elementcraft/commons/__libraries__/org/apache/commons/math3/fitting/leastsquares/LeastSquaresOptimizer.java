// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.fitting.leastsquares;

public interface LeastSquaresOptimizer
{
    Optimum optimize(final LeastSquaresProblem p0);
    
    public interface Optimum extends LeastSquaresProblem.Evaluation
    {
        int getEvaluations();
        
        int getIterations();
    }
}
