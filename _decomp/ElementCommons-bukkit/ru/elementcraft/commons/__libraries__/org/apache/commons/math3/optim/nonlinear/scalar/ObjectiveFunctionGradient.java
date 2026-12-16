// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.scalar;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.MultivariateVectorFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

public class ObjectiveFunctionGradient implements OptimizationData
{
    private final MultivariateVectorFunction gradient;
    
    public ObjectiveFunctionGradient(final MultivariateVectorFunction g) {
        this.gradient = g;
    }
    
    public MultivariateVectorFunction getObjectiveFunctionGradient() {
        return this.gradient;
    }
}
