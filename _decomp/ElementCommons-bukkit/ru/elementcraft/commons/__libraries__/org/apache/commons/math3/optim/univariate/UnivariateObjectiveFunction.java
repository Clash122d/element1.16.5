// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.univariate;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.UnivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

public class UnivariateObjectiveFunction implements OptimizationData
{
    private final UnivariateFunction function;
    
    public UnivariateObjectiveFunction(final UnivariateFunction f) {
        this.function = f;
    }
    
    public UnivariateFunction getObjectiveFunction() {
        return this.function;
    }
}
