// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.fitting.leastsquares;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.ConvergenceChecker;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.Incrementor;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealVector;

public class LeastSquaresAdapter implements LeastSquaresProblem
{
    private final LeastSquaresProblem problem;
    
    public LeastSquaresAdapter(final LeastSquaresProblem problem) {
        this.problem = problem;
    }
    
    public RealVector getStart() {
        return this.problem.getStart();
    }
    
    public int getObservationSize() {
        return this.problem.getObservationSize();
    }
    
    public int getParameterSize() {
        return this.problem.getParameterSize();
    }
    
    public Evaluation evaluate(final RealVector point) {
        return this.problem.evaluate(point);
    }
    
    public Incrementor getEvaluationCounter() {
        return this.problem.getEvaluationCounter();
    }
    
    public Incrementor getIterationCounter() {
        return this.problem.getIterationCounter();
    }
    
    public ConvergenceChecker<Evaluation> getConvergenceChecker() {
        return this.problem.getConvergenceChecker();
    }
}
