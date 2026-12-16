// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization;

@Deprecated
public interface BaseOptimizer<PAIR>
{
    int getMaxEvaluations();
    
    int getEvaluations();
    
    ConvergenceChecker<PAIR> getConvergenceChecker();
}
