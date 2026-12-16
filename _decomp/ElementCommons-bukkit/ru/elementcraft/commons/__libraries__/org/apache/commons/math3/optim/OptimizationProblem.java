// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.Incrementor;

public interface OptimizationProblem<PAIR>
{
    Incrementor getEvaluationCounter();
    
    Incrementor getIterationCounter();
    
    ConvergenceChecker<PAIR> getConvergenceChecker();
}
