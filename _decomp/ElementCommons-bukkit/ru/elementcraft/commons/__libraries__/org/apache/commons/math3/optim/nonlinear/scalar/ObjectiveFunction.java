// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.scalar;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

public class ObjectiveFunction implements OptimizationData
{
    private final MultivariateFunction function;
    
    public ObjectiveFunction(final MultivariateFunction f) {
        this.function = f;
    }
    
    public MultivariateFunction getObjectiveFunction() {
        return this.function;
    }
}
